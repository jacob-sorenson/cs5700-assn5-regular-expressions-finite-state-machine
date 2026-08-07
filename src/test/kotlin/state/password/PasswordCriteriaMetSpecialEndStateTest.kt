package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class PasswordCriteriaMetSpecialEndStateTest {

    @Test
    fun `is not accepting`() = assertFalse(PasswordCriteriaMetSpecialEndState().isAccepting())

    @Test
    fun `qualifying special remains in same non-accepting state`() {
        val state = PasswordCriteriaMetSpecialEndState()
        "!@#$%&*".forEach { assertSame(state, state.process(it.toString())) }
    }

    @Test
    fun `ordinary alphanumeric character transitions back to criteria-met state`() {
        listOf("A", "a", "0").forEach {
            assertIs<PasswordCriteriaMetState>(PasswordCriteriaMetSpecialEndState().process(it))
        }
    }

    @Test
    fun `other special characters remain in same non-accepting state`() {
        val state = PasswordCriteriaMetSpecialEndState()
        listOf("^", ";", "(", "}").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<PasswordInvalidState>(PasswordCriteriaMetSpecialEndState().process(" "))
    }
}
