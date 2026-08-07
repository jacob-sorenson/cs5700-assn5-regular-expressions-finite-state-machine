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

    fun isLowerCase(character: String): Boolean {
        return character.length == 1 &&
                character[0].toString() in "a".."z"
    }

    fun isAlphaNumeric(character: String): Boolean {

        return isDigit(character) ||
                isLowerCase(character) ||
                isCapital(character)

    }

    fun isPasswordSpecial(character: String): Boolean {
            return character.length == 1 &&
                    "!@#$%&*".contains(character)
        }
}