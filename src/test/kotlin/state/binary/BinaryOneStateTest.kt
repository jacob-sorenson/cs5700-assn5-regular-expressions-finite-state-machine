package org.example.state.binary

import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertSame
import kotlin.test.assertTrue

class BinaryOneStateTest {

    @Test
    fun `is accepting`() {
        assertTrue(BinaryOneState().isAccepting())
    }

    @Test
    fun `one remains in the same state`() {
        val state = BinaryOneState()

        assertSame(state, state.process("1"))
    }

    @Test
    fun `zero transitions to zero state`() {
        assertIs<BinaryZeroState>(BinaryOneState().process("0"))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("2", "a", "", "10").forEach { character ->
            assertIs<BinaryInvalidState>(BinaryOneState().process(character))
        }
    }
}
