package org.example.state.integer

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class IntegerStartStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(IntegerStartState().isAccepting())
    }

    @Test
    fun `non-zero digit transitions to digit state`() {
        listOf("1", "5", "9").forEach { character ->
            assertIs<IntegerDigitState>(IntegerStartState().process(character))
        }
    }

    @Test
    fun `zero and non-digits transition to invalid state`() {
        listOf("0", "a", "-", "", "12").forEach { character ->
            assertIs<IntegerInvalidState>(IntegerStartState().process(character))
        }
    }
}
