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

    classDirectories.setFrom(
        files(classDirectories.files.map { directory ->
            fileTree(directory) {
                exclude(
                    "org/example/MainKt*",
                    "org/example/state/State\$DefaultImpls*",
                )
            }
        }),
    )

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
                "org.example.detector.*",
                "org.example.state.*",
                "org.example.state.binary.*",
                "org.example.state.email.*",
                "org.example.state.floating.*",
                "org.example.state.integer.*",
                "org.example.state.password.*",
                "org.example.util.*",
            )
            excludes = listOf(
                "org.example.state.State.DefaultImpls",
                "org.example.state.email.EmailAtSignState",
                "org.example.state.email.EmailPartTwoState",
                "org.example.state.email.EmailPartThreeState",
                "org.example.state.email.EmailPeriodState",
                "org.example.state.email.EmailStartState",
            )

            listOf("INSTRUCTION", "LINE", "BRANCH", "METHOD", "CLASS").forEach { counterName ->
                limit {
                    counter = counterName
                    minimum = "1.0".toBigDecimal()
                }
            }
        }

        rule {
            element = "CLASS"
            includes = listOf(
                "org.example.state.email.EmailAtSignState",
                "org.example.state.email.EmailPartTwoState",
                "org.example.state.email.EmailPartThreeState",
                "org.example.state.email.EmailPeriodState",
                "org.example.state.email.EmailStartState",
            )

            listOf("LINE", "METHOD", "CLASS").forEach { counterName ->
                limit {
                    counter = counterName
                    minimum = "1.0".toBigDecimal()
                }
            }

            limit {
                counter = "BRANCH"
                minimum = "0.7".toBigDecimal()
            }
        }
    }
}

tasks.check {
    dependsOn(tasks.jacocoTestCoverageVerification)
}
