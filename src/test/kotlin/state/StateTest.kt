package org.example.state

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class StateTest {

    @Test
    fun `state implementation can process input and report acceptance`() {
        val state = object : State {
            override fun process(character: String): State = this
            override fun isAccepting(): Boolean = false
        }

        assertSame(state, state.process("a"))
        assertFalse(state.isAccepting())
    }
}
