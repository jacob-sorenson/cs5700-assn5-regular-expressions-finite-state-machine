plugins {
    kotlin("jvm") version "2.4.0"
    jacoco
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(26)
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}

jacoco {
    toolVersion = "0.8.14"
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)

    reports {
        html.required = true
        xml.required = true
    }
}

tasks.jacocoTestCoverageVerification {
    dependsOn(tasks.test)

    violationRules {
        rule {
            element = "CLASS"
            includes = listOf(
                "org.example.detector.BinaryDetector",
                "org.example.detector.FloatDetector",
                "org.example.state.binary.*",
                "org.example.state.floating.*",
            )

            listOf("INSTRUCTION", "LINE", "BRANCH", "METHOD", "CLASS").forEach { counterName ->
                limit {
                    counter = counterName
                    minimum = "1.0".toBigDecimal()
                }
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}
