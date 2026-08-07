package org.example.detector

import org.example.state.State
import org.example.state.email.EmailStartState

class EmailDetector: AbstractDetector() {
    override fun buildInitialState(): State {
        return EmailStartState()
    }
}