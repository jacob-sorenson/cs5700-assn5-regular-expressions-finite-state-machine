package org.example.state.integer
import org.example.state.State
import org.example.util.CharacterCategories

class IntegerStartState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isNonZeroDigit(character) ->
                IntegerDigitState()

            else ->
                IntegerInvalidState()
        }
    }

    override fun isAccepting(): Boolean {
        return false

    }
}