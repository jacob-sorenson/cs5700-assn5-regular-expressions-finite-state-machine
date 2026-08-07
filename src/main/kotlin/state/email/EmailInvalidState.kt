package org.example.state.email

import org.example.state.State

class EmailInvalidState: State {
    override fun process(character: String): State {
        return this
    }
}