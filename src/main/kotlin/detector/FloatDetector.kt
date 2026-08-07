package org.example.detector

import org.example.state.State
import org.example.state.floating.FloatStartState

class FloatDetector: AbstractDetector() {
    override fun buildInitialState(): State {
        return FloatStartState()
    }

}