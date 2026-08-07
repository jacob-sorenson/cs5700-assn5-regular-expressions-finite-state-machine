package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class FloatWholeNumberStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(FloatWholeNumberState().isAccepting())
    }

    @Test
    fun `digit remains in whole-number state`() {
        listOf("0", "5", "9").forEach { character ->
            assertIs<FloatWholeNumberState>(FloatWholeNumberState().process(character))
        }
    }

    @Test
    fun `decimal point transitions to decimal-point state`() {
        assertIs<FloatDecimalPointState>(FloatWholeNumberState().process("."))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("a", "-", "", "12").forEach { character ->
            assertIs<FloatInvalidState>(FloatWholeNumberState().process(character))
        }
    }
}
