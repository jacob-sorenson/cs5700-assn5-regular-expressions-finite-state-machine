package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class PasswordCapitalOnlyStateTest {

    @Test
    fun `is not accepting`() = assertFalse(PasswordCapitalOnlyState().isAccepting())

    @Test
    fun `qualifying special transitions to criteria-met-special-end state`() {
        "!@#$%&*".forEach {
            assertIs<PasswordCriteriaMetSpecialEndState>(PasswordCapitalOnlyState().process(it.toString()))
        }
    }

    @Test
    fun `ordinary alphanumeric characters remain in same state`() {
        val state = PasswordCapitalOnlyState()
        listOf("A", "a", "0").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `other special characters transition to criteria-met-special-end state`() {
        listOf("^", ";", "(", "}").forEach {
            assertIs<PasswordCriteriaMetSpecialEndState>(PasswordCapitalOnlyState().process(it))
        }
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<PasswordInvalidState>(PasswordCapitalOnlyState().process(" "))
    }
}
