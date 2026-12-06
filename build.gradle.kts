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

pitest {
    junit5PluginVersion.set("1.2.2")

    targetClasses.set(
        setOf("org.TestCaseGeneration.cases.Quadratic")
    )

    targetTests.set(
        setOf("org.TestCaseGeneration.cases.QuadraticTests.QuadraticMetamorphicTest")

    )

    threads.set(2)
    outputFormats.set(setOf("HTML", "XML"))
    timestampedReports.set(false)
}
