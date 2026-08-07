package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertSame
import kotlin.test.assertTrue

class PasswordCriteriaMetStateTest {

    @Test
    fun `is accepting`() = assertTrue(PasswordCriteriaMetState().isAccepting())

    @Test
    fun `qualifying special transitions to special-end state`() {
        "!@#$%&*".forEach {
            assertIs<PasswordCriteriaMetSpecialEndState>(PasswordCriteriaMetState().process(it.toString()))
        }
    }

    @Test
    fun `ordinary alphanumeric characters remain in same accepting state`() {
        val state = PasswordCriteriaMetState()
        listOf("A", "a", "0").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `unsupported punctuation transitions to invalid state`() {
        listOf("^", ";", "(", "}").forEach {
            assertIs<PasswordInvalidState>(PasswordCriteriaMetState().process(it))
        }
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<PasswordInvalidState>(PasswordCriteriaMetState().process(" "))
    }
}
