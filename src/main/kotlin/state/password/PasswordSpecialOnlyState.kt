package org.example.state.password

import org.example.state.State
import org.example.util.CharacterCategories

class PasswordSpecialOnlyState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isPasswordSpecial(character) ||
                    CharacterCategories.isDigit(character) ||
                    CharacterCategories.isLowerCase(character) ->
                this

            CharacterCategories.isCapital(character) ->
                PasswordCriteriaMetState()

            else -> PasswordInvalidState()
        }
    }
}
