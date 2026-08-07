package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class PasswordDetectorTest {

    private val detector = PasswordDetector()

    @Test
    fun `accepts every valid password example from assignment`() {
        listOf(
            "aaaaH!aa",
            "1234567*9J",
            "asdpoihj;loikjasdf;ijp;lij2309jasd;lfkm20ij@aH",
        ).forEach(::assertAccepted)
    }

    @Test
    fun `rejects every invalid password example from assignment`() {
        listOf("a", "aaaaaaa!", "aaaHaaaaa", "Abbbbbbb!").forEach(::assertRejected)
    }

    @Test
    fun `accepts password at minimum length boundary`() {
        assertAccepted("A!aaaaaa")
    }

    @Test
    fun `rejects qualifying password below minimum length`() {
        assertRejected("A!aaaaa")
    }

    @Test
    fun `rejects password missing exactly the capital criterion`() {
        assertRejected("a!aaaaaa")
    }

    @Test
    fun `rejects password missing exactly the special criterion`() {
        assertRejected("Aaaaaaaa")
    }

    @Test
    fun `rejects password ending in a qualifying special character`() {
        "!@#$%&*".forEach { special -> assertRejected("Aaaaaaa$special") }
    }

    @Test
    fun `characters outside special set do not satisfy special criterion`() {
        listOf("^", ";", "(", "}").forEach { character ->
            assertRejected("Aaaaaaa$character")
        }
    }

    @Test
    fun `ordinary alphanumeric characters may follow the required special character`() {
        listOf("a", "Z", "0").forEach { character ->
            assertAccepted("A!aaaaa$character")
        }
    }

    @Test
    fun `characters classified as special cannot end the password`() {
        listOf("^", ";", "(", "}").forEach { character ->
            assertRejected("A!aaaaa$character")
        }
    }

    @Test
    fun `space makes a password invalid`() {
        assertRejected("A!aaaaa ")
    }

    @Test
    fun `rejects empty and single-character passwords`() {
        listOf("", "A", "!").forEach(::assertRejected)
    }

    @Test
    fun `rejects password violating multiple requirements`() {
        listOf("aaaaaaaa", "!!!!!!!!", "12345678").forEach(::assertRejected)
    }

    private fun assertAccepted(input: String) {
        assertTrue(detector.test(input), "Expected '$input' to be accepted")
    }

    private fun assertRejected(input: String) {
        assertFalse(detector.test(input), "Expected '$input' to be rejected")
    }
}
