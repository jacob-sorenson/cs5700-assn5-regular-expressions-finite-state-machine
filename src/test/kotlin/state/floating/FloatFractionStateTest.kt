package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertTrue

class FloatFractionStateTest {

    @Test
    fun `is accepting`() {
        assertTrue(FloatFractionState().isAccepting())
    }

    @Test
    fun `digit remains in fraction state`() {
        listOf("0", "5", "9").forEach { character ->
            assertIs<FloatFractionState>(FloatFractionState().process(character))
        }
    }

    @Test
    fun `non-digit transitions to invalid state`() {
        listOf(".", "a", "-", "", "12").forEach { character ->
            assertIs<FloatInvalidState>(FloatFractionState().process(character))
        }
    }
}
