package org.example.state.binary

import org.example.state.State

class BinaryStartState: State {
    override fun process(character: String): State {
        return when {
            character == "1" ->
                BinaryOneState()
            else ->
                BinaryInvalidState()
        }
    }
}