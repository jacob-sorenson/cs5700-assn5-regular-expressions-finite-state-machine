package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class IntegerDetectorTest {

    private val detector = IntegerDetector()

    @Test
    fun `accepts assignment examples and positive integers without leading zeroes`() {
        listOf("1", "123", "3452342352434534524346", "9", "10", "42").forEach { input ->
            assertTrue(detector.test(input), "Expected '$input' to be accepted")
        }
    }

    @Test
    fun `rejects assignment examples`() {
        listOf("", "0123", "132a", "0").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects integers with leading zeroes`() {
        listOf("01", "007", "00").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects signs whitespace decimal points and letters`() {
        listOf("-1", "+1", " 1", "1 ", "1.0", "12a", "a12").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `starts from a fresh state after a rejected input`() {
        assertFalse(detector.test("invalid"))
        assertTrue(detector.test("123"))
    }
}
