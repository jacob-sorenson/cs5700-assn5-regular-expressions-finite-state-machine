package org.example.detector

import org.example.state.State
import org.example.state.password.PasswordNoCriteriaState

class PasswordDetector: AbstractDetector() {
    override fun buildInitialState(): State {
        return PasswordNoCriteriaState()
    }

    override fun meetsAdditionalRequirements(input: String): Boolean {
        return input.length >= 8
    }
}
