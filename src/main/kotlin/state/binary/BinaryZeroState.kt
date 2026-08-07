package org.example.state.binary

import org.example.state.State

class BinaryZeroState: State {
    override fun process(character: String): State {
        return when {
            character == "1" ->
                BinaryOneState()
            character == "0" ->
                this
            else ->
                BinaryInvalidState()
        }
    }
}