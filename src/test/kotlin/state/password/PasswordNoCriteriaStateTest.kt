package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class PasswordNoCriteriaStateTest {

    @Test
    fun `is not accepting`() = assertFalse(PasswordNoCriteriaState().isAccepting())

    @Test
    fun `capital transitions to capital-only state`() {
        assertIs<PasswordCapitalOnlyState>(PasswordNoCriteriaState().process("A"))
    }

    @Test
    fun `qualifying special transitions to special-only state`() {
        "!@#$%&*".forEach {
            assertIs<PasswordSpecialOnlyState>(PasswordNoCriteriaState().process(it.toString()))
        }
    }

    @Test
    fun `lowercase letters and digits remain in same state`() {
        val state = PasswordNoCriteriaState()
        listOf("a", "z", "0", "9").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `unsupported punctuation transitions to invalid state`() {
        listOf("^", ";", "(", "}").forEach {
            assertIs<PasswordInvalidState>(PasswordNoCriteriaState().process(it))
        }
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<PasswordInvalidState>(PasswordNoCriteriaState().process(" "))
    }
}
