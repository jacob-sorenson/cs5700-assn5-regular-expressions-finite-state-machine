package org.example.state.integer

import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertSame
import kotlin.test.assertTrue

class IntegerDigitStateTest {

    @Test
    fun `is accepting`() {
        assertTrue(IntegerDigitState().isAccepting())
    }

    @Test
    fun `digit remains in the same state`() {
        val state = IntegerDigitState()

        listOf("0", "5", "9").forEach { character ->
            assertSame(state, state.process(character))
        }
    }

    @Test
    fun `non-digit transitions to invalid state`() {
        listOf("a", ".", "-", "", "12").forEach { character ->
            assertIs<IntegerInvalidState>(IntegerDigitState().process(character))
        }
    }
}
