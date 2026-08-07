package org.example.state.floating

import org.example.state.State
import org.example.util.CharacterCategories

class FloatWholeNumberState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isDigit(character) ->
                FloatWholeNumberState()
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
