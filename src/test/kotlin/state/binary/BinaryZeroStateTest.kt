package org.example.state.binary

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs
import kotlin.test.assertSame

class BinaryZeroStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(BinaryZeroState().isAccepting())
    }

    @Test
    fun `one transitions to one state`() {
        assertIs<BinaryOneState>(BinaryZeroState().process("1"))
    }

    @Test
    fun `zero remains in the same state`() {
        val state = BinaryZeroState()

        assertSame(state, state.process("0"))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("2", "a", "", "10").forEach { character ->
            assertIs<BinaryInvalidState>(BinaryZeroState().process(character))
        }
    }
}
