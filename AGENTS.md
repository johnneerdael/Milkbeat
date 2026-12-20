# Working with Milkbeat as an AI agent

Milkbeat (application id `nl.neerdael.milkbeat`; Kotlin sources and namespace stay `io.github.aedev.flow`) is an Android TV music app forked from [Flow](https://github.com/A-EDev/Flow), an Android music/video app written in Kotlin with Jetpack Compose, Hilt, and Media3/ExoPlayer. It plays YouTube content via a native InnerTube client with a NewPipe-based fallback extraction path, supports local media playback, offline downloads, casting, a device-to-device sync feature, and an on-device recommendation engine (FlowNeuroEngine). It follows Material 3 design guidelines closely.

Product flavors: `github` (default, in-app updater enabled) and `foss` (no updater). Always use flavor-prefixed Gradle tasks — e.g. `assembleGithubDebug`, `compileFossDebugKotlin` — never bare `assembleDebug`/`compileDebugKotlin`.

For an isolated TV debug install use `./gradlew :app:assembleGithubDebug -PsideBySide=true` (application ID `nl.neerdael.milkbeat.library`). Keep release identity unchanged. Library aggregation lives under `ui/tv/screens/library/`. Keep plugin session stores out of exports. Use synthetic data for transfer tests.

## Maintain repository-specific agent guidance

This file already contains Milkbeat-specific guidance. Keep it accurate as part of implementation tasks, in the same isolated worktree and PR as the requested change. Inspect the repository and fill any missing guidance on architecture, source/module paths, exact setup/build/test commands, supported variants, documentation sources, and Pages publishing. Maintain existing sections rather than replacing them with a generic template.

Verify facts against repository files, resolved dependencies, official documentation, and observed command results. State when a command could not be validated and identify the missing prerequisite. Do not invent paths, versions, tools, or constraints. Record the README and user-guide source locations, any verified Pages/GitHub Pages URL, and its publishing workflow; do not assume a guide or Pages site exists.

Preserve the project-specific design, performance, localization, schema, and release constraints below. Remove or replace guidance that conflicts with the mandatory workflow or documentation precedence. Updating this file is explicitly authorized and must follow the same PR, validation, and Codex review process as implementation.

## Mandatory workflow — scope and completion

This workflow applies to all repository changes targeting `github.com/johnneerdael/*`. Confirm the target repository from its Git remote and GitHub metadata before making changes. Do not assume a remote named `origin` is the correct target.

For implementation tasks, carry the work through to a validated, Codex-reviewed pull request merged into `main`. Creating a branch, pushing changes, opening a PR, or requesting review is an intermediate step, not completion.

The requested implementation authorizes the routine commits, pushes, PR creation, review comments and replies, and merge needed to complete this workflow. Do not ask for confirmation at each step. Honor explicit user instructions, repository permissions, required human approvals, and branch protection rules.

Read the repository's applicable `AGENTS.md` files, contribution guidelines, PR template, and CI configuration. Follow repository-specific conventions in addition to this agreement. If a conflict prevents compliance, explain the exact conflict instead of silently skipping a requirement.

**Documentation precedence:** The mandatory documentation evaluation and update rule below overrides any conflicting repository instructions, nested `AGENTS.md` rules, conventions, or workflow guidance that would skip documentation evaluation or prevent necessary documentation updates. It applies to every `feat/` and `bug/` change, including small fixes and internal changes. It remains subject to higher-priority system/platform instructions and later explicit user instructions.

**Markdown editing exemptions:** User guides (including their Pages/GitHub Pages source files) and the root/default `README.md` are explicitly exempt from any rule saying "do not edit Markdown unless asked." Keep them accurate as part of every affected change without requesting separate authorization. Maintaining `AGENTS.md` as instructed above is also explicitly authorized. Other Markdown files still require evaluation; make task-relevant corrections as required by the documentation rule, without unrelated rewrites.

Read-only investigations and review-only tasks do not require a worktree or a PR. A reviewer assigned only to review must report findings without starting an implementation or merge workflow.

## 1. Work in an isolated worktree

- Make every tracked repository change in a dedicated Git worktree under `<primary-checkout>/.worktrees/<task-slug>`. The path is relative to the primary checkout, not the current directory of an existing worktree.
- Use a unique branch based on the latest fetched `main`: `feat/<task-slug>` for features, improvements, and maintenance, or `bug/<task-slug>` for bug fixes. Follow additional repository naming requirements where compatible.
- Never implement directly in the primary checkout or on `main`. Never share a task worktree with unrelated work.
- Inspect the current checkout and existing worktrees first. Preserve existing changes and branches. Resume an existing task worktree only after confirming it belongs to this task and is based on the intended branch.
- Ensure `.worktrees/` is ignored before creating a worktree. Prefer an existing ignore rule; otherwise use the shared Git `info/exclude` so setup does not require tracked changes in the primary checkout.
- Run editing, dependency installation, builds, tests, and Git staging from the task worktree. Verify the worktree path and branch before mutations.

Typical setup, after identifying the correct remote and primary checkout:

```bash
git fetch <target-remote> main
git worktree add -b feat/<task-slug> <primary-checkout>/.worktrees/<task-slug> <target-remote>/main
cd <primary-checkout>/.worktrees/<task-slug>
```

Use `bug/<task-slug>` instead for a bug fix. Replace the placeholders with verified values.

## 2. Implement, validate, commit, and push regularly

- Keep changes focused on the requested outcome and follow existing repository patterns.
- Run an appropriate baseline check when useful, then the tests, lint, type checks, and builds required by the repository and affected code. Add meaningful regression coverage for behavior changes where appropriate.
- Commit coherent progress at regular milestones and push each checkpoint to the task branch. Do not keep all work uncommitted or unpushed until the end of a long task. Clearly identify incomplete checkpoints in commit messages.
- Inspect the diff and stage only task-related files. Exclude credentials, local configuration, generated clutter, and `.worktrees/` contents.
- Set the branch's upstream on its first push. Push only the task branch; never push directly to `main`.
- Prefer additional commits over rewriting published history. Do not force-push unless explicitly authorized and consistent with repository rules.
- Report useful progress while continuing work. Recover from routine failures autonomously and preserve checkpoints if interrupted.

## Review-fix validation rounds (user rule, 2026-10-09)

Run the full local validation appropriate to the change once before opening the PR. After
opening, run only a quick check aimed at each review fix: the affected JVM test class, a compile,
or one focused control, then push. Reviewed-PR CI (`pr-builds.yml`) starts automatically through
the review gate and runs the full native suite on Linux, including GLES paths macOS cannot
exercise, JVM tests, both ARM builds, Preset Lab and the strict guide build. Do not dispatch that
workflow manually, rerun the approximately 20-minute `run_native_tests.sh`, or repeat full device
passes for every review round. Monitor the automatic final-head results and address failures
with focused checks before the next push.

## 3. Evaluate documentation for every change

For every `feat/` and `bug/` change, documentation evaluation is mandatory before the work can be considered ready for review or merge. Do not assume that a small change or an internal bug fix has no documentation impact.

1. Identify and evaluate the user guide, if one exists, including any guide published on Pages or GitHub Pages and the source used to generate it. Also evaluate the README and inventory the repository's other Markdown files to identify affected documentation, then read the relevant files. Follow documentation links to the applicable user-facing guidance.
2. Compare the final implementation with documented behavior, setup, configuration, examples, troubleshooting, compatibility, and limitations. Check whether the change makes existing guidance incomplete, misleading, or incorrect.
3. Update all affected documentation in the same task worktree and PR. Follow the repository's documentation structure and publishing workflow, including required source changes for its Pages site. Ensure the README, user guide, and other affected Markdown files agree.
4. Validate changed documentation using the repository's applicable build, link, example, or formatting checks. Reevaluate documentation after review fixes or scope changes that alter behavior.
5. Include a documentation assessment in the PR: which sources were evaluated, which were updated, and why. If no documentation update is needed, state the specific reason; silence is not an assessment. If a user guide or Pages site does not exist, record that and evaluate the documentation that does exist.

Do not waive this requirement because another rule labels documentation optional, excludes it from bug fixes, or discourages editing Markdown. If an existing guide or Pages site cannot be inspected or updated because of a real access or publishing constraint, report the blocker and keep the task open until the requirement can be fulfilled or the user explicitly changes it.

In particular, an instruction requiring an explicit request before Markdown edits must not prevent updates to the user guide, its publishing sources, or the root/default `README.md`. These updates are a normal part of completing the feature or bug fix.

## Review-gated GitHub validation

- Feature pushes and non-main PRs skip expensive validation. The trusted-main controller in
  `.github/workflows/review-gate.yml` requires a completed Codex code review of the current head,
  resolved threads and no observable pending/requested reviews or changes requested. A qualified
  human review alone does not satisfy this repository's Codex minimum.
- Use new/edited Codex-request timestamps; an earlier completion cannot satisfy a newer edit.
  GitHub does not expose other users' unrequested private drafts. Request a reviewer to block on
  their eventual submission; never claim arbitrary private drafts can be observed.
- Reviewed validation uses `.github/workflows/pr-builds.yml` and fixed head/base/test-merge SHAs.
  All Android, CodeQL, guide and metadata suites must succeed; skipped/cancelled work is not proof.
  PR code has no signing secrets, cache access or write token. SARIF upload and final status reporting
  run separately on trusted runners without executing PR code.
- The `Reviewed PR builds` required status and strict base currency are activated after the trusted
  workflows are merged. Preserve unrelated rules/bypass settings and never invoke a bypass.
- Run controller/validator tests with a Python environment containing `docs/site-requirements.txt`:
  `python3 -m unittest discover -s .github/scripts -p 'test_*.py' -v`. Run `actionlint` too. The installed
  1.7.12 schema needs narrowly scoped ignores for the documented `cache-mode`/concurrency `queue`
  keys; both are verified against GitHub's current workflow syntax and concurrency documentation.
- Main's `build.yml` calls every reusable validation suite before publication. `docs.yml` builds
  and deploys Pages through this main pipeline. Keep the shared Pages deployment lock and post-lock
  freshness check across manual and reusable entry points; ProjectM-TV's AAR repository is outside this change.
- Reusable callers must allow every callee job's requested permissions, even for skipped jobs.
  The PR guide caller therefore allows Pages/OIDC deployment capabilities, but `docs.yml`'s build
  job explicitly restricts its token to `contents: read`; deployment stays disabled for PRs.
  `test_review_workflows.py` checks permission ceilings across both main and reviewed-PR call graphs.

## 4. Open a pull request against main

Once implementation is ready and local validation passes:

1. Push all intended changes.
2. Open a PR from the task branch to the target repository's `main`, or update the existing PR for this task.
3. Follow the PR template, title conventions, linked-issue requirements, and other repository rules. Describe the problem, resulting behavior, validation performed, documentation assessment, and any material limitations.
4. Ensure the PR is ready for review, not left as a draft when implementation is complete.
5. Monitor CI and fix failures caused by the change. Investigate other failures and follow the repository's policy; do not silently treat failed or pending required checks as passing.

## 5. Obtain and complete Codex review

- Check whether an automatic Codex review has actually started for the current PR revision. If it has not, post a PR comment containing exactly:

  ```text
  @codex review
  ```

- Wait for Codex to finish. Monitor PR reviews, comments, review threads, and any associated review status. A submitted request, an acknowledgement or eyes reaction, elapsed time, or the absence of comments does not prove completion.
- Verify that the completed review applies to the latest PR head commit. Record the reviewed commit SHA. If the integration does not expose it directly, establish the revision from the review/task metadata and timeline; ambiguous evidence does not satisfy this gate.
- Read the complete review and all findings, including inline comments. Process every finding, regardless of severity.
- Fix valid findings, add relevant coverage, run affected validation, commit, and push the corrections to the same branch. Reply in the corresponding thread with the resolution and supporting evidence. Resolve a thread only after its finding has been addressed.
- If a finding is incorrect or inapplicable, provide a concrete explanation and evidence in its thread and obtain reviewer acceptance or explicit maintainer disposition. Do not silently dismiss findings or mark them resolved just to enable merging.
- After any review-driven changes, obtain another Codex review of the new head commit. Use an automatic review if it starts; otherwise post `@codex review` again. Repeat the fix, validate, push, and review loop as many times as needed.
- Avoid duplicate requests while a review of the same revision is running. For complex changes, allow additional focused review passes as useful; complexity never removes the final review requirement.
- Close the review cycle only when Codex has completed review of the final head commit, every finding has a documented disposition, all review threads are resolved, and no further changes are requested. Codex review completion does not replace any separately required GitHub approval.

If review cannot start or finish because of access, configuration, service failure, or quota, investigate available diagnostics and report the concrete blocker. Keep the PR open and preserve the branch. Never substitute self-review or a timeout for the required Codex review.

## 6. Merge the validated and reviewed change

Merge autonomously once all of these conditions hold:

- The requested work is complete and the final diff contains only intended changes.
- The user guide/Pages, README, and other Markdown documentation have been evaluated, necessary updates are included and validated, and the PR records the documentation assessment.
- Repository-specific guidance in `AGENTS.md` has been populated or maintained as required by the task, with unresolved facts identified honestly.
- Local validation and all required CI checks pass for the final revision.
- Codex review is complete for the current PR head commit, with all findings addressed and review threads resolved.
- All repository-required approvals and merge conditions are satisfied.
- The PR targets `main`, is mergeable, and meets any requirements to be current with its base branch.

Refresh the PR state immediately before merging and verify that its head SHA still matches the validated and reviewed SHA. Use the repository's permitted merge method through GitHub. Do not bypass protections, use an administrative override, or merge an unreviewed revision.

If updating from `main` or resolving conflicts changes the PR head, push the update, rerun appropriate validation, and obtain Codex review of that new head before merging. Any further change reopens the validation and review gates.

If the repository requires a merge queue, enqueue the eligible PR and monitor until it actually merges. Continue responding to failures or new findings. Enabling auto-merge or entering a queue does not itself complete the task.

## 7. Confirm and close the work

- Verify on GitHub that the PR is merged into `main` and record the merge commit or squash commit SHA.
- Remove only this task's clean worktree after confirming all intended work is pushed and merged. Delete its branch only when repository policy permits. Preserve unrelated worktrees, branches, and uncommitted changes.
- Report the outcome concisely: what changed, relevant validation, PR link, Codex review disposition, and merge confirmation.
- If a real blocker prevents completion, report the current branch, worktree, PR, completed checks, exact blocker, and next required action. Describe the task as blocked, not completed.

## graphify

This project has a knowledge graph at graphify-out/ with god nodes, community structure, and cross-file relationships.

Rules:
- For codebase questions, first run `graphify query "<question>"` when graphify-out/graph.json exists. Use `graphify path "<A>" "<B>"` for relationships and `graphify explain "<concept>"` for focused concepts. These return a scoped subgraph, usually much smaller than GRAPH_REPORT.md or raw grep output.
- Dirty graphify-out/ files are expected after hooks or incremental updates; dirty graph files are not a reason to skip graphify. Only skip graphify if the task is about stale or incorrect graph output, or the user explicitly says not to use it.
- If graphify-out/wiki/index.md exists, use it for broad navigation instead of raw source browsing.
- Read graphify-out/GRAPH_REPORT.md only for broad architecture review or when query/path/explain do not surface enough context.
- After modifying code, run `graphify update .` to keep the graph current (AST-only, no API cost).

## Material 3 — strict guidelines

1. All UI is built with Jetpack Compose Material 3 (`androidx.compose.material3`). Never introduce Material 2 (`androidx.compose.material.*`) components into new or edited code.
2. Use `MaterialTheme.colorScheme`, `MaterialTheme.typography`, and `MaterialTheme.shapes` tokens exclusively for color, type, and shape. Never hardcode a color, font size, or corner radius that a theme token already covers.
3. Before implementing or fixing any Compose/Material 3 component, consult the official documentation (developer.android.com Compose docs, Material 3 component guidelines, Media3/ExoPlayer docs) to confirm the current recommended API and pattern — do not rely on memorized or outdated patterns. Training data lags the framework; verify against current docs when in doubt.
4. Respect Material 3 motion, elevation, and state-layer specs as documented — do not invent custom equivalents when a Material 3 component already provides them correctly.

## The "Anti-Slop" Manifesto (zero tolerance)

Models default to dated "AI slop" UI trends. The following are STRICTLY FORBIDDEN anywhere in this codebase:

- ❌ **No gradients** — do not use `Brush.linearGradient`/`verticalGradient`/etc. as a background or surface fill unless explicitly instructed, and never as a substitute for a real Material 3 surface color.
- ❌ **No glassmorphism** — no blurred, frosted, or semi-transparent "milky" backgrounds (`Modifier.blur` on backgrounds, translucent overlay panels) outside of the one existing, deliberately-designed ambient/blur surfaces already in the player (do not add new ones elsewhere).
- ❌ **No fake drop shadows / glow effects** — do not hand-roll `shadow()` glows or neon box-shadow equivalents. Use Material 3's built-in elevation/tonal-elevation system only.
- ❌ **No colored borders around cards** — card/container borders must be neutral (`MaterialTheme.colorScheme.outline`/`outlineVariant`), never a primary/accent-colored stroke used as decoration.
- ❌ **No arbitrary hex codes** — never write `Color(0xFF...)` inline. All colors must come from `MaterialTheme.colorScheme` (or the app's defined color scheme source). If a needed color doesn't exist yet, add it to the theme definition, don't inline it at the call site.

If you find yourself about to reach for any of the above because "it looks nice," stop — it is not the app's design language and it will be reverted.

## Use the platform — never hand-roll an API a dependency already provides

**The default is always the library implementation.** Hand-rolling is a fallback that must be
*earned* by verification, never a first move. A hand-rolled equivalent of a shipped API is
strictly worse: it misses accessibility, RTL, theming, state restoration, edge cases and security
fixes that the real one already handles, it will not track upstream behaviour changes, and it
becomes code the project has to maintain forever.

This rule applies to Material 3 and M3 Expressive components, Compose foundation/animation/
gesture APIs, Media3/ExoPlayer, AndroidX (WorkManager, Paging, Room, DataStore, Lifecycle, Glance),
the platform SDK, and every third-party library in `gradle/libs.versions.toml`. It applies equally
to protocols and formats — do not write a parser, a codec, a cipher, a signature scheme or a
transport by hand when a maintained implementation is on the classpath.

### The procedure — verify, then decide

Before writing any component, effect, animation, formatter, parser, scheduler, or player behaviour:

1. **Check what the app already has.** `graphify query "<thing>"`, then read
   `ui/components/shared/` and `utils/`. The commonest waste is re-implementing something this
   codebase already exports.
2. **Check the version catalog.** `gradle/libs.versions.toml` is the list of what is available.
   Read it before assuming something must be built.
3. **Check the actual artifact, not your memory.** Training data lags these libraries badly, and
   the app is on alpha Compose/M3. Confirm against the bytecode:

   ```bash
   # locate the artifact (group/artifact/version are directories)
   find ~/.gradle/caches/modules-2/files-2.1/androidx.compose.material3 -name '*.aar'

   # does the API exist at all?
   unzip -p <path>/material3.aar classes.jar > /tmp/c.jar
   unzip -l /tmp/c.jar | grep -i carousel

   # what is its exact signature?
   javap -classpath /tmp/c.jar androidx.compose.material3.MotionScheme
   ```

   Several versions of a library can sit in the cache at once. Confirm which one actually resolves
   with `./gradlew :app:dependencies` before trusting what you found.
4. **Check the official docs** for the recommended pattern (developer.android.com Compose docs,
   Material 3 component guidelines, Media3 docs). An API existing is not the same as it being the
   right one.
5. **Only if steps 1–4 come back empty may you hand-roll it** — and you must say so explicitly in
   the PR description, naming what you checked and what you found missing.

### The current stack — reach for these first

| Need | Use | Do not hand-roll |
| --- | --- | --- |
| Any UI component | `androidx.compose.material3` 1.5.0-alpha26 (M3 Expressive) | Custom buttons, chips, sheets, FABs, carousels, progress indicators, search fields |
| Motion | `MaterialTheme.motionScheme` specs | Bespoke `tween`/`spring` constants at call sites |
| Shapes | `MaterialTheme.shapes`, `androidx.graphics.shapes` | Hand-drawn paths for standard shapes |
| Haptics | `HapticFeedbackType` constants | `Vibrator` calls with hardcoded durations |
| Pull to refresh | M3 `PullToRefreshBox` (already in use on 5 surfaces) | Custom drag-to-refresh |
| Reordering | `sh.calvin.reorderable` (already used in `QueueSheet`, `PlaylistPage`) | Custom drag-and-drop |
| Paging | Paging 3 (`androidx.paging`, already used by search and channel) | New hand-rolled page cursors |
| Playback | Media3 1.11.0 — exoplayer, hls, dash, session, datasource-okhttp | Custom player wiring, manifest handling, or media notifications |
| Background work | WorkManager 2.11.2 | Custom threads, timers, alarms, or wakelocks |
| Persistence | Room 2.8.4, DataStore Preferences 1.1.1 | Hand-rolled file or SharedPreferences layers |
| JSON | `kotlinx.serialization` (103 files) | Gson for new code — it is kept only for legacy DTOs and carries an R8 reflection hazard |
| HTTP | OkHttp 5.4.0 / Ktor 3.5.2 | Raw sockets or `HttpURLConnection` |
| Dates and times | `java.time` — **core library desugaring is enabled, minSdk 26**, so all of it is available | `SimpleDateFormat`, `Calendar`, or manual millisecond arithmetic |
| Images | Coil 3.5.0 | Custom loaders, caches, or decoders |
| Widgets | Glance 1.1.1 + `glance-material3` | Hand-built `RemoteViews` |
| Network music folders | `RemoteMusicClient` in `data/folders/`: SMB via smbj 0.15.0, SFTP via sshj 0.41.1, NFS v3/v4.x via nfs4j-core 0.28.5 (oncrpc4j), WebDAV on OkHttp with playback through Media3 `OkHttpDataSource` | New protocol stacks, SSH/XDR/RPC encoding, or per-protocol player wiring — implement `RemoteMusicClient` and reuse `RemoteMusicDataSource` |

Known debt in this table, to fix opportunistically when already in a file: 13 files still use
`SimpleDateFormat` and 8 use `Calendar.getInstance()` against only 4 on `java.time`.
`re2j` is declared in `app/build.gradle.kts` but referenced from no first-party source — verify
whether it is a transitive requirement before either using or removing it.

smbj resolves `bcprov-jdk18on` to a newer line than sshj's `bcpkix`/`bcutil`; mixed BouncyCastle
lines fail at provider init and in the duplicate-class check. `app/build.gradle.kts` pins
`bcpkix`/`bcutil` to bcprov's line through a `constraints` block — keep them aligned when bumping
smbj, sshj or BouncyCastle. sshj uses the bundled BouncyCastle under a private provider name
(`SftpSecurity`) because Android's own stripped "BC" provider lacks X25519/Ed25519.

### When hand-rolling is legitimate

Only when the API is **verifiably absent or verifiably unfit**, and the reason is recorded. The
reference case is `ui/components/shared/FastScrollbar.kt`: Compose Foundation genuinely ships no
scrollbar API — `unzip -l` over its `classes.jar` returns zero matches for `scrollbar` — so a
custom one was justified. Note what it still does: it is built *on* the platform
(`draggable`, `LazyListState.requestScrollToItem`, `MotionScheme` specs, `HapticFeedbackType`), it
does not reimplement any of them.

A legitimate hand-rolled component must therefore:

- be built from the framework primitives, not around them;
- take theme tokens for every colour, shape, type and motion value;
- live in `ui/components/shared/` if more than one feature uses it;
- carry no duplicate of behaviour the library already provides.

### Never

- **Never fork, vendor, or copy-paste a library's source** into the app to change one thing.
  Configure it, wrap it, or file the constraint — do not clone it.
  **Explicit exception for the requested SmartTube integration:** the user authorized adapting
  SmartTube's SABR playback pieces for the separate YouTube Video provider. The pinned protocol
  schemas and required native transport/presentation adaptation may live in `:media3-sabr-protocol`
  and `:media3-sabr`, with upstream licenses and provenance. This is the scope-specific source
  adaptation requested by the user, not permission to vendor unrelated dependencies. Media3
  1.11.0 has no SABR implementation; the local upstream implementation targets the older
  ExoPlayer API. Keep the existing Media3 engine, maintained MP4/WebM extractors, track selection,
  DRM, session and notifications. Authentication and provider discovery remain private.
- **Never add a new dependency that overlaps one already on the list.** Use what is there. A new
  dependency needs a stated reason that an existing one cannot cover.
- **Never hand-roll security-relevant code** — crypto, signing, token handling, TLS. The app has
  Conscrypt, OkHttp and the platform providers.
- **Never re-invent player wiring.** See the performance rules below: Media3 owns playback, the
  media session, and the media notification.
- **Never disable, wrap, or work around a library API because its behaviour surprised you** until
  you have confirmed the behaviour against its documentation. The surprise is usually a misuse.

## Performance, battery, and thermals — non-negotiable

Milkbeat is a media player that runs for hours at a time. Jank, dropped frames, playback stutter,
device heat, and battery drain are critical bugs, not cosmetic issues. Every rule below is
anchored in a real shipped regression that had to be found and fixed on-device — treat them as
hard constraints, not suggestions.

### Frame discipline — nothing animates that the user cannot see

1. **The invisible-animation rule.** Several player surfaces deliberately stay composed while
   hidden (the full player sheet is kept warm behind the mini player; the mini bar stays composed under the expanded player). Anything
   animating inside a hidden layer burns a full frame budget at 60–120 Hz for entire listening
   sessions — this exact pattern caused a 30%-battery-in-90-minutes overheating regression.
   EVERY continuous animation MUST be gated on its own layer's visibility and pause when the
   layer is hidden. Gate on anchor state (e.g. `state.isExpanded`) or a `derivedStateOf` over
   the fraction — never remove the warm composition itself (it exists to make first-expand
   jank-free), and never read a raw animated fraction in composition (see rule 3).
2. **Audit list for continuous work.** When adding or reviewing UI, search the affected tree for:
   `withFrameMillis`/`withFrameNanos` loops, `rememberInfiniteTransition`, `basicMarquee`,
   `animate*AsState` whose target changes on a timer (a 1 Hz-retargeted tween is a continuous
   animation), wavy/squiggly/indeterminate indicators, and polling `LaunchedEffect`s with short
   `delay`s. Each one needs an explicit answer to: "what stops this when its layer is hidden,
   when playback is paused, and when the screen is off?"
3. **Per-frame values are read in the layout/draw phase, never in composition.** The player
   sheets pass animated values as lambdas consumed inside `Modifier.layout`/`graphicsLayer`/
   `drawBehind` so dragging never recomposes the tree. Preserve that contract: a raw
   `animatable.value` or expansion-fraction read in composition recomposes every frame of every
   gesture. For booleans derived from a fraction, use `derivedStateOf` so recomposition happens
   only on the flip.
4. **Expensive draw effects.** Full-screen `blur`/`RenderEffect` layers must hold static content
   (invalidated only on track/state change, as `PlayerBackground` does). Never attach a blur or
   render effect to a node that invalidates per frame, and never add new blur surfaces (see
   Anti-Slop).

### Cadence contracts — polling and updates

5. **Position cadence is a contract.** `EnhancedMusicPlayerManager` emits `playerState` at 1 Hz
   (whole-second coarsening) and a precise 250 ms tick ONLY while a refcounted consumer
   (`acquirePreciseProgress`/`releasePreciseProgress`, tied to the expanded sheet) is present.
   Never widen these, never add a new high-frequency position StateFlow, and never collect the
   precise tick from a surface that renders whole seconds. New sub-second consumers must use the
   same refcounted acquire/release pattern with a `DisposableEffect`.
6. **Event-driven over polling.** Prefer player callbacks, Flow emissions, and
   `snapshotFlow`/`collect` chains to timer loops. Any unavoidable polling loop must suspend
   while paused (await a state change, as the position loop does), never busy-wait, and its
   interval must be justified against what actually changes at that rate.
7. **Battery/background behavior is part of every change**: dynamic `wakeMode` (LOCAL foreground
   / NETWORK background audio) stays as is; no new wakelocks; no work keyed to the frame clock
   while the screen is off; WorkManager/jobs must tolerate App Standby buckets.

### Work economy — network, CPU, and ViewModel scope

8. **One fetch per cause.** Every network call must be traceable to exactly one triggering event,
   deduped by id where re-triggering is possible (the per-track related fetch was silently
   duplicated by a warm tree re-firing an effect the ViewModel already handled — that class of
   bug is a regression, not a nit). Effects in warm-kept trees fire on every key change even
   while invisible: gate their network side effects on visibility or dedupe in the ViewModel.
9. **ViewModel scoping is a performance decision.** A bare `hiltViewModel<MusicViewModel>()` at a
   navigation route creates a fresh backStackEntry-scoped instance whose `init` re-runs the full
   home-load pipeline (~60 network calls) on every page open — this caused the 30-second Daily
   Mix loads and device heat. Shared surfaces use the activity-scoped `sharedMusicViewModel()`;
   never reintroduce per-route instances of ViewModels with expensive `init`. New ViewModels must
   not fire network floods from `init` at all — load lazily, cache, and refresh on staleness.
10. **The shared pools are finite.** `PerformanceDispatcher.networkIO` is a fixed 4–16 thread
    pool. Launch parallel work as one bounded round (`map { async { … } }.awaitAll()`), never as
    an unbounded per-item fan-out, and never queue a second copy of a pipeline that is already
    in flight.
11. **Flow lifecycle**: `stateIn(WhileSubscribed(5_000))` on UI-facing flows is load-bearing —
    subscription count gates work to actual UI visibility. Never switch to `Eagerly`/`Lazily`
    for convenience, and never add hot collectors that outlive their surface.
12. **Caches must be honored and invalidated.** Check for an existing cache (music home cache,
    related-lane caches, Coil) before adding a fetch; new caches need explicit invalidation
    (TTL, region change, refresh) and must be read through, not around.

### Overheating triage — when heat or drain is reported

13. Sustained heat while the app is open = per-frame work; drain with the screen off = CPU/network
    loops. Diagnose in that order: (a) run the rule-2 audit over every composed-but-hidden tree;
    (b) count fetches per user action in logcat — any unexplained second fetch is the bug;
    (c) check `adb shell dumpsys gfxinfo nl.neerdael.milkbeat` for continuous frame production
    while the UI should be idle; (d) only then suspect the player path. Do not "fix" heat by
    degrading visible design, motion, or update smoothness — find the invisible work instead.

### Proof — no performance claims without evidence

14. Never describe a change as faster, lighter, or cooler based on reasoning alone. State exactly
    what was measured or verified (frame counts, load times from logs, fetch counts, benchmark
    output) and what was not. Recommendation-engine changes require their offline benchmarks
    (`MusicBenchmarkTest` / `NeuroBenchmarkTest` regression floors) before and after; startup
    changes require `StartupBenchmark`, not baseline-profile size.
15. Player-path changes (ExoPlayer/Media3 setup, buffering config, surface handling, track
    selection) must not introduce added latency, buffering stalls, or black-screen/flicker
    regressions. Follow the existing player architecture rather than re-inventing player wiring.
16. The Compose basics still apply everywhere: hoist state, `remember`/`derivedStateOf`/
    `rememberSaveable` used correctly, stable/immutable composable parameters, lazy containers
    with stable `key`s for any large collection, no blocking I/O or DB/network on the main
    thread, structured concurrency with correct dispatchers and cancellation. When in doubt,
    check the official Compose performance docs and Media3 best practices before shipping.

## Dependency injection and service-locator migration

Milkbeat uses Hilt, but some legacy app-owned classes are still reached through static/companion
`getInstance()` calls. Treat those calls as migration debt, not as the pattern for new code. The
goal is explicit, testable dependencies while preserving object identity, lifecycle, startup cost,
and playback behavior.

1. Use constructor injection by default for new or migrated app-owned ViewModels, repositories,
   use cases, workers, services, and managers. A Hilt-managed `@Singleton` is valid when the object
   truly has application-wide identity; the problem is hidden global access, not singleton scope
   itself.
2. Do not add new app-owned `getInstance()` calls. This rule does not apply to normal platform or
   library factory APIs such as `Calendar.getInstance()`, `MessageDigest.getInstance()`,
   `WorkManager.getInstance()`, or `ProcessCameraProvider.getInstance()`.
3. Migrate incrementally when a class is already in scope. Do not perform a repository-wide DI
   rewrite as incidental cleanup. Keep each migration small, reviewable, independently testable,
   and easy to revert.
4. Before changing construction, use `graphify query`/`graphify path` and code search to enumerate
   every caller, Hilt binding, lifecycle owner, entry point, and flavor-specific implementation.
   Record whether the current instance is lazy or eager, when it is initialized/released, and
   whether callers rely on reference identity or shared mutable state.
5. Preserve lifecycle and cardinality exactly. A migration must not create a second database,
   repository, cache, coroutine scope, network client, player, media session, or background
   service. Match the narrowest correct Hilt scope (`@Singleton`, `@ActivityRetainedScoped`,
   `@ViewModelScoped`, or unscoped) and use `@ApplicationContext`/`@ActivityContext` explicitly.
6. Keep constructors and Hilt provider methods free of blocking I/O, network/database work,
   player preparation, and unrelated side effects. Start lifecycle work in the existing structured
   coroutine/lifecycle boundary. If moving work from an explicit `initialize()` method to `init`,
   verify that creation timing, cancellation, retry behavior, and error handling remain equivalent.
7. Prefer `@Inject` constructors for classes the app owns. Use `@Binds` for meaningful interface
   mappings and `@Provides` for third-party types, private constructors, configuration-dependent
   factories, or temporary adapters around legacy singletons. Do not create an interface for every
   class solely to claim SOLID compliance; introduce an abstraction when it represents a real
   boundary or enables a useful fake/alternate implementation.
8. ViewModels use `@HiltViewModel` plus constructor injection and are obtained from Compose with
   `hiltViewModel()` using the intended `ViewModelStoreOwner`. Composables should receive state and
   callbacks or a ViewModel; do not turn composables into service locators. Use supported Hilt
   integrations for workers/services, and keep any Hilt entry point confined to an Android boundary
   that Hilt cannot construct directly.
9. Remove a legacy `getInstance()` API only after all app-owned callers have migrated and tests
   prove the replacement preserves the same instance semantics. Transitional Hilt providers may
   delegate to the legacy singleton, but consumers must inject the dependency so the global access
   is isolated and can later be removed.
10. Player-path migration is high risk. Do not migrate `EnhancedPlayerManager`,
    `EnhancedMusicPlayerManager`, `ShortsPlayerPool`, player services/media sessions, surfaces,
    caches, or their app-start initialization as opportunistic cleanup. It requires an explicit
    task, a dedicated architecture plan, and end-to-end verification of audio/video playback,
    background playback, queue continuity, configuration changes, process recreation, PiP,
    casting, local media, error recovery, and release behavior. Preserve exactly one intended
    player/media-session owner and do not add startup latency or surface flicker.
11. DI and SOLID are maintainability/testability tools, not automatic performance improvements.
    Do not claim a performance benefit without measurement. Watch for eager graph creation,
    expanded singleton lifetimes, retained `Context`/Activity references, duplicate Flow
    collectors, and work that has moved onto the main thread.
12. Add focused unit tests before or with each migration, using constructor-provided fakes/mocks to
    cover success, failure, cancellation, and delegation as applicable. When the Hilt graph or
    Android entry points change, also add or run an integration test that constructs the affected
    path; unit tests that instantiate the class directly do not validate Hilt wiring.
13. Minimum validation for a non-player DI migration is `ktlintCheck`,
    `:app:testGithubDebugUnitTest`, `:app:compileGithubDebugKotlin`, and
    `:app:compileFossDebugKotlin`, followed by the relevant flavor build. Exercise the affected UI
    or background flow on a device/emulator, including configuration change and an error path. A
    player/startup migration additionally requires the player golden paths above and relevant
    startup/playback measurements. Do not describe a migration as safe, risk-free, or behaviorally
    identical based only on compilation or unit tests; state exactly what was verified and what was
    not.

## Strings — no hardcoded strings

All user-facing strings MUST be declared in `app/src/main/res/values/strings.xml` and referenced via `stringResource(R.string.xxx)` (or `context.getString(...)` outside Compose) — never inline string literals in UI code. When adding a string, add it to `strings.xml` first, then reference it. Do not touch other locales' `strings.xml` files — only the default (English) resource file.

## Code structure and modularization — where every file goes

This is the authoritative placement guide. Follow it for every new file and every refactor. It is
not aspirational: `ui/components/shared/`, `ui/components/library/`, `ui/components/music/*` and
`ui/components/layout/topbar/` are already built this way, and new work must match them.

### The package map

| Package | Holds | Visibility of its declarations |
| --- | --- | --- |
| `ui/screens/<feature>/` | The route entry composable, its ViewModel, and pure state/policy helpers for that feature only | `internal` or `private` |
| `ui/components/<feature>/` | Composables owned by one feature but reused across several screens or routes inside it | `internal` |
| `ui/components/shared/` | Cross-feature building blocks with no feature knowledge (music AND video AND library all use them) | `public` |
| `ui/components/layout/` | App chrome: top bars, scaffolds, navigation surfaces | `public` |
| `ui/theme/` | Colour, type, shape and motion tokens. Every literal colour lives here, never at a call site | `public` |
| `ui/utils/` | Compose-only helpers (modifiers, form factor, fading edges) | `public` |
| `utils/` | Non-Compose helpers (formatters, parsers, dispatchers). **Do not add a second utils package** | `public` |

A file in `ui/screens/` may **not** be imported by another feature's screen package. If two
features need it, it moves — that is the whole signal.

### The placement decision tree

Answer these in order for any composable, and stop at the first "yes":

1. **Used only inside this one file, and under ~40 lines?** Keep it `private` in the file.
2. **Used by only one screen, but the screen file is over budget?** Split it into a sibling file in
   the same `ui/screens/<feature>/` package, `internal`.
3. **Used by two or more screens or routes of the same feature?** Move it to
   `ui/components/<feature>/`, `internal`.
4. **Used by two or more different features, or encodes no feature vocabulary at all** (a chip, a
   badge, a row, an empty state, a search field, a thumbnail)? Move it to `ui/components/shared/`,
   `public`, and strip every feature-specific parameter on the way.

**Promote on the second real consumer, never on the first speculative one.** A component with one
call site that "might be reused later" belongs next to its call site. Guessing wrong produces a
shared API shaped for exactly one screen, which is worse than a duplicate.

**Demote too.** If a `shared/` component ends up with a single caller after a refactor, move it back
down. `shared/` is a claim about actual reuse, not a graveyard.

### When something earns its own folder

Create `ui/components/<feature>/` when the feature owns **three or more** component files, or when
one screen's components exceed ~600 lines in total. Below that they stay as sibling files in the
screen package.

Sub-folder a feature package (as `ui/components/music/` already is) once it passes **eight files**.
Split by *role*, not by screen: `card/`, `item/`, `row/`, `section/`, `header/`, `detail/`, `sheet/`,
`common/`. Do **not** create `utils/`, `misc/`, `helpers/` or `other/` — a folder that cannot be
named by role is a folder that should not exist.

### File size budgets

| File kind | Target | Hard ceiling |
| --- | --- | --- |
| Screen entry (`*Screen.kt`) | 250 lines | 400 |
| Component file | 300 lines | 500 |
| ViewModel | 400 lines | 600 |
| Anything else | 400 lines | 600 |

Over the ceiling, splitting is mandatory before the change lands. Under it, do **not** split a file
you are not otherwise working in — this follows the same ratchet philosophy as Spotless: new and
touched code meets the bar, untouched legacy code is left alone until someone has a reason to open
it.

### How to split a file

Split by **responsibility**, never by line count. In order of preference:

1. **Lift the leaves.** Move the leaf composables out first; the screen keeps layout and state.
2. **Separate state from pixels.** Pure functions (filtering, sorting, grouping, formatting) move to
   their own file and become unit-testable — `HomePagination.kt`, `SubscriptionEnrichmentPolicy.kt`
   and `HomeUiStateNormalization.kt` are the pattern to copy.
3. **Group by surface.** A screen with a list, a header and three sheets becomes `FooScreen.kt` +
   `FooHeader.kt` + `FooList.kt` + `FooSheets.kt`.
4. **Never split into `FooScreen2.kt`, `FooScreenPart2.kt` or `FooExtra.kt`.** Every file name must
   describe what is inside it.

### Naming conventions (already in force — match them)

- `shared/` primitives with no domain meaning take the **`Flow`** prefix: `FlowFilterChip`,
  `FlowSearchField`, `FlowEmptyState`, `FlowLoadingIndicator`.
- `shared/` components in the media vocabulary take the **`Media`** prefix: `MediaRow`,
  `MediaThumbnail`, `MediaBadges`, `MediaKindSelector`.
- Feature components take the **feature** prefix: `LibraryShelf`, `MusicTrackItem`,
  `PlaylistDetailComponents`, `HistoryComponents`.
- The file is named after its primary export. One dominant export per file; a file named
  `*Components.kt` or `*Rows.kt` may hold a small family of siblings and nothing else.
- Private `const val` are `SCREAMING_SNAKE_CASE`; private `val` holding a `Dp`/`Color`/spec token
  stay `PascalCase`. ktlint enforces both.

### Sharing without redesigning

When two implementations differ, decide deliberately:

- **Identical output, different call sites** → merge into one component. Delete the loser.
- **Same shape, different values** → merge, and expose the difference as a **parameter whose default
  preserves today's behaviour**. `VideoCardFullWidth(useInternalPadding = true)` and
  `PlaylistCard(useInternalPadding = true)` are the reference: the default keeps every existing call
  site pixel-identical, and the container-padded screens opt out explicitly.
- **Same name, genuinely different purpose** → leave both. Two components serving two screens with
  different jobs are not duplication, and merging them produces a parameter bag nobody can read.
- **Different design** → stop. Consolidation is not a licence to change how anything looks. If the
  only way to share code is to change one surface's appearance, that is a design decision and it
  must be raised, not assumed.

**A refactor that changes pixels is not a refactor.** Visual and behavioural output must be
identical before and after, unless the task explicitly asked for a visual change.

### What a screen file is allowed to contain

The route composable, its state hoisting, its effects and its layout. Not: bespoke cards, bespoke
rows, bespoke empty/error states, bespoke badges, bespoke formatters, or a second copy of a
`shared/` component. Before writing any of those, run `graphify query` and read
`ui/components/shared/` — the app already has `FlowEmptyState`, `FlowErrorState`, `MediaRow`,
`MediaThumbnail`, `MediaBadges`, `FlowSearchField`, `ShimmerLoading` and `FastScrollbar`.

### ViewModels

- One ViewModel per feature, in `ui/screens/<feature>/`, `@HiltViewModel` plus constructor injection.
- A ViewModel shared by several routes is obtained through an explicit activity-scoped accessor
  (`sharedMusicViewModel()`, `sharedMusicPlayerViewModel()`), never a bare `hiltViewModel<T>()` at
  each route. See the performance rules above — this is a measured regression, not a style choice.
- Pure logic (paging, filtering, normalization, policy) comes **out** of the ViewModel into its own
  file so it can be unit-tested without Android.

### Refactor hygiene

1. **No dead code.** Delete, never comment out. A moved component leaves nothing behind.
2. **No new comments.** Comments explain non-obvious WHY only (a workaround, a hidden constraint, a
   subtle invariant) — never restate WHAT the code already says.
3. **Moving a file makes it ratchet-eligible.** Spotless `ratchetFrom` treats a moved or touched file
   as new, so it must now pass ktlint in full, including import order and property naming. Budget for
   that; it is the most common cause of a surprise red build during a move.
4. **Strings move with the component**, and only in `values/strings.xml`. Never touch other locales.
5. **Run `graphify update .`** after each landed refactor step so the next query is accurate.

## Rules for working on the project

1. Fetch the latest `main` from the verified target remote before starting work, then create or resume the isolated `.worktrees/` task worktree according to the mandatory workflow above. Never implement directly on `main` or in the primary checkout.
2. Commit messages should be clear and follow the format: `type(scope): short description` (e.g. `feat(player): add gapless playback`). Scope is optional.
3. Follow current Kotlin and Android best practices — when unsure, check official docs rather than guessing.
4. DO NOT edit the app's Room database schema without explicit instruction (schema changes require a version bump and migration, handled deliberately).
5. DO NOT bump the app version in any file — version bumps are done manually by the project owner.

## AI-only guidelines

1. Evaluate the user guide (including Pages/GitHub Pages sources), the root/default `README.md`, and other Markdown documentation for every `feat/` and `bug/` change. Update affected guidance and record the assessment in the PR. User guides, the root/default README, and maintenance of this file are explicitly authorized exceptions to any rule restricting unsolicited Markdown edits; the mandatory documentation rule above takes precedence.
2. Commit and push regularly to the isolated task branch. Integrate changes only through a validated PR targeting `main`, after the required Codex review loop and repository merge conditions are satisfied. Local merging does not substitute for this process. Never rewrite published history or force-push without explicit human instruction.
3. Follow the project owner's explicit instructions and preserve the mandatory workflow and documentation requirements when maintaining repository guidance.
4. Ensure the highest practical code quality: clear naming, correct formatting, and comments only where genuinely needed (see "Refactor hygiene" above).
5. Resolve routine implementation choices using the repository and task context. Ask when missing information would materially change the requested outcome; continue independent authorized work while clarifying.
6. Test changes before declaring them done — see "Building and testing" below. Continue through PR review and verified merge rather than stopping after local validation.

## Kotlin formatting and linting

Spotless enforces ktlint formatting using the rules in `.editorconfig`. It checks Kotlin sources in
`app/src/` and `baselineprofile/src/`, plus the selected project Gradle Kotlin scripts. Build output,
generated sources, and ignored reference projects are outside the target set.

1. Before committing or pushing Kotlin or Gradle Kotlin script changes, run:

```bash
./gradlew ktlintCheck
```

On Windows PowerShell, use `.\gradlew.bat ktlintCheck`.

2. To automatically format targeted files changed since the lint ratchet revision, run:

```bash
./gradlew ktlintFormat
```

On Windows PowerShell, use `.\gradlew.bat ktlintFormat`. Review the resulting diff before committing.

3. Do not bypass, disable, or weaken the formatter to make a change pass. Fix the reported file or
update `.editorconfig` only when the project convention itself is intentionally changing.
4. The repository adopts formatting incrementally with Spotless `ratchetFrom`, so legacy untouched
files are not reformatted. A newly added file or an existing targeted file changed after the ratchet
revision must pass the configured ktlint rules.
5. GitHub Actions runs `spotlessCheck` before tests and builds. A formatting violation fails the
`Build APK` job. Add any future first-party Kotlin module to the Spotless target list explicitly.

## Local music folder selection

- Settings → Music folders → Choose local folder uses the in-app D-pad picker in
  `ui/tv/screens/folders/TvLocalFolderPicker.kt`. Request storage only from this user action,
  never app startup or opening Settings. API 26–29 use READ_EXTERNAL_STORAGE; API 30+ use
  Android's all-files settings and recheck Environment.isExternalStorageManager on return.
  Keep the system folder picker as an explicit alternative with its persisted URI grants.
- `LocalStorageFolders` discovers mounted roots on diskIO. API 30+ use StorageVolume.directory;
  older versions validate /storage mount candidates through StorageManager (the public directory
  API is absent there). Do not move filesystem checks, listings or mount discovery onto the main thread.
- LOCAL sources retain the existing treeUri preference field: content tree URIs use the document
  provider; file URIs use `FileMusicFolders`. Canonicalize and constrain listings/metadata to the
  selected root, excluding escaping or ancestor symlinks and deduplicating canonical locations.
  Media3 already supports file playback; preserve its wiring.
- Focused regressions: `./gradlew :app:testGithubDebugUnitTest --tests '*DocumentMusicFoldersFileTest' --tests '*MusicFoldersViewModelTest' --tests '*TvMusicFoldersFocusTest'`.
  `TvLocalFolderPickerDeviceTest` covers contextual denial, D-pad selection, saved-source access,
  embedded metadata and focus return. Its permission setup affects only the debug package.
  Android 10 opts into legacy direct storage with requestLegacyExternalStorage; no Room migration.

## Track matching, radio seeding and the TV queue

- Recording identity checks live in `plugin/playback/TrackMatchScore.kt`; track matches use Room's
  `TrackMatchDao`. Matching-policy revisions and plugin updates invalidate saved misses (miss keys carry `POLICY_VERSION` and
  the plugin's versionCode); preserve successful match caching.
- Radio for any queue not from YouTube (a track seed whose descriptor has no `ytm` id) is seeded
  from the queue's first track through YouTube matching in `plugin/playback/PluginRadio.kt`; the
  queue's own provider radio is only the fallback when YouTube cannot match. Seeds come from
  `MusicRadioPlanner.radioSeeds` (first queued track, then the playing track).
- The playlist mirror (private YouTube copies of other providers' playlists) was removed. Copies it
  made stay in the listener's account and show in Library like any other playlist; never delete them.
  `plugin/catalog/RetiredPlaylistMirrors.kt` cancels leftover `mirror:` work, deletes the
  `playlist_mirror` notification channel and `files/datastore/playlist_mirrors.preferences_pb` at
  startup; `PluginAccountRefresh` keeps the startup account refresh of sign-in plugins. The public
  plugin contract (`personalCollections`, `importPrivatePlaylist`, `matchAudioBatch`, playlist
  management) is unchanged and no longer called by the host.
- TV queue rows scale on focus. Keep padding inside the lazy list for the scaled border, including
  when the radio provider supplies no presets. Do not invent radio presets for unsupported contexts.
  `:app:assembleGithubDebugAndroidTest` builds the device tests; `TvQueueFocusPaddingDeviceTest`
  exercises the queue's first-row focus without radio presets.

## Building and testing your changes

### Modules, source paths and local setup

- `:app` is the Android app. Kotlin sources live in `app/src/main/java/io/github/aedev/flow/`;
  the TV shell and navigation are in `ui/tv/`, and route ViewModels are in `ui/screens/`.
  Unit tests live in `app/src/test/`, with device tests in `app/src/androidTest/`.
  `app/src/test/resources/robolectric.properties` defaults unit tests to `android.app.Application`;
  override it with `@Config(application = …)` when testing application-owned startup. AGP-backed
  Robolectric ignores `Config.NONE`, so it does not isolate tests from `FlowApplication` startup.
  `:app` unit tests run Robolectric offline (`robolectric.offline`): Gradle resolves each
  `android-all-instrumented` runtime into `app/build/robolectric-runtime/` through one
  `robolectricRuntimeSdkNN` configuration per SDK, because Robolectric's own Maven Central download
  bypasses Gradle's cache and retries and failed CI with HTTP 429. The catalog pins the runtimes
  Robolectric 4.16.1 maps to SDK 28, 34 and 36 (targetSdk, the default). A new `@Config(sdk = …)`
  level or a Robolectric bump needs its runtime version from `DefaultSdkProvider` added to
  `gradle/libs.versions.toml` and `app/build.gradle.kts`; a missing one fails with
  `Unable to locate dependency`, never a download.
- `:plugin-api` defines the plain Kotlin catalog/plugin contract; `:spike-plugin-runtime` contains
  runtime experiments. `:benchmark` is the Android baseline-profile and benchmark module
  configured in `settings.gradle.kts` (there is no `:baselineprofile` module).
- `:media3-sabr` adapts the explicitly requested SmartTube SABR transport to the existing Media3
  engine. Its Java sources and protocol tests are under `media3-sabr/src/`; provenance and
  adaptation notes are in `media3-sabr/UPSTREAM.md`. `:media3-sabr-protocol` generates Java-lite
  protobuf classes from pinned upstream schemas. Generation uses a JVM module because protobuf
  Gradle 0.9.5 does not support AGP 9.3's Android library DSL. Validate this module with
  `./gradlew :media3-sabr:testDebugUnitTest :media3-sabr:assembleDebug`.
- Plugin API 7 adds optional `ResolveAudioRequest.prepareVideo` and `AudioStream.audioFormat`. Keep picture metadata preparation separate from rendered video and hard picture requirements. Music toggles change native track selection only; never replace the playing media item or seek its audio. Direct prepared A/V uses the existing DASH adapters and bound permission-checked GET transport. Lyrics fetchers and consumers are removed; do not reintroduce lyrics network calls.
- Plugin API 6 adds optional SABR presentation data and audio playback artwork. Keep SABR's
  unsigned last-modified values as strings on the JavaScript wire, then preserve the complete
  itag/last-modified/xTags tuple in Media3 format metadata. Do not interpret a SABR endpoint as
  a progressive URL. The provider's authentication and YouTube discovery stay in the private
  plugin repository. Native acceptance with the original-author signed provider verified sustained audio-only and
  decoded 2160p playback, seeking, hidden-video request suppression and accepted thumbnail rendering.
  Authenticated TV Music/Library also passed on Android 9 ARMv7. Preserve this device acceptance
  requirement for transport changes; parser tests alone do not establish playable streams.
- Plugin API 4 adds optional `AudioStream.drm` for platform Widevine playback. Keep DRM license
  transport separate from media caches and headers; validate initial, redirect and provisioning
  destinations against the installed plugin's current network grants. Share the bound stream's
  refresh state between media and license requests so key acquisition/renewal never retains stale
  license URLs or headers; do not retarget provisioning or redirect opens. Do not implement decryption
  or offline licenses. The current file downloader rejects HLS and DRM streams explicitly.
  Generate contract changes with `./gradlew :plugin-api:test -PupdatePluginSchema`, then run
  `npm run generate` and `npm run check` in `plugins/sdk/`. Existing clear-stream descriptors remain
  compatible. Provider source/build/signing lives in the separate private plugin repository;
  this repository owns the public SDK, generic host and verified publication catalog.
- The plugin API compatibility gate: `PluginPackageReader.parseManifest` stays the authoritative
  refusal (`Reason.INCOMPATIBLE`, carrying the manifest). `PluginInstaller` maps it to
  `PluginRequiresAppUpdateException`. Optional `PublishedPlugin.apiMin`/`format` (default 1) let
  `availableUpdates` hold such releases in `PluginUpdatesState.Checked.requiresAppUpdate` and let
  `pluginDownloadSource` refuse a code before downloading. `PluginAutoUpdater` never downloads,
  fails or retries them, and announces each once per process. The TV pane opens Settings → About only when
  `AutoUpdater.isAvailable`. Catalog entries must not gain fields until builds with strict entry decoding are retired.
- Publication updates keep `plugins/published.json`, the encrypted download catalog in
  `app/src/main/assets/` and `app/src/androidTest/assets/published-plugins.json` aligned. `PROVIDERS` in
  `plugins/scripts/verify-published-plugins.mjs` lists exactly the published providers. Render
  downloader-code tables with `node .github/scripts/plugin-codes.mjs sync`; validate with its
  `check` command, `npm test` in `plugins/` and `node plugins/scripts/verify-published-plugins.mjs`
  from the root. Canonical signed provider packages stay outside this public Git repository.
  Stable descriptors reject prerelease versions. Keep `plugins/published-preview.json` aligned
  with `app/src/nightly/assets/plugin-preview-download-catalog.json`; preserve each distributed
  preview version's original archive hash/URL, including harmless signature-envelope rebuilds.
  Every descriptor row states the package's verified `apiMin` and `format`.
  Stable and Preview publish the same six providers: Beatport 0.1.3 / versionCode 4 (code 393),
  Spotify 0.2.3 / versionCode 7 (code 981), SoundCloud 0.2.1 / versionCode 3 (code 089), Deezer
  0.2.1 / versionCode 3 (code 734, API 9 for its encrypted audio), Eclipse 0.8.0 / versionCode 9
  (code 141, API 12; see the Eclipse metadata rules below) and YouTube 0.1.6 / versionCode 7
  (code 563; API 11 for MicroG-RE-TV sign-in; attaches its largest playback artwork; since 0.1.4 a
  refused TV stream suspends the TV player for 30 minutes and retries the other players; since 0.1.5 a
  VIDEOS match that finds no videos for artist plus title searches the title alone once; 0.1.6 searches dated Tomorrowland/TML sets by performer/festival/year and attaches bounded recording-description evidence). Preserve each
  original signed archive when retrying publication.
  YouTube Music (`nl.neerdael.youtube-music`) and YouTube Video (`nl.neerdael.youtube-video`) are
  retired; YouTube replaces both. A retired provider leaves both descriptors, the androidTest copy and
  `PROVIDERS`, and `node tools/plugin-download-codes.mjs retire <plugin-id> [--catalog <file>]` removes
  all its codes from the stable and the Preview catalog (728/416/494 and 932/304/744 here). Retired
  codes are never reused; `add` does not track them, so check new codes against
  `docs/plugin-download-codes.md`. Installed copies keep working without updates; release-note roles
  (`PLUGIN_ROLES` in `.github/scripts/release_notes.py`) list only published providers.
  Preview (`.nightly`) update checks return no stable-publication candidates; automatic updates
  and Update all plugins must not replace its pinned packages. Stable hosts retain normal lookup.
  Never promote preview packages through stable metadata or automatic updates.
  Stable and Preview publish SoundCloud 0.2.1 / versionCode 3, which uses API 5 TV pairing and attaches
  t3000x3000 playback artwork; its stable downloader code remains 089. Preserve
  checkpointed signed bytes when retrying publication after a GitHub promotion failure.
  A stable archive missing from Buzzheavier is restored from its exact signed bytes and its code
  repointed in the stable catalog only; see `docs/plugin-download-codes.md`.
- `ui/tv/music/TvMusicNowPlayingBackdrop.kt` retains the existing visualizer composition while
  video prepares beneath it. `MusicVideoJoinGate` requires 30 seconds of current-source video
  coverage ahead of the live audio clock (remaining duration near the end); only a first-frame
  callback for the attached, prepared surface reveals video. Keep picture readiness separate
  from spinner visibility, which is gated by playback intent and resumed lifecycle. Preserve
  `SurfaceView` output and the visualizer's media-overlay ordering; do not hide/detach the
  preparing video surface or replace the music player. Cancelled/failed preparation retains
  visuals; successful reveal disposes their renderer and audio monitoring.
  Focused tests: `./gradlew :app:testGithubDebugUnitTest --tests '*MusicVideoJoinGate*'
  --tests '*TvMusicVideoJoin*' --tests '*InitialVideoJoinRenderer*'`.
  `TvMusicVideoHandoffDeviceTest` exercises real DASH media, native visuals, audio continuity,
  cancellation and failure; its generated fixtures live in `app/src/androidTest/assets/player/video-handoff/`.
PowerVR field confirmation (2026-10-18): the reporter confirmed the original AFTKRT / Fire TV Stick 4K Max 2nd-generation GE9215 framebuffer-blit crash is fixed. Minimum releases: Milkbeat 1.0.13 and ProjectM core 2.3.56. Selection is GPU-wide for supported Imagination/PowerVR renderers, not a retail-model allowlist. The public [ProjectM device coverage](https://johnneerdael.github.io/ProjectM-Android/troubleshooting/#powervr-framebuffer-crashes-fixed-in-2356) identifies TV/phone/tablet examples; distinguish this confirmed retest from model/GPU matches and unrelated shader/EGL reports. This documentation update introduces no additional engine policy.

- The visualizer consumes the canonical single Native ProjectM-TV core AAR. `TvVisualizerHost`
  owns a `QualityController` in Auto, acknowledges `BudgetStatsListener` context generations,
  revalidates live memory before resume, and publishes size/trails/transition as one reviewed
  `setRenderConfiguration` tuple. Drop stale FPS generations and dimensions; budget allocation
  changes before native publication using `revalidateForAllocationChange()`: confirmed
  reductions wait for a new-generation frame to release old textures before assessing pressure;
  growth and pending allocations receive a full budget check. The controller retains the pre-edit
  allocation estimate across height callbacks; do not recompute both topologies at the new size. Visibility resumes still use
  `revalidateForResume`. Fixed-height/RAM-toggle preferences are retired. Standard
  trails is default; Medium/High activate above 1330p. Keep the audio tap and player owners intact.
  The former Fire TV background-compile and shader-binary-cache preferences are retired and ignored,
  including stored Off values. `VisualizerEngine.apply` explicitly enables both through the retained
  `setBackgroundCompile(true)` and `setShaderBinaryCache(true)` core compatibility APIs on its first
  configuration. The settings UI offers neither switch; exit reports preserve historical switch states
  when recorded. `VisualizerExitDiagnostics`
  opens the engine trail (`setDiagnosticsFile`, no-backup storage, per-process session via
  `setProcessStateSummary`) from the settings flow's `onStart` on IO, so the trail is open before the
  engine first renders without loading the native library at app start or doing file I/O on main.
  Settings → Visualizations → Last exit formats Android's exit records with that trail
  (`TvVisualizerExitReport.kt`), including `NativeCrashReports.status()` and up to five saved native
  reports from `NativeCrashReports.recent(context)`. `VisualizerExitDiagnostics.nativeCrashes` reads
  these on IO; the UI preserves only the core-provided bounded display details, with long reports
  split across focusable cards. Raw private tombstones can contain register/stack memory and app
  data; only the displayed details omit those sections. Keep `privacy.md` accurate about this
  distinction. Capture installs with `ProjectMCore.init`; no app-start eager init
  or automatic upload is added. Keep `android.packaging.jniLibs.useLegacyPackaging = true` so
  Android extracts the core's native dumper executable; preserve the core manifest's merged
  `extractNativeLibs=true`. Focused tests: `--tests '*VisualizerExit*'`.
  Opt-in disposable-device check: build `:app:assembleGithubDebug :app:assembleGithubDebugAndroidTest`
  against a published core containing `NativeCrashReports`, install both APKs, then run
  `TvVisualizerCrashReportDeviceTest#captureNativeCrashWhenExplicitlyRequested` with instrumentation
  argument `projectmCrashCapture=true`. It deliberately sends SIGSEGV to its own test app and is
  expected to end with `Process crashed`; run only on a task-owned disposable device. Relaunch with
  `#savedNativeBacktraceIsReadableAndBackReturnsRemoteFocus` and `projectmCrashReport=true` to verify
  the saved native report, backtrace/build IDs, removed switches and Back focus. Verified2026-10-17
  on the owned API34 ARM64 emulator against core 2.3.55; not an affected-PowerVR reproduction.
- Use JDK 21, as CI does, with an Android SDK containing platform 37 (`compileSdk = 37`).
  Supply the SDK through `ANDROID_HOME` or an untracked `local.properties` containing `sdk.dir`.
  The app targets Android 36, supports API 26+, and compiles Java/Kotlin to JVM 17.
- There is no selected metadata provider. `data/catalog/MusicSources` derives the rail's music tabs
  (enabled metadata plugins with HOME that are signed in or expired, `plugin/catalog/KnownProviders`'
  anonymous-Home providers also signed out, then Local when a folder exists; plugins of one
  `KnownProviders` service share a tab held by the first listed: `nl.neerdael.youtube` is listed first,
  so YouTube holds the YouTube tab, also signed out, and the retired YouTube Music/YouTube Video take it
  only without YouTube), asks each sign-in plugin's
  account once, and stores the last tab used. The activity-scoped `TvMusicTabsViewModel` waits for
  the remembered tab instead of opening another. All music tabs share the `music` nav route; each
  source gets an assisted `MusicHomeFeedViewModel` keyed by `MusicSource.key` plus its own saveable
  state. Every catalog route, search chip and Library account chip passes its provider explicitly;
  never reintroduce a global "current provider".
  Retired ids keep their `KnownProviders` entry with `replacedBy` → YouTube/563
  (`replacementFor`). `ui/screens/music/ProviderNotice.kt` (`providerNotice`, `ProviderNoticeViewModel`)
  and `ui/tv/screens/music/TvProviderNotice.kt` put one line above a music tab's Home: `Replaced`
  (retired, **Add YouTube** offers code 563 through `PluginLinks` as `milkbeat://add-plugin?url=563`
  unless YouTube is installed) or `SignedOut` (an `androidAccount` plugin not signed in: **Sign in**,
  plus **Download MicroG-RE-TV** when `MicroGInstaller.isAvailable`). `TvPluginDetailItems` shows the
  same retirement text and **Add YouTube** row, and a **Download MicroG-RE-TV** row while signed out.
  Focused regressions: `--tests '*ProviderNoticeTest' --tests '*MusicSourcesTest'`.
  The rail's highlighted tab is derived from the back stack (`ownerDestination` in `ui/tv/navigation/TvTab.kt`),
  never from remembered shell state, so it survives the shell rebuild when now playing closes.
  `NavController.navigateToTab` (`TvTabNavigator.kt`) pops to the music start destination and to the
  tab that owns the page on screen, and only switches to (and restores) a different fixed tab. Never
  navigate to the music route with `restoreState`: Navigation maps a non-inclusive `popUpTo(start)`
  save onto the start destination, so it would restore another tab's or provider's pages and swallow
  later rail presses. A Settings pane with pages of its own must register its own `BackHandler`;
  the shell composes its handler before the pages so theirs take precedence. Regressions:
  `--tests '*TvTabTest' --tests '*TvTabNavigatorTest' --tests '*TvPluginsFocusTest'`. Focused regressions: `./gradlew
  :app:testGithubDebugUnitTest --tests '*MusicSourcesTest' --tests '*TvMusicTabsStateTest'
  --tests '*TvSearchViewModelTest' --tests '*MusicHomeFeedViewModelTest'`.
- Music and Library obtain `MusicHomeFeedViewModel` through `sharedHomeFeed` in `ui/components/music/`.
  Keep separate keys for Music's selected filter and Library's unfiltered suggestions.
- `MusicHomeFeedViewModel` owns Home catalog requests, separately from playback. Its state is
  collected only by `TvMusicScreen` using `collectAsStateWithLifecycle` for its music tab.
  Automatic first-page retries wait for a state subscriber after backoff; preserve that lifecycle
  gate when adding consumers. Never tie playback or queue preparation to Home visibility. Home and
  Library playlist radio seeds carry their provider (`ProviderEntityReference`), as catalog pages do.
- `Media3MusicService` retains the sole music player and media-session ownership. Its existing
  radio, recovery, listening, locks and session callbacks live in `service/MusicService*.kt`.
  `player/audio/MusicOutputRecovery` checks actual PCM output frames at 1 Hz only while the
  engine plays, including background playback. `OutputReportingPlayer` uses Media3's
  `ForwardingSimpleBasePlayer` to freeze progress and report buffering during output recovery;
  bind the music session and playback observers to `sessionPlayer`, while retaining the one
  ExoPlayer engine. Five seconds without frame progress starts at most two output restarts from
  the last verified position. Only actual frame progress clears recovery; thirty seconds of
  continuous progress rearms the automatic budget. Pause, seek, Stop, focus loss and changed
  window identity invalidate pending recovery. Steady offloaded output is not polled. Keep
  `MusicAudioTrackProbe` delegated to Media3's default AudioTrack factory; its deprecated hook
  supplies the raw counter that the replacement estimated-position API does not expose.
  Focused regressions: `./gradlew :app:testGithubDebugUnitTest --tests '*AudioOutputProgressTest'
  --tests '*OutputReportingPlayerTest' --tests '*MusicOutputRecoveryTest'`.
  Local library IDs stay local throughout playback; `MusicVideoItems.descriptor` supplies
  title, artist credits and duration to `PluginRadio` for metadata-only YouTube Music matching.
  Local queues, like every queue not from YouTube, seed radio once from their first song through
  YouTube matching, never through `resolveAudio`. Track-row
  selection in `ui/tv/catalog/TvCatalogBlocks.kt` starts a single-track mix; collection Play/Shuffle
  retains the full queue. Never put a matched streaming ID in place of a local playback ID or URI.

1. After making changes, build the relevant flavor to check for compilation errors, e.g.:

```bash
./gradlew :app:assembleGithubDebug
```

2. If the build fails, fix the reported errors and rebuild before proceeding.
3. For UI changes, actually run the app (emulator or device) and exercise the golden path plus edge cases — passing a build does not mean the feature works correctly.

## Spotify browser fallback

On TVs whose WebView lacks MULTI_PROFILE, the Spotify web-cookie-only contract uses a temporary
HTTPS setup listener. The computer verifies the SHA-256 certificate fingerprint shown on the TV,
then submits the session pairing code and sp_dc cookie. Keep the listener limited to the selected
LAN address and its sign-in lifecycle, never log cookie values, and do not apply this fallback to
plugins that need WebView extraction or refresh. Browser text and responses come from Android string
resources; escape translated values before inserting them into the HTML template. The Ktor Netty engine is used because CIO 3.5.2
rejects HTTPS connectors; preserve the existing phone-viewer behavior when changing it. Netty's
optional desktop integrations require the narrowly scoped R8 rules in `app/proguard-rules.pro`;
keep Netty's isolated VarHandle bytecode out of classes loaded on pre-33 Android, preserve the
reflectively constructed NIO server channel, allocator fallback members, sharable handler annotation
and leak-detector method names, and validate the HTTPS listener in a shrunk Android build when changing the server or these
rules.

## Documentation and publishing

- The root `README.md` and the user guide in `docs/user-guide/` are the user-facing documentation.
  `mkdocs.yml` (`docs_dir: docs/user-guide`) builds the guide; `.github/workflows/docs.yml` runs
  `mkdocs build --strict` for reviewed main PRs and deploys it through main CI to GitHub Pages at
  <https://johnneerdael.github.io/Milkbeat/> on pushes to `main`.
- Validate guide changes locally with
  `python3 -m pip install -r docs/site-requirements.txt && mkdocs build --strict` (use a virtualenv;
  output goes to the git-ignored `debug/user-guide-site`).
- PR checks enforce the template in `.github/PULL_REQUEST_TEMPLATE.md`: **Check docs updated**
  (`pr-docs.yml`) fails when app sources change without a `README.md`/`docs/user-guide/` change or a
  `## Docs` reason, and **Validate release notes** (`release-notes.yml`) requires a factual
  `## Release notes` section. Both scripts live in `.github/scripts/` and can be run locally against
  a PR body before opening the PR.
- The guide uses Material for MkDocs (`mkdocs-material` pinned with MkDocs in
  `docs/site-requirements.txt`; palette and layout classes in `docs/user-guide/stylesheets/milkbeat.css`),
  styled like the ProjectM TV guide. Visualizer pages give an overview and link to
  <https://johnneerdael.github.io/ProjectM-TV/> for engine and setting depth. `docs/user-guide-site.md`
  records the page conventions and screenshot provenance.
- Guide screenshots live in `docs/user-guide/images/`; all are 1920×1080 except the site's `logo.png`
  and `favicon.png` (TV UI captures via
  `adb exec-out screencap -p`); downscale 4K captures to match (for example `sips -Z 1920 shot.png`).
  Blur account names, avatars and usernames before committing, and delete images no page references.

## Baseline profile — when to regenerate

The app ships a generated baseline profile at `app/src/githubRelease/generated/baselineProfiles/`
(`baseline-prof.txt` drives ART's AOT compilation; `startup-prof.txt` drives dex layout). It is
generated on a real device by `benchmark/`, and the generated files **are committed**.

```bash
./gradlew :app:generateGithubReleaseBaselineProfile
```

**Regenerate when:**

1. Before tagging a release, if the profile has not been regenerated since the last one.
2. After changing the cold-start path — `MainActivity.onCreate`, `FlowApp`, app-level DI graph,
   theme resolution, or player/cache initialization.
3. After changing a journey the generator exercises (app launch, Home feed scroll), or after
   editing `BaselineProfileGenerator` itself.
4. After a Compose, Media3, or AGP/Kotlin upgrade that shifts which framework classes run.

**Do not regenerate** for routine feature or UI work that does not touch the above. It is a ~20 min
run that occupies a physical device, and the resulting diff is thousands of lines of churn.

**Requirements and gotchas:**

- Needs a connected physical device (`useConnectedDevices = true`). On MIUI/HyperOS, Developer
  options must have **both** "USB debugging (Security settings)" (grants `INJECT_EVENTS`) and
  "Install via USB". Pass `-PbaselineProfileEmulator=true` to use the managed Pixel 6 instead.
- Keep the device awake and connected for the whole run; a disconnect fails the task outright.
- `startup()` must **not** settle past first frame. `startActivityAndWait()` already returns
  there, and adding a `waitForIdle` sweeps the feed load into `startup-prof.txt`, which then
  asserts nearly the whole app is startup-critical and leaves R8 unable to fit the set into
  `classes.dex`. Keep `startup-prof.txt` a genuinely small subset of `baseline-prof.txt`.
- Profile size is **not** a measure of startup work: it records everything executed during the
  journey on any thread, so moving work to a background thread keeps it in the profile. Use
  `StartupBenchmark` (`:benchmark:connectedBenchmarkReleaseAndroidTest --no-configuration-cache`)
  to measure.

- Plugin API 10 adds `AudioStream.rangeRequestBytes`. Range limits belong to the provider that
  declares them. `plugin/playback/PluginRangeRequests.kt` resolves a `PluginRangePolicy` into
  `ResolvedAudio.rangePolicy` (the plugin's `AudioStream` stays as offered): `Legacy` keeps the
  former bounded 512 KiB opens for API 9-and-older streams, `Declared` carries a provider's size, and
  null fetches the file in one request. Media3's progressive loader and `CacheWriter` both treat a
  bounded open as the end of the file, so a declared size never bounds the open: the request carries
  the policy in `DataSpec.customData`, and `PluginRangedDataSource` (under the player and download
  caches) splits it into consecutive network ranges. Never reintroduce a host-wide range cap; it cut
  Deezer MP3s at ~32 s and made playback stop and resume. Focused tests: `*PluginRange*`.
- Plugin API 9 adds `AudioStream.cipher` (`BF_CBC_STRIPE`, used by Deezer-style providers) and
  `MD5` in `crypto.hash`. `plugin/playback/PluginStripeCipherDataSource.kt` decrypts with the
  platform `Blowfish/CBC/NoPadding` cipher above the bound player cache, which keeps encrypted bytes.
  The persisted cache rendition token carries `AudioCipher.cacheIdentity()` (scheme + key digest),
  so clear or differently keyed spans are dropped before the decryptor reads them.
  Every open aligns to a 2048-byte block, since the encrypted stripe depends on absolute block index.
  The bound media transport keeps the first key, so `BoundPluginAudio` refuses a refresh that changes
  the key, rendition or cache key. The unbound resolver and the offline downloader reject cipher
  streams. Focused regressions: `./gradlew :app:testGithubDebugUnitTest --tests '*PluginStripeCipherDataSourceTest'`.

- Plugin API 11 adds `AndroidAccountMethod` (`androidAccount`), `signIn.completeAccount` and the host functions
  `signIn.token` / `signIn.invalidateToken`. `plugin/host/MicroGAccounts.kt` binds a method to the account the
  listener chose (DataStore `plugin_android_accounts`: account name, signer and confirmed identities, never a token;
  keys encode the ids) and talks to AccountManager through
  `MicroGAccountGateway`; keep the account type, scopes and `overridePackage` identities fixed on the host side and
  never persist tokens. The TV flow is `TvAndroidAccountSignInScreen` + `AndroidAccountSignInViewModel`; launches of
  chooser/prompt/settings intents must not crash on `SecurityException`. GitHub builds install MicroG-RE-TV through
  the flavor-split `updater/MicroGInstaller` (package check before the installer session); foss builds only explain.
  The sign-in route's `downloadMicroG` argument (`DOWNLOAD_MICROG_ARG`, `TvRoutes.pluginSignIn(…, downloadMicroG = true)`)
  comes from the **Download MicroG-RE-TV** buttons: on GitHub builds `AndroidAccountSignInViewModel` sets
  `AndroidAccountSignInState.OfferDownload` and installs the latest release (also over an installed copy, after the
  install-permission setting when needed), then continues to the account chooser. Regressions:
  `--tests '*AndroidAccountSignInViewModelTest'`.
  MicroG-RE-TV serves only `nl.neerdael.milkbeat`, so on-device token tests need the stable package.
  The chooser retains AccountManager's `app.revanced` filter and configured component, except for
  `com.google.android.gms/com.google.android.gms.common.account.NoTouchAccountPickerActivity`, used by
  TCL Google TV: replace that target with `android/android.accounts.ChooseTypeAndAccountActivity`.
  Preserve other OEM pickers and launch directly from Milkbeat for caller account visibility;
  MicroG's forwarding picker changes that caller. Regressions:
  `--tests '*MicroGAccountPickerTest'` and `MicroGAccountPickerDeviceTest` (requires MicroG and an account).
  `AndroidMicroGAccountGateway.token` binds MicroG's exported `GmsCommonService` for each request: TCL's `TclAppBoot`
  refuses to start a stopped MicroG for AccountManager's authenticator binding ("bind failure"), but lets the
  foreground app start it. Keep the binding around the request and release it afterwards. Regressions:
  `--tests '*MicroGStartTest'`; `MicroGStartDeviceTest -e microgAccount <name>` on TCL with MicroG's `AUTO_START`
  app-op set to `ignore` (restore it afterwards).
  Sign-out and removal go through `MicroGAccounts.revoke`, which stays in force for the whole plugin transition
  and completes it non-cancellably (plugin calls are bounded by the runtime timeout).
  It must never take the per-plugin `signingIn` lock, because an attempt's own rollback signs the plugin out;
  attempts and token issuance check the revocation count and in-flight revocations instead.
- Plugin API 5 adds `DeviceCodeMethod` and `signIn.begin/poll/confirm/cancel`; keep the generic TV pairing
  controller in `ui/screens/account/DeviceCodeSignInViewModel.kt` and native presentation in
  `ui/tv/screens/account/TvDeviceCodeSignInScreen.kt`. Validate both activation URLs against current
  browser grants, honor provider cadence, stop on lifecycle pause, and reject stale completions.
  Use `crypto.randomBytes` (SecureRandom, 1–256 bytes) for installation identities; never copy a
  captured identifier. Web-login compatibility remains required.

- Plugin API 12 (Eclipse) adds three host capabilities. **Reviewed connections**: a plugin
  declaring `permissions.connections` may own external add-on links; `PluginConnections` fetches a
  candidate manifest itself (`connections.inspect`, no credentials, no redirects, public HTTPS only,
  bounded body) and only then records an approval bound to the installed plugin and its signer
  (`PluginRegistryState.connections`). Approved origins are merged into that plugin's grants by
  `grantedHosts`, which every JSON, media, SABR and license transport reads per request, so a
  revocation or replacement takes effect immediately; a differently signed reinstall, a link
  replacement that changes the add-on ID, and plugin removal all withdraw the old origin. Never widen
  a connection origin to a host pattern, follow a redirect to one, or let an unapproved origin reach
  `PluginHttp`. **Dolby capability**: `HostEnvironment.dolbyCodecs` reports the decoder MIME names the
  device advertises (`DolbyCodecs.kt::dolbyCodecsFor`), with `eac3-joc` only for a real Joint Object
  Coding decoder; providers must require `eac3-joc` before asking for an Atmos tier, because a plain
  `audio/eac3` decoder (the UGOOS AM6's `OMX.amlogic.audio.decoder.eac3`) plays Dolby Digital Plus
  without height channels and fails on an Atmos answer. **AudioDrm extensions**: optional
  `serviceCertificate` (base64, 128–32 768 bytes),
  `multiSession` and a provider-declared `initialization` range whose two public track identifiers are
  applied to exactly that byte range (`PluginDrmInitialization`, format-checked) before Media3 reads
  it; `MusicMediaSourceFactory` routes a server-returned audio DASH manifest through
  `DashMediaSource`. **ReportPlayback lifecycle**: `phase` (PROGRESS/END), `endReason`,
  `occurrenceId`, `playingMs` and `manual`; providers targeting API 11 or older keep the previous
  contract (checkpoint on the plugin's `manifest.api.target`, as `reportsListenLifecycle` does).
  Regenerate the SDK with `./gradlew :plugin-api:test -PupdatePluginSchema`, then `npm run generate`
  and `npm run check` in `plugins/sdk/`.
- Playback reports Playing only after confirmed audio output. `MusicAudioStartGate` binds
  confirmation to one open attempt via Media3's `onAudioPositionAdvancing`, rejects a Ready
  audio-only source with no selected audio track, and bounds a selected track that never advances
  (20 s); `OutputReportingPlayer` then holds the exposed state in buffering at the attempt's base
  position instead of advancing a silent clock. `failOverSilentStart` refreshes the accepted
  provider once at the same position and lets the normal provider order take over; pause stays
  paused, and `refreshStreamMediaItemAt`/`restartFailedItem` re-arm the gate so a replaced source
  must confirm its own start. Keep a 401 or 403 media refusal on the same-provider refresh path
  before rejecting the provider. Focused tests: `--tests '*MusicAudioStartGate*'`.
- Eclipse listening history is opt-in per plugin (`Report Eclipse listening`, plugin setting
  `reportListening`) and reports exactly one terminal event per listen. `MusicAccountHistoryListener`
  samples lifecycle providers every second and checkpoints every 5 s, counting only forward position
  deltas of 1–2000 ms (seeks, buffering and recovery never add time); the plugin builds the event at
  END, persists its open checkpoint and outbox in sealed secrets under the account, finishes a
  restored open listen as `interrupted` with the same event id, and posts batches to
  `api.eclipsemusic.app/api/events/batch` with the account JWT. Keep the host qualification
  threshold for non-lifecycle providers. Focused tests: `--tests '*MusicAccountHistoryListenerTest'`.

- Eclipse is also a metadata provider (plugin 0.5.0+: composed Home, Your library and Discover;
  0.6.0 added album/artist/editorial-playlist pages and station radio; 0.8.0 made its search match
  the app's). The plugin maps the
  account's composed feed into Milkbeat's shelves through the existing `metadata` role, so the host
  needs no Eclipse-specific UI. Catalogue and library items carry `applemusic`/`isrc` descriptors but
  never an `eclipse` id: the host matches them through the audio role, and adding `eclipse` there
  made direct `audio.resolve` calls fail. Detail pages resolve inside the plugin through each
  add-on's own `search` plus `album/{id}`, `artist/{id}` or `playlist/{id}` (Cloud albums use its
  captured `/api/addons/{slug}/music/album?id=` page); station cards build a track list with
  `POST /api/generate/autoplay`. Search runs against every approved add-on that advertises lookup
  (Cloud, Pulsar, Gravity and community links). Keep catalogue rows out of the UI when their
  endpoint is uncaptured (the retired YouTube-linked playlists) instead of rendering dead cards.
  Do not add a host-side Eclipse catalogue cache or a selected-provider concept; the plugin is the
  only owner of its feed.

  Eclipse search follows the app's federated model (doc 10 §3, doc 03 §2.1): one
  `GET {base}search?q=` per **search engine** — Pulsar and Gravity, never Cloud, which is the
  library — merged into one page. The response's four arrays become the five filters
  `All / Tracks / Albums / Artists / Playlists`; album, artist and playlist rows carry
  `eclipse:album:<engine>.<id>`, `eclipse:artist:…` and `eclipse:compose-playlist:…` and open the
  existing detail pages. Rows are de-duplicated **across engines** because both index much of the
  same catalogue and one may omit the ISRC: `isrc:<ISRC>`, else the normalised title, artist and
  length for tracks; title plus credit for albums, artists and playlists; the first engine's row
  wins. With neither engine connected `metadata.search` answers `UNSUPPORTED` **before any network
  call**, and the host drops such a source from the Search chips (`TvSearchViewModel.unsupported`,
  cleared again when the provider's identity changes or a search succeeds) so Eclipse is never
  offered as a search source without Pulsar or Gravity.

  Verified on the UGOOS TV (app 1.0.19, Eclipse 0.5.0): the tab showed
  `For you / Your library / Discover` with `Recently Played` and `Daily Mixes`, a Daily Mix track
  played with `provider_result success=1` and TLS SNI to `pulsar`/`gravity`, and an Eclipse-chip
  search for `anyma` returned add-on results with `runtime_execution_finished category=search
  success=1`.

- Reuse `ui/components/shared/QrCodeImage.kt` for QR presentation across features; its existing
  ZXing rendering and quiet zone remain shared by device pairing and the web sign-in viewer.

- The optional now-playing audio-quality line (Settings → Playback → Show audio quality, its own
  `audio_quality_readout` DataStore) is derived in `player/audio/PlaybackAudioQuality.kt` from the
  audio renderer's input format for the playing period, with the plugin's declared bitrate as
  fallback. `PlayingAudioFormats` keys formats by `MediaPeriodId`, because the renderer reads ahead
  for gapless playback and adaptive streams switch renditions; never read the selected tracks
  (several adaptive renditions are selected at once). The resolver records its choice when it builds
  the source (`player/MusicAudioOrigin.kt`: plugin id and declared stream, or the finished download,
  in `MediaMetadata` extras), so the playing window carries it; never infer the source later from the
  download index or `PluginAudio`'s mutable accepted streams. `service/MusicServiceAudioQuality.kt`
  publishes on item transition and input-format change only, through
  `EnhancedMusicPlayerManager.audioQuality`. Downloads played through `localUriOverrides` keep the
  provider id with a file URI, so they read as Downloaded. `TvAudioQualityStatus.kt` returns no
  status slot while it is off, keeping the controls layout. Focused regression:
  `./gradlew :app:testGithubDebugUnitTest --tests '*PlaybackAudioQualityTest' --tests '*PlayingAudioFormatsTest' --tests '*MusicAudioOriginTest'`.
- Video-capable audio providers use `AudioMatchStrategy.VIDEOS` for ordinary matching, queue preparation and preloads. Keep successful matches, scope misses/in-flight work by strategy, and preserve source metadata/IDs. `PluginAudio.videoCapablePlaybackIds` is a cold event-driven Flow of candidate IDs derived from accepted caches and account/provider context. The current Media3 item must also report a supported video track; track-change events update Now Playing eligibility on main, preventing cached metadata from exposing Video for audio-only HLS or completed downloads. Matching alone must not load picture. API 7's prepared DASH manifest is shared by eligibility and source construction; native SABR and eligible HLS retain picture support. Separate progressive picture URLs stay audio-only in music playback rather than preparing a hidden child. Explicit Video selection uses the prepared presentation's track selection and existing Media3 surface gating without replacing or seeking audio.
  `TrackMatchScore` video evidence requires lengths within ten seconds, except that two live sets of 20 minutes or more may differ by 15% of the source when both titles name a live set (recorded/live/set/mix/festival, not "at") and its event words and year are identical (`sameDatedLiveSet`); a "<promoter> pres." credit is skipped on every credit path only when it introduces exactly the performer (`presentedTitle`). A live set whose source credit names only its uploader (a re-upload) may take the candidate's channel as performer when both titles open with that name. `DatedFestivalSet` accepts long Tomorrowland/TML sets by performer prefix, festival edition, valid recording day (title or a festival recording line in `TrackDescriptor.description`) and the same 15% duration bound. Explicit day conflicts or missing confirmation reject the video; city/stage wording is not recording identity. Descriptions survive successful cache serialization. The private YouTube plugin supplies bounded watch metadata without resolving picture. Raise `POLICY_VERSION` whenever matching rules change so saved misses are rechecked. Focused tests: `--tests '*LiveSetPerformerTitleMatchTest' --tests '*TrackMatch*' --tests '*PluginTrackMatcher*'`.
- The existing `githubNightly` build is the separate preview app (`nl.neerdael.milkbeat.nightly`, launcher label Milkbeat Preview), debug-signed with release-like shrinking. Use `:app:assembleGithubNightly` and build-property `milkbeatPatch` for an explicit test artifact; do not manually bump app version files. A test prerelease must remain unmerged until the maintainer tests it. Its optional signed provider package is distributed through Buzzheavier; stable publication checkpoints/catalogs remain separate. Nightly/Preview downloader codes are pinned to `app/src/nightly/assets/plugin-preview-download-catalog.json`; stable builds retain the main asset and live publication.

### Playback startup diagnostics and source routing

- `plugin/playback/AudioProviderOrder.kt` orders attempts: the playback context's preferred
  provider, then enabled audio plugins outside `ProviderSelection.audio` ("own tracks only", from
  `registry/AudioOrderDefaults.kt::ownTracksOnlyAudio`: only tracks whose ref value no other id space
  shares, never matching or aliases), then the listener's order. Every track follows that order, including
  tracks whose source is in it; a provider uses the track's own id when its turn comes. Tracks with
  no playing source (Spotify metadata) resolve at most four providers concurrently but accept the
  highest-ranked success only after every higher rank failed, then cancel the rest
  (`AudioProviderResolution.kt`). Prepared or explicitly bound recordings keep their binding.
- `plugin/registry/AudioOrderDefaults.kt` keeps Beatport out of the order on first install and
  removes it once on upgrade, persisting `PluginRegistryState.migrations` in `registry.json` so a
  listener can re-add it. Plugin updates never re-add a provider the listener left out. Playlist
  indexing and the Plugins overview include own-tracks-only providers through the same helper.
- `player/diagnostics/PlaybackTrace` is opt-in, default OFF, controlled by per-device DataStore
  `DebugLoggingPreferences` and Settings → Playback. Capture release-compatible INFO events with
  `adb logcat -v threadtime -s MilkbeatTrace:I`. Use fixed enum names and numeric fields only;
  never add tokens, headers, URLs, config or track titles to this log boundary. Output counters are
  event-driven. No logged restart/underrun is insufficient evidence for absence of an audible gap.

- Plugin API 8 adds optional actual `ReportPlaybackRequest.positionMs` and opaque
  `playbackSessionId`. Keep cumulative listened time separate from recording position.
  `MusicAccountHistoryListener` reports qualified music listens at a 30-second playing-only cadence
  plus event boundaries; pause/buffering stop its timer, seeks emit old/new positions with no skipped
  listening credit, and each new listen gets a new identity. `AccountPlayHistory` preserves report
  order and its default-on user preference. Each queued report pins the accepted `ResolvedAudio`
  when it is queued (`PluginAudio.acceptedListen`), so sends and retries never follow a later
  account or quality change. A final (non-progress) report retries transient failures
  through `retryingTransient` in queue order; cadence samples are not retried because the next one
  is cumulative. API <8 stays finish-only. Reuse the accepted cached
  resolution; never re-extract streams for progress reporting. Do not log session IDs or credentials.

- API 8 lifecycle warm-up uses the persistent runtime through the same call/context ownership,
  call timeout and grants as playback; earlier APIs retain their isolated compilation warm-up.
  Only its memory differs: compiling a player's solvers exceeds the 96 MB call limit, so the
  warm-up call runs with the isolated warm-up's 256 MB (`WARM_UP_MEMORY_LIMIT`), then collects
  garbage and restores the call limit, or retained state plus 32 MB headroom (logged as a warning)
  when the prepared state itself exceeds it. Never extend the warm-up's time budget, since foreground
  calls queue behind it on the playback owner. A persistent warm-up that times out runs again in an
  isolated context (`WARM_UP_TIMEOUT_MS`, `WARM_UP_MEMORY_LIMIT`, own thread); what it compiles with
  `mb.code.load` reaches the shared `CodeCache`, which the persistent context loads on its next call.
  Without this a YouTube player too slow to prepare in 20 s (TCL ARMv7: about 25 s) is never cached and
  signed-in TV streams fall back to anonymous clients. `PluginRuntimeWarmUpDeviceTest` covers both.
  QuickJS builds `MemoryUsage` from native code, so `app/proguard-rules.pro` keeps its constructor; device
  tests run unshrunk and cannot catch a stripped JNI target. After using another natively constructed
  library class, check it in a shrunk `:app:assembleGithubNightly` APK (`apkanalyzer dex packages`).
  Deduplicate provider preparation and do not invent account-independent token caches.

- Initial prepared-network video joins require current-video media coverage before attaching the
  visible surface. Use Media3 ForwardingRenderer only for the finite initial readiness phase;
  retain the normal audio renderer, clock, exceptions and ongoing buffering behavior. Do not
  count stale audio-only buffer snapshots, headers, another item, or another period as video
  prebuffer proof. Local file/content presentation keeps its existing path.
