package org.example

import org.example.detector.*

fun runTest(detector: Detector, input: String, expected: Boolean) {
    val actual = detector.test(input)
    val status = if (expected == actual) "PASS" else "FAIL"
    println("Input: \"$input\" | Expected: $expected | Actual: $actual | $status")
}

fun main() {
    var detector: Detector

    // Integer Detector
    detector = IntegerDetector()
    println("--Integer Detector--")
    runTest(detector, "1", true)
    runTest(detector, "112341234", true)
    runTest(detector, "1asdfasdf", false)
    runTest(detector, "a123", false)
    println("")

    // Float Detector
    detector = FloatDetector()
    println("--Float Detector--")
    runTest(detector, "1.2", true)
    runTest(detector, "1123.41234", true)
    runTest(detector, "2.0", true)
    runTest(detector, "0", false)
    runTest(detector, "a1.0", false)
    runTest(detector, "23.", false)
    runTest(detector, "23.a", false)
    runTest(detector, "2.000000000", true)
    runTest(detector, "02.4", false)
    println("")

    // Binary Detector
    detector = BinaryDetector()
    println("--Binary Detector--")
    runTest(detector, "0", false)
    runTest(detector, "1", true)
    runTest(detector, "10", false)
    runTest(detector, "11", true)
    runTest(detector, "12", false)
    runTest(detector, "101", true)
    runTest(detector, "1001001", true)
    runTest(detector, "1001a01", false)
    println("")

    // Email Detector
    detector = EmailDetector()
    println("--Email Detector--")
    runTest(detector, "jake.sorenson@gmail.com",true)
    runTest(detector, "a@b.C", true)
    runTest(detector, "!#$*.(){}jkls@abc.defg", true)
    runTest(detector, "", false)
    runTest(detector,"jake sorenson@gmail.com", false)
    runTest(detector, "adb@def@ghi.com", false)
    runTest(detector, "@abc.xyz", false)
    runTest(detector, ".@bac.xyz", true)
    runTest(detector, "jake@b@d.com", false)
    runTest(detector, "kask@ jklj.com", false)
    runTest(detector, "lkasjd@.lskdj.com", false)
    runTest(detector, "lkasjd@.lkasjd", false)
    runTest(detector, "lkasjd@@kkk.lkasjd", false)
    runTest(detector, "jake.sorenson@gmail.c@m", false)
    runTest(detector, "jake.sorenson@gmail.c.m", false)
    runTest(detector, "jake.sorenson@gmail.c m", false)
    println("")


    // Password Detector
    detector = PasswordDetector()
    println("--Password Detector--")
    runTest(detector, "aA#", false)
    runTest(detector, "aB#abcde", true)
    runTest(detector, "aaaaaaaa", false)
    runTest(detector, "passWord$", false)
    runTest(detector, "pas^Word", false)
    runTest(detector, "pas^Word&d", false)
    runTest(detector, "123!kdAei43",true)
    runTest(detector, "!@#%^&()A", false)
    runTest(detector, "!@#%^&(F){}", false)
    runTest(detector, "AAAAAAAAA#", false)
    runTest(detector, "aAaAAAAAAAAA#F", true)
    runTest(detector,"12s5deAa0^; ", false)
    println("")

}
