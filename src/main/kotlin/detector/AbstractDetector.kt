package org.example.detector

import org.example.state.State

abstract class AbstractDetector: Detector {

    protected lateinit var currentState: State

    /**
     * Template Method.
     *
     * Defines the fixed workflow used by every detector:
     * 1. Build the initial state.
     * 2. Process the input one character at a time.
     * 3. Check detector-specific additional requirements.
     * 4. Ask the final state whether it is accepting.
     *
     * Subclasses customize the workflow through
     * buildInitialState() and, when needed,
     * meetsAdditionalRequirements().
     */

    final override fun test(input: String): Boolean {
        currentState = buildInitialState()

        for (character in input) {
            currentState = currentState.process(character.toString())
        }

        return meetsAdditionalRequirements(input) &&
                currentState.isAccepting()
    }

    /**
     * Hook implemented by each concrete detector
     * to supply the first state in its state machine.
     */
    protected abstract fun buildInitialState(): State



    /**
     * Optional hook for requirements that should not
     * be modeled as state transitions.
     */
    protected open fun meetsAdditionalRequirements(input: String): Boolean = true
}