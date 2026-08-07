package org.example.state.email

import org.example.state.State

class EmailPartThreeState: State {
    override fun process(character: String): State {
        return when {
            character == " " ||
                    character == "." ||
                    character == "@" ->
                EmailInvalidState()
            else ->
                this
        }
    }

    override fun isAccepting(): Boolean {
        return true
    }
}