package org.example.state.password

import org.example.state.State
import org.example.util.CharacterCategories

class PasswordCapitalOnlyState: State {
    override fun process(character: String): State {
        return when {
            CharacterCategories.isAlphaNumeric(character) ->
                this

            CharacterCategories.isPasswordSpecial(character) ->
                PasswordCriteriaMetSpecialEndState()

            else ->
                PasswordInvalidState()
        }
    }
}
