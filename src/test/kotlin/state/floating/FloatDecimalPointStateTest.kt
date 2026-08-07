package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class FloatDecimalPointStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(FloatDecimalPointState().isAccepting())
    }

    @Test
    fun `digit transitions to fraction state`() {
        listOf("0", "5", "9").forEach { character ->
            assertIs<FloatFractionState>(FloatDecimalPointState().process(character))
        }
    }

    @Test
    fun `non-digit transitions to invalid state`() {
        listOf(".", "a", "-", "", "12").forEach { character ->
            assertIs<FloatInvalidState>(FloatDecimalPointState().process(character))
        }
    }
}
