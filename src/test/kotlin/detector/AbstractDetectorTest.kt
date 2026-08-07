package org.example.detector

import org.example.state.State
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AbstractDetectorTest {

    @Test
    fun `test processes every character in order and returns accepting state result`() {
        val detector = RecordingDetector(acceptWhen = "abc")

        assertTrue(detector.test("abc"))
        assertEquals(listOf("a", "b", "c"), detector.processedCharacters)
    }

    @Test
    fun `test returns false when final state is not accepting`() {
        val detector = RecordingDetector(acceptWhen = "abc")

        assertFalse(detector.test("abd"))
    }

    @Test
    fun `empty input checks the initial state without processing characters`() {
        val detector = RecordingDetector(acceptWhen = "")

        assertTrue(detector.test(""))
        assertTrue(detector.processedCharacters.isEmpty())
    }

    @Test
    fun `test builds a fresh initial state for every invocation`() {
        val detector = RecordingDetector(acceptWhen = "a")

        assertTrue(detector.test("a"))
        assertTrue(detector.test("a"))

        assertEquals(2, detector.initialStateBuildCount)
        assertEquals(listOf("a", "a"), detector.processedCharacters)
    }

    @Test
    fun `additional requirements receive the original input and can reject it`() {
        val detector = RecordingDetector(
            acceptWhen = "abc",
            additionalRequirement = { it != "abc" },
        )

        assertFalse(detector.test("abc"))
        assertEquals(listOf("abc"), detector.requirementInputs)
    }

    @Test
    fun `accepting state is not queried when additional requirements fail`() {
        val detector = RecordingDetector(
            acceptWhen = "abc",
            additionalRequirement = { false },
        )

        assertFalse(detector.test("abc"))
        assertEquals(0, detector.acceptanceCheckCount)
    }

    private class RecordingDetector(
        private val acceptWhen: String,
        private val additionalRequirement: (String) -> Boolean = { true },
    ) : AbstractDetector() {
        val processedCharacters = mutableListOf<String>()
        val requirementInputs = mutableListOf<String>()
        var initialStateBuildCount = 0
            private set
        var acceptanceCheckCount = 0
            private set

        override fun buildInitialState(): State {
            initialStateBuildCount++
            return RecordingState("")
        }

        override fun meetsAdditionalRequirements(input: String): Boolean {
            requirementInputs += input
            return additionalRequirement(input)
        }

        private inner class RecordingState(private val consumed: String) : State {
            override fun process(character: String): State {
                processedCharacters += character
                return RecordingState(consumed + character)
            }

            override fun isAccepting(): Boolean {
                acceptanceCheckCount++
                return consumed == acceptWhen
            }
        }
    }
}
