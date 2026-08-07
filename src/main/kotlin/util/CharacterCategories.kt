package org.example.util

object CharacterCategories {

    fun isDigit(character: String): Boolean {
        return character.length == 1 &&
                character[0].toString() in "0" .. "9"
    }

    fun isNonZeroDigit(character: String): Boolean {
        return character.length == 1 &&
                character[0].toString() in "1" .. "9"
    }

    fun isCapital(character: String): Boolean {
        return character.length == 1 &&
                character[0].toString() in "A".."Z"
    }

    //TODO: Maybe Add isPasswordSpecial method
}