package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class EmailStartStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailStartState().isAccepting())

    @Test
    fun `ordinary character including period transitions to part one`() {
        listOf("a", ".", "#").forEach {
            assertIs<EmailPartOneState>(EmailStartState().process(it))
        }
    }

    @Test
    fun `space empty character and at sign transition to invalid state`() {
        listOf(" ", "", "@").forEach {
            assertIs<EmailInvalidState>(EmailStartState().process(it))
        }
    }
}
