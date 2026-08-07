package org.example.state.password

import org.example.state.State
import org.example.util.CharacterCategories

class PasswordNoCriteriaState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isLowerCase(character) ||
                    CharacterCategories.isDigit(character) -> this

            CharacterCategories.isCapital(character) ->
                PasswordCapitalOnlyState()

            CharacterCategories.isPasswordSpecial(character) ->
                PasswordSpecialOnlyState()

            else -> PasswordInvalidState()
        }
    }
}
