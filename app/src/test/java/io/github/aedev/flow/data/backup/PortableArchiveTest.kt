package io.github.aedev.flow.data.backup

import org.junit.Assert.assertArrayEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertThrows
import org.junit.Test
import java.security.GeneralSecurityException
import java.util.UUID

class PortableArchiveTest {
    @Test
    fun authenticatedRoundTrip() {
        val password = UUID.randomUUID().toString().toCharArray()
        val payload = UUID.randomUUID().toString().encodeToByteArray()
        val archive = PortableArchive.seal(payload, password)
        assertFalse(archive.contentEquals(PortableArchive.seal(payload, password)))
        assertArrayEquals(payload, PortableArchive.open(archive, password))
        assertThrows(GeneralSecurityException::class.java) {
            PortableArchive.open(archive, password.reversedArray())
        }
        archive[archive.lastIndex] = (archive.last().toInt() xor 1).toByte()
        assertThrows(GeneralSecurityException::class.java) {
            PortableArchive.open(archive, password)
        }
    }
}
