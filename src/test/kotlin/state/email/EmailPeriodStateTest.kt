package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class EmailPeriodStateTest {

    @Test
    fun `is not accepting`() = assertFalse(EmailPeriodState().isAccepting())

    @Test
    fun `ordinary character transitions to part three`() {
        listOf("a", "#").forEach { assertIs<EmailPartThreeState>(EmailPeriodState().process(it)) }
    }

    @Test
    fun `space period and at sign transition to invalid state`() {
        listOf(" ", ".", "@").forEach {
            assertIs<EmailInvalidState>(EmailPeriodState().process(it))
        }
    }
}
