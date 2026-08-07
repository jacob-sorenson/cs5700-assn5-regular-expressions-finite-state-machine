package org.example.detector

import org.example.state.State

abstract class AbstractDetector: Detector {

    protected lateinit var currentState: State

    final override fun test(input: String): Boolean {
        currentState = buildInitialState()

        for (character in input) {
            currentState = currentState.process(character.toString())
        }

        return meetsAdditionalRequirements(input) &&
                currentState.isAccepting()
    }

    protected abstract fun buildInitialState(): State

    protected open fun meetsAdditionalRequirements(input: String): Boolean = true
}