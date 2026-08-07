package org.example.util

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class CharacterCategoriesTest {

    @Test
    fun `digit recognizes only one ASCII digit`() {
        listOf("0", "5", "9").forEach { assertTrue(CharacterCategories.isDigit(it)) }
        listOf("", "10", "a", "-", "٠").forEach { assertFalse(CharacterCategories.isDigit(it)) }
    }

    @Test
    fun `non-zero digit recognizes only ASCII one through nine`() {
        listOf("1", "5", "9").forEach { assertTrue(CharacterCategories.isNonZeroDigit(it)) }
        listOf("", "0", "10", "a", "٠").forEach { assertFalse(CharacterCategories.isNonZeroDigit(it)) }
    }

    @Test
    fun `capital recognizes only one ASCII uppercase letter`() {
        listOf("A", "M", "Z").forEach { assertTrue(CharacterCategories.isCapital(it)) }
        listOf("", "AA", "a", "1", "É").forEach { assertFalse(CharacterCategories.isCapital(it)) }
    }

    @Test
    fun `lowercase recognizes only one ASCII lowercase letter`() {
        listOf("a", "m", "z").forEach { assertTrue(CharacterCategories.isLowerCase(it)) }
        listOf("", "aa", "A", "1", "é").forEach { assertFalse(CharacterCategories.isLowerCase(it)) }
    }
}
