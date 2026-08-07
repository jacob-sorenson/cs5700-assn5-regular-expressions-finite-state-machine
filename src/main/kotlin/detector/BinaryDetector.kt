package org.example.detector

import org.example.state.State
import org.example.state.binary.BinaryStartState

class BinaryDetector: AbstractDetector() {
    override fun buildInitialState(): State {
        return BinaryStartState()
    }
}