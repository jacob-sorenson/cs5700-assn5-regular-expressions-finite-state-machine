package org.example.state.password

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class PasswordSpecialOnlyStateTest {

    @Test
    fun `is not accepting`() = assertFalse(PasswordSpecialOnlyState().isAccepting())

    @Test
    fun `capital transitions to criteria-met state`() {
        assertIs<PasswordCriteriaMetState>(PasswordSpecialOnlyState().process("A"))
    }

    @Test
    fun `lowercase letters and digits remain in same state`() {
        val state = PasswordSpecialOnlyState()
        listOf("a", "z", "0", "9").forEach { assertSame(state, state.process(it)) }
    }

    @Test
    fun `special characters remain in same state`() {
        val state = PasswordSpecialOnlyState()
        "!@#$%&*".forEach { assertSame(state, state.process(it.toString())) }
    }

    @Test
    fun `unsupported punctuation transitions to invalid state`() {
        listOf("^", ";", "(", "}").forEach {
            assertIs<PasswordInvalidState>(PasswordSpecialOnlyState().process(it))
        }
    }

    @Test
    fun `space transitions to invalid state`() {
        assertIs<PasswordInvalidState>(PasswordSpecialOnlyState().process(" "))
    }
}
