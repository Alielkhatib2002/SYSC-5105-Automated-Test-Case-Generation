plugins {
    id("java");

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
}