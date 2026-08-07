package org.example.state.integer

import org.example.state.State
import org.example.util.CharacterCategories

class IntegerDigitState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isDigit(character) ->
                this
            else ->
                IntegerInvalidState()
        }
    }

    override fun isAccepting(): Boolean {
        return true
    }


}