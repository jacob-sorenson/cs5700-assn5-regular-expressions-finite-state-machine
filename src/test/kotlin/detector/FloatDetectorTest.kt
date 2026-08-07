package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FloatDetectorTest {

    private val detector = FloatDetector()

    @Test
    fun `accepts assignment examples and floats with digits on both sides of decimal point`() {
        listOf(
            "1.0",
            "123.34",
            "0.20000",
            "12349871234.12340981234098",
            "0.0",
            "0.5",
        ).forEach { input ->
            assertTrue(detector.test(input), "Expected '$input' to be accepted")
        }
    }

    @Test
    fun `accepts floats without a whole-number digit`() {
        listOf(".123", ".0", ".5").forEach { input ->
            assertTrue(detector.test(input), "Expected '$input' to be accepted")
        }
    }

    @Test
    fun `rejects empty input and values without a fractional digit`() {
        listOf("", ".", "0", "1", "0.", "12.").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects leading zeroes before decimal point`() {
        listOf("012.4", "00.1", "01.2", "007.5").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects signs whitespace letters and multiple decimal points`() {
        listOf(
            "123.123.",
            "123.02a",
            "-1.0",
            "+1.0",
            " 1.0",
            "1.0 ",
            "1.a",
            "a.1",
            "1.2.3",
        ).forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `starts from a fresh state after a rejected input`() {
        assertFalse(detector.test("invalid"))
        assertTrue(detector.test("12.34"))
    }
}
