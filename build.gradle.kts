plugins {
    id("java");
    id("info.solidsoft.pitest") version "1.19.0"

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
}


pitest {
    junit5PluginVersion.set("1.2.2")

    targetClasses.set(
        setOf("org.TestCaseGeneration.cases.*")
    )

    targetTests.set(
        setOf("org.TestCaseGeneration.cases.QuadraticMetamorphicTest")
    )

    threads.set(2)
    outputFormats.set(setOf("HTML", "XML"))
    timestampedReports.set(false)
}
