package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class EmailAtSignStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailAtSignState().isAccepting())

    @Test
    fun `ordinary character transitions to part two`() {
        listOf("a", "#").forEach { assertIs<EmailPartTwoState>(EmailAtSignState().process(it)) }
    }

    @Test
    fun `space period and another at sign transition to invalid state`() {
        listOf(" ", ".", "@").forEach {
            assertIs<EmailInvalidState>(EmailAtSignState().process(it))
        }
    }
}
