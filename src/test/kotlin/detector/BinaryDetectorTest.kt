package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class BinaryDetectorTest {

    private val detector = BinaryDetector()

    @Test
    fun `accepts binary values that start and end with one`() {
        listOf("1", "11", "101", "1001", "110101").forEach { input ->
            assertTrue(detector.test(input), "Expected '$input' to be accepted")
        }
    }

    @Test
    fun `rejects empty input zero and values ending in zero`() {
        listOf("", "0", "10", "100", "1110").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects values with leading zeroes`() {
        listOf("01", "001", "0101").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `rejects non-binary characters`() {
        listOf("2", "1021", "1a1", "-1", "1.1", " 1", "1 ").forEach { input ->
            assertFalse(detector.test(input), "Expected '$input' to be rejected")
        }
    }

    @Test
    fun `starts from a fresh state after a rejected input`() {
        assertFalse(detector.test("invalid"))
        assertTrue(detector.test("101"))
    }
}
