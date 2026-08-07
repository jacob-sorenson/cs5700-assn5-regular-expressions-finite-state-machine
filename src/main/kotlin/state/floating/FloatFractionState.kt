package org.example.state.floating

import org.example.state.State
import org.example.util.CharacterCategories

class FloatFractionState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isDigit(character) ->
                FloatFractionState()
            else ->
                FloatInvalidState()
        }
    }

    override fun isAccepting(): Boolean {
        return true
    }
}