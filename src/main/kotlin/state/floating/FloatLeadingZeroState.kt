package org.example.state.floating

import org.example.state.State

class FloatLeadingZeroState: State {
    override fun process(character: String): State {
        return when {
            character == "." ->
                FloatDecimalPointState()
            else ->
                FloatInvalidState()
        }
    }

    override fun isAccepting(): Boolean {
        return false
    }
}