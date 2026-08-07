package org.example.state.email

import org.example.state.State

class EmailPeriodState: State {
    override fun process(character: String): State {
        return when {
            character == " " ||
                    character == "." ||
                    character == "@" ->
                EmailInvalidState()
            else ->
                EmailPartThreeState()
        }
    }
}