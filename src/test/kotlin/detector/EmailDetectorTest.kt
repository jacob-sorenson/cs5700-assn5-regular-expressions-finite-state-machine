package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class EmailDetectorTest {

    private val detector = EmailDetector()

    @Test
    fun `accepts every valid email example from assignment`() {
        listOf(
            "a@b.c",
            "joseph.ditton@usu.edu",
            "{}*$.&$*(@*$%&.*&*",
        ).forEach(::assertAccepted)
    }

    @Test
    fun `accepts punctuation and periods in part one`() {
        listOf(".@b.c", "a.b.c@domain.tld", "!#$%&*()@x.y").forEach(::assertAccepted)
    }

    @Test
    fun `rejects every invalid email example from assignment`() {
        listOf(
            "@b.c",
            "a@b@c.com",
            "a.b@b.b.c",
            "joseph ditton@usu.edu",
        ).forEach(::assertRejected)
    }

    @Test
    fun `rejects empty part one two or three`() {
        listOf("", "@b.c", "a@.c", "a@b.").forEach(::assertRejected)
    }

    @Test
    fun `rejects missing or extra separators`() {
        listOf("abc", "a.b.c", "a@bc", "a@@b.c", "a@b..c", "a@b.c.d").forEach(::assertRejected)
    }

    @Test
    fun `rejects a space in every email part`() {
        listOf("a b@c.d", "ab@c d.e", "ab@cd.e f").forEach(::assertRejected)
    }

    @Test
    fun `single-character strings do not form an email`() {
        listOf("a", "@", ".").forEach(::assertRejected)
    }

    private fun assertAccepted(input: String) {
        assertTrue(detector.test(input), "Expected '$input' to be accepted")
    }

    private fun assertRejected(input: String) {
        assertFalse(detector.test(input), "Expected '$input' to be rejected")
    }
}
