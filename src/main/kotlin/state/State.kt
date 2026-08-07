package org.example.state

interface State {
    fun process(character: String): State

    fun isAccepting(): Boolean = false

}