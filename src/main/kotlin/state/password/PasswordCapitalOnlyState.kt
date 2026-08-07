package org.example.state.password

import org.example.state.State
import org.example.util.CharacterCategories

class PasswordCapitalOnlyState: State {
    override fun process(character: String): State {
        return when {
            character == " " ->
                PasswordInvalidState()

            CharacterCategories.isDigit(character) ||
                    CharacterCategories.isLowerCase(character) ||
                    CharacterCategories.isCapital(character) ->
                this

            else ->
                PasswordCriteriaMetSpecialEndState()
        }
    }
}
