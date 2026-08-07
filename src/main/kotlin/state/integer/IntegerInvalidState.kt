package org.example.state.integer

import org.example.state.State

class IntegerInvalidState: State {

    override fun process(character: String): State {
        return this
    }

    override fun isAccepting(): Boolean {
        return false
    }
}