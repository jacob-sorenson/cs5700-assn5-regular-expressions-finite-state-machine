package org.example.state.binary

import org.example.state.State

class BinaryInvalidState: State {
    override fun process(character: String): State {
        return this
    }
}