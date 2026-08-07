package org.example.state.password

import org.example.state.State
import org.example.util.CharacterCategories

class PasswordCriteriaMetSpecialEndState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isAlphaNumeric(character) ->
                PasswordCriteriaMetState()

            CharacterCategories.isPasswordSpecial(character) -> this

            else ->
                PasswordInvalidState()
        }
    }
}
