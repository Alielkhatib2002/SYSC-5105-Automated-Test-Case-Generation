plugins {
    id("java");
    id("info.solidsoft.pitest") version "1.19.0"
    jacoco

}

group = "org.TestCaseGeneration"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.apache.commons:commons-numbers-complex:1.3")

    compileOnly("com.google.android:android:4.1.1.4")
    testImplementation("com.google.android:android:4.1.1.4")
    testImplementation("org.mockito:mockito-core:5.24.0")
}

tasks.test {
    useJUnitPlatform()
    finalizedBy(tasks.jacocoTestReport)
}


jacoco {
    toolVersion = "0.8.15"
    reportsDirectory = layout.buildDirectory.dir("customJacocoReportDir")
}

tasks.jacocoTestReport {
    reports {
        xml.required = true
        csv.required = true
        html.outputLocation = layout.buildDirectory.dir("jacocoHtml")
    }
}

// AI was used to help setup pit. Specifically to setup the testing of multiple different tests at the same time
pitest {
    junit5PluginVersion.set("1.2.2")
    skipFailingTests.set(true)

    val selectedClass = project.findProperty("pitClass")?.toString()
        ?: "org.TestCaseGeneration.cases.Quadratic"

    targetClasses.set(setOf(selectedClass))

    val selectedTests = project.findProperty("pitFilter")?.toString()
        ?: if (selectedClass == "org.TestCaseGeneration.cases.DateHelper")
            "org.TestCaseGeneration.cases.DataHelperTests.DateHelper*Test*"
        else
            "org.TestCaseGeneration.cases.QuadraticTests.*Test"

    targetTests.set(setOf(selectedTests))

    println("PIT target tests: $selectedTests")

    verbose.set(false)
    threads.set(1)
    outputFormats.set(setOf("HTML", "XML"))
    timestampedReports.set(false)
}
