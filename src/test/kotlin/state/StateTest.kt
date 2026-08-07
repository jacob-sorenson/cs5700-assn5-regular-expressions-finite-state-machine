package org.example.state

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class StateTest {

    @Test
    fun `state is non-accepting by default`() {
        val state = object : State {
            override fun process(character: String): State = this
        }

        assertSame(state, state.process("a"))
        assertFalse(state.isAccepting())
    }
}
