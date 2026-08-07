package org.example.state.email

import org.example.state.State

class EmailPartTwoState: State {
    override fun process(character: String): State {
        return when {
            character == " " ||
            character == "@" ->
                EmailInvalidState()
            character == "." ->
                EmailPeriodState()
            else -> this
        }
    }
}