package org.example.state.binary

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class BinaryStartStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(BinaryStartState().isAccepting())
    }

    @Test
    fun `one transitions to one state`() {
        assertIs<BinaryOneState>(BinaryStartState().process("1"))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("0", "2", "a", "", "10").forEach { character ->
            assertIs<BinaryInvalidState>(BinaryStartState().process(character))
        }
    }
}
