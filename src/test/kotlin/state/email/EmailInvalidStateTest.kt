package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class EmailInvalidStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailInvalidState().isAccepting())

    @Test
    fun `every character remains in same invalid state`() {
        val state = EmailInvalidState()
        listOf("a", "@", ".", " ").forEach { assertSame(state, state.process(it)) }
    }
}
