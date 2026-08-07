package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class EmailPartOneStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailPartOneState().isAccepting())

    @Test
    fun `at sign transitions to at-sign state`() {
        assertIs<EmailAtSignState>(EmailPartOneState().process("@"))
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<EmailInvalidState>(EmailPartOneState().process(" "))
    }

    @Test
    fun `other characters remain in same part-one state`() {
        val state = EmailPartOneState()
        listOf("a", ".", "#").forEach { assertSame(state, state.process(it)) }
    }
}
