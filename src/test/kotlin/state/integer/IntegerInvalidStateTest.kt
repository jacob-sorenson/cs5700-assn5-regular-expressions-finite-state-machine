package org.example.state.integer

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class IntegerInvalidStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(IntegerInvalidState().isAccepting())
    }

    @Test
    fun `all input remains in the same invalid state`() {
        val state = IntegerInvalidState()

        listOf("0", "5", "a", ".", "", "12").forEach { character ->
            assertSame(state, state.process(character))
        }
    }
}
