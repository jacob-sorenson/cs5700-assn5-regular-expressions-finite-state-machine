package org.example.state.binary

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class BinaryInvalidStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(BinaryInvalidState().isAccepting())
    }

    @Test
    fun `all input remains in the same invalid state`() {
        val state = BinaryInvalidState()

        listOf("0", "1", "2", "a", "", "10").forEach { character ->
            assertSame(state, state.process(character))
        }
    }
}
