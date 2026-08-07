package org.example.detector

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class DetectorTest {

    @Test
    fun `test returns the result supplied by a detector implementation`() {
        val detector = object : Detector {
            override fun test(input: String): Boolean = input == "accepted"
        }

        assertTrue(detector.test("accepted"))
        assertFalse(detector.test("rejected"))
    }
}
