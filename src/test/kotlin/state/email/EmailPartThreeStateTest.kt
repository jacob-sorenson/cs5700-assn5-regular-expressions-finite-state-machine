package org.example.state.email

import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertSame
import kotlin.test.assertTrue

class EmailPartThreeStateTest {

    @Test
    fun `is accepting`() = assertTrue(EmailPartThreeState().isAccepting())

    @Test
    fun `ordinary characters remain in same part-three state`() {
        val state = EmailPartThreeState()
        listOf("a", "#").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `space extra period and at sign transition to invalid state`() {
        listOf(" ", ".", "@").forEach {
            assertIs<EmailInvalidState>(EmailPartThreeState().process(it))
        }
    }
}
