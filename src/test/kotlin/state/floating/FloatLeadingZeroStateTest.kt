package org.example.state.floating

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertIs

class FloatLeadingZeroStateTest {

    @Test
    fun `is not accepting`() {
        assertFalse(FloatLeadingZeroState().isAccepting())
    }

    @Test
    fun `decimal point transitions to decimal-point state`() {
        assertIs<FloatDecimalPointState>(FloatLeadingZeroState().process("."))
    }

    @Test
    fun `other input transitions to invalid state`() {
        listOf("0", "1", "a", "", "12").forEach { character ->
            assertIs<FloatInvalidState>(FloatLeadingZeroState().process(character))
        }
    }
}
