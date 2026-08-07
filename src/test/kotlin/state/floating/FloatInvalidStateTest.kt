package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertSame

class FloatInvalidStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(FloatInvalidState().isAccepting())
    }

    @Test
    fun `all input remains in the same invalid state`() {
        val state = FloatInvalidState()

        listOf("0", "5", "a", ".", "", "12").forEach { character ->
            assertSame(state, state.process(character))
        }
    }
}
