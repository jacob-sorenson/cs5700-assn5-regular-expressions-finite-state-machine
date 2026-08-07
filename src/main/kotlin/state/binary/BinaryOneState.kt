package org.example.state.binary

import org.example.state.State

class BinaryOneState: State {
    override fun process(character: String): State {
        return when {
            character == "1" ->
                this
            character == "0" ->
                BinaryZeroState()
            else ->
                BinaryInvalidState()
        }
    }

    override fun isAccepting(): Boolean {
        return true
    }
}