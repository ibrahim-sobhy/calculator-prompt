plugins {
    java
    application
    id("com.github.johnrengelman.shadow") version "8.1.0"
}

group = "com.ibrahim.calculator"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.1")
    testImplementation("org.junit.jupiter:junit-jupiter-params:5.10.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.1")
    testImplementation("org.junit.platform:junit-platform-launcher:1.10.1")
}

application {
    mainClass.set("com.ibrahim.calculator.Main")
}

tasks.test {
    useJUnitPlatform()
}

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

tasks.named<com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar>("shadowJar") {
    archiveBaseName.set("calculator-app")
    archiveClassifier.set("")
    archiveVersion.set(version.toString())

    manifest {
        attributes["Main-Class"] = application.mainClass.get()
    }
}
