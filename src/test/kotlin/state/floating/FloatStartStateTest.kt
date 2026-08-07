package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class FloatStartStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(FloatStartState().isAccepting())
    }

    @Test
    fun `non-zero digit transitions to whole-number state`() {
        listOf("1", "5", "9").forEach { character ->
            assertIs<FloatWholeNumberState>(FloatStartState().process(character))
        }
    }

    @Test
    fun `zero transitions to leading-zero state`() {
        assertIs<FloatLeadingZeroState>(FloatStartState().process("0"))
    }

    @Test
    fun `decimal point transitions to decimal-point state`() {
        assertIs<FloatDecimalPointState>(FloatStartState().process("."))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("a", "-", "", "12").forEach { character ->
            assertIs<FloatInvalidState>(FloatStartState().process(character))
        }
    }
}
