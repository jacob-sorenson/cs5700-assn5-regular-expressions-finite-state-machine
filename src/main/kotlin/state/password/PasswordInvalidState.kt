package org.example.state.password

import org.example.state.State

class PasswordInvalidState: State {
    override fun process(character: String): State {
        return this
    }
}
