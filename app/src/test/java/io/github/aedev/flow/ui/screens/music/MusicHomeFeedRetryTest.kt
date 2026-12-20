package io.github.aedev.flow.ui.screens.music

import com.google.common.truth.Truth.assertThat
import io.github.aedev.flow.data.catalog.CatalogPlayback
import io.github.aedev.flow.data.library.catalog.LocalCatalogProvider
import io.github.aedev.flow.data.library.catalog.LocalLibraryEmptyException
import io.github.aedev.flow.plugin.catalog.ProviderEntityReference
import io.github.aedev.flow.plugin.runtime.PluginCallException
import io.github.aedev.flow.plugin.runtime.TransientRetryBackoffMs
import io.github.aedev.flow.ui.components.music.MusicHomeFeedViewModel
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import kotlinx.coroutines.withContext
import nl.neerdael.milkbeat.catalog.CollectionBlock
import nl.neerdael.milkbeat.catalog.CollectionHeader
import nl.neerdael.milkbeat.catalog.CollectionLayout
import nl.neerdael.milkbeat.catalog.EntityKind
import nl.neerdael.milkbeat.catalog.EntityRef
import nl.neerdael.milkbeat.catalog.FilterControl
import nl.neerdael.milkbeat.catalog.FilterOption
import nl.neerdael.milkbeat.catalog.HomeRequest
import nl.neerdael.milkbeat.catalog.ItemView
import nl.neerdael.milkbeat.catalog.MetadataPage
import nl.neerdael.milkbeat.catalog.MetadataProvider
import nl.neerdael.milkbeat.catalog.ProviderAccount
import nl.neerdael.milkbeat.plugin.PluginError
import nl.neerdael.milkbeat.plugin.PluginErrorCode
import org.junit.After
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MusicHomeFeedRetryTest : HomeFeedFixture() {
    @Test
    fun `a failed first page is shown as an error and retried on the next visit`() =
        runTest(dispatcher) {
            var online = false
            provider.pages = { if (online) Result.success(page("Recovered")) else Result.failure(IllegalStateException("offline")) }
            val vm = viewModel()

            vm.load()
            advanceUntilIdle()
            assertThat(vm.state.value.error).isEqualTo("offline")

            online = true
            vm.load()
            advanceUntilIdle()
            assertThat(vm.titles).containsExactly("Recovered")
        }

    @Test
    fun `a transient first-page failure stays on screen and is fetched again on its own`() =
        runTest(dispatcher) {
            var calls = 0
            provider.pages = {
                if (calls++ == 0) Result.failure(pluginFailure(PluginErrorCode.NETWORK)) else Result.success(page("Recovered"))
            }
            val vm = viewModel()
            show(vm)

            vm.load()
            runCurrent()
            assertThat(vm.state.value.error).isEqualTo("NETWORK Spotify returned HTTP 500")
            assertThat(vm.state.value.isLoading).isFalse()

            advanceTimeBy(TransientRetryBackoffMs.first() - 1)
            assertThat(provider.requests).hasSize(1)

            advanceUntilIdle()
            assertThat(provider.requests).hasSize(2)
            assertThat(vm.titles).containsExactly("Recovered")
            assertThat(vm.state.value.error).isNull()
        }

    @Test
    fun `the automatic retries end with the backoff schedule and honour the provider's delay`() =
        runTest(dispatcher) {
            provider.pages = { Result.failure(pluginFailure(PluginErrorCode.RATE_LIMITED, retryAfterMs = 60_000)) }
            val vm = viewModel()
            show(vm)

            vm.load()
            advanceUntilIdle()

            assertThat(provider.requests).hasSize(TransientRetryBackoffMs.size + 1)
            assertThat(testScheduler.currentTime).isEqualTo(TransientRetryBackoffMs.sumOf { maxOf(it, 60_000) })
            assertThat(vm.state.value.error).isNotNull()
            assertThat(vm.state.value.isLoading).isFalse()
        }

    @Test
    fun `a lasting failure is not fetched again on its own`() =
        runTest(dispatcher) {
            for (code in listOf(PluginErrorCode.SIGN_IN_EXPIRED, PluginErrorCode.UNAVAILABLE, PluginErrorCode.valueOf("INTERNAL"))) {
                provider.requests.clear()
                provider.pages = { Result.failure(pluginFailure(code)) }
                val vm = viewModel()
                show(vm)

                vm.load()
                advanceUntilIdle()

                assertThat(provider.requests).hasSize(1)
                assertThat(vm.state.value.error).isNotNull()
            }
        }

    @Test
    fun `a retry the listener asks for replaces the pending one and keeps the failure shown until it ends`() =
        runTest(dispatcher) {
            val retried = CompletableDeferred<Result<MetadataPage>>()
            var calls = 0
            provider.pages = { if (calls++ == 0) Result.failure(pluginFailure(PluginErrorCode.TIMEOUT)) else retried.await() }
            val vm = viewModel()
            show(vm)
            vm.load()
            runCurrent()

            vm.load(force = true)
            runCurrent()
            assertThat(vm.state.value.error).isNotNull()
            assertThat(vm.state.value.isLoading).isTrue()

            retried.complete(Result.success(page("Recovered")))
            advanceUntilIdle()
            assertThat(provider.requests).hasSize(2)
            assertThat(vm.titles).containsExactly("Recovered")
            assertThat(vm.state.value.error).isNull()
        }

    @Test
    fun `a failed refresh keeps the shown blocks and is not fetched again on its own`() =
        runTest(dispatcher) {
            var calls = 0
            provider.pages = {
                if (calls++ == 0) Result.success(page("Before")) else Result.failure(pluginFailure(PluginErrorCode.NETWORK))
            }
            val vm = viewModel()
            show(vm)
            vm.load()
            advanceUntilIdle()

            vm.load(force = true)
            advanceUntilIdle()

            assertThat(provider.requests).hasSize(2)
            assertThat(vm.titles).containsExactly("Before")
        }

    @Test
    fun `a pending retry waits while the home is not shown and runs when the listener comes back`() =
        runTest(dispatcher) {
            var calls = 0
            provider.pages = {
                if (calls++ == 0) Result.failure(pluginFailure(PluginErrorCode.NETWORK)) else Result.success(page("Recovered"))
            }
            val vm = viewModel()
            val shown = show(vm)
            vm.load()
            runCurrent()

            shown.cancelAndJoin()
            advanceTimeBy(10 * 60_000L)
            assertThat(provider.requests).hasSize(1)
            assertThat(vm.state.value.isLoading).isFalse()
            assertThat(vm.state.value.error).isNotNull()

            show(vm)
            vm.load()
            runCurrent()
            advanceUntilIdle()
            assertThat(provider.requests).hasSize(2)
            assertThat(vm.titles).containsExactly("Recovered")
        }

    @Test
    fun `a manual reload replaces an automatic retry waiting for the home to return`() =
        runTest(dispatcher) {
            var calls = 0
            provider.pages = {
                if (calls++ == 0) Result.failure(pluginFailure(PluginErrorCode.NETWORK)) else Result.success(page("Reloaded"))
            }
            val vm = viewModel()
            val shown = show(vm)
            vm.load()
            runCurrent()

            shown.cancelAndJoin()
            advanceTimeBy(10 * 60_000L)
            vm.load(force = true)
            advanceUntilIdle()
            assertThat(vm.titles).containsExactly("Reloaded")

            show(vm)
            vm.load()
            runCurrent()
            advanceUntilIdle()
            assertThat(provider.requests).hasSize(2)
            assertThat(vm.titles).containsExactly("Reloaded")
        }

    @Test
    fun `a superseded load never writes over the load that replaced it`() =
        runTest(dispatcher) {
            val relax = FilterOption(id = "relax", label = "Relax")
            val stalled = CompletableDeferred<Unit>()
            // Mirrors a provider that runCatching-wraps its request: the cancellation surfaces as a failed
            // Result, and only after the replacing load has finished (the HTTP call winds down first).
            provider.pages = { request ->
                if (request.filterId == "relax") {
                    Result.success(page("Calm"))
                } else {
                    runCatching {
                        try {
                            stalled.await()
                            page("Old")
                        } finally {
                            withContext(NonCancellable) { delay(1_000) }
                        }
                    }
                }
            }
            val vm = viewModel()

            vm.load()
            advanceUntilIdle()
            vm.selectFilter(relax)
            advanceUntilIdle()

            assertThat(vm.state.value.error).isNull()
            assertThat(vm.state.value.isLoading).isFalse()
            assertThat(vm.titles).containsExactly("Calm")
        }

    @Test
    fun `a refresh keeps the current blocks until the new first page arrives`() =
        runTest(dispatcher) {
            val refreshed = CompletableDeferred<Result<MetadataPage>>()
            var calls = 0
            provider.pages = { if (calls++ == 0) Result.success(page("Before")) else refreshed.await() }
            val vm = viewModel()
            vm.load()
            advanceUntilIdle()

            vm.load(force = true)
            advanceUntilIdle()
            assertThat(vm.titles).containsExactly("Before")
            assertThat(vm.state.value.isLoading).isTrue()

            refreshed.complete(Result.success(page("After")))
            advanceUntilIdle()
            assertThat(vm.titles).containsExactly("After")
        }
}
