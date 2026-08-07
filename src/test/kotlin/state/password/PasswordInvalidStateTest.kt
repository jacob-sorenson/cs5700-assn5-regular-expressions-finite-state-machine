package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class PasswordInvalidStateTest {

    @Test
    fun `is not accepting`() = assertFalse(PasswordInvalidState().isAccepting())

    @Test
    fun `every character remains in same invalid state`() {
        val state = PasswordInvalidState()
        listOf("A", "a", "0", "!", " ").forEach { assertSame(state, state.process(it)) }
    }
}
