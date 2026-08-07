package org.example.state.floating

import org.example.state.State
import org.example.util.CharacterCategories

class FloatStartState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isNonZeroDigit(character) ->
                FloatWholeNumberState()
            character == "0" ->
                FloatLeadingZeroState()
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