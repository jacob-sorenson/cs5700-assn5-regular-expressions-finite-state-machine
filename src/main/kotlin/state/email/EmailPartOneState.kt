package org.example.state.email

import org.example.state.State

class EmailPartOneState: State {
    override fun process(character: String): State {
        return when {
            character == "@" ->
                EmailAtSignState()
            character == " " ->
                EmailInvalidState()
            else -> this
        }
    }
}