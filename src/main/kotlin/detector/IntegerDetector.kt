package org.example.detector
import org.example.state.State
import org.example.state.integer.IntegerStartState

class IntegerDetector: AbstractDetector() {
    override fun buildInitialState(): State {
        return IntegerStartState()
    }
}