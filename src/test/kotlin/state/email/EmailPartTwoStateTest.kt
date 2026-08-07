package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class EmailPartTwoStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailPartTwoState().isAccepting())

    @Test
    fun `period transitions to period state`() {
        assertIs<EmailPeriodState>(EmailPartTwoState().process("."))
    }

    @Test
    fun `space and second at sign transition to invalid state`() {
        listOf(" ", "@").forEach { assertIs<EmailInvalidState>(EmailPartTwoState().process(it)) }
    }

    @Test
    fun `other characters remain in same part-two state`() {
        val state = EmailPartTwoState()
        listOf("a", "#").forEach { assertSame(state, state.process(it)) }
    }
}
