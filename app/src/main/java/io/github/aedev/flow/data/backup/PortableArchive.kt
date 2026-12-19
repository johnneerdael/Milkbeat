package io.github.aedev.flow.data.backup

import java.security.SecureRandom
import javax.crypto.Cipher
import javax.crypto.SecretKeyFactory
import javax.crypto.spec.GCMParameterSpec
import javax.crypto.spec.PBEKeySpec
import javax.crypto.spec.SecretKeySpec

internal object PortableArchive {
    private val magic = "Milkbeat1".encodeToByteArray()
    private val random = SecureRandom()

    fun encrypted(bytes: ByteArray) = bytes.size >= magic.size && bytes.copyOf(magic.size).contentEquals(magic)

    private fun cipher(
        mode: Int,
        password: CharArray,
        header: ByteArray,
    ): Cipher {
        val salt = header.copyOfRange(magic.size, magic.size + 16)
        val spec = PBEKeySpec(password, salt, 600_000, 256)
        val key =
            try {
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).encoded
            } finally {
                spec.clearPassword()
            }
        return try {
            Cipher.getInstance("AES/GCM/NoPadding").apply {
                init(mode, SecretKeySpec(key, "AES"), GCMParameterSpec(128, header, magic.size + 16, 12))
                updateAAD(header)
            }
        } finally {
            key.fill(0)
        }
    }

    fun seal(
        data: ByteArray,
        password: CharArray,
    ): ByteArray {
        require(password.size >= 12)
        val header = magic + ByteArray(28).also(random::nextBytes)
        return header + cipher(Cipher.ENCRYPT_MODE, password, header).doFinal(data)
    }

    fun open(
        data: ByteArray,
        password: CharArray,
    ): ByteArray {
        val size = magic.size + 28
        require(encrypted(data) && data.size >= size + 16)
        return cipher(Cipher.DECRYPT_MODE, password, data.copyOf(size)).doFinal(data, size, data.size - size)
    }
}
