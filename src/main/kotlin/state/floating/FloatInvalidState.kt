package org.example.state.floating

import org.example.state.State

class FloatInvalidState: State {
    override fun process(character: String): State {
        return this
    }

    override fun isAccepting(): Boolean {
        return false
    }
}