plugins {
    id("java")
    application
    id("com.gradleup.shadow") version "9.6.1"
}

group = "org.AniSocial"
version = (findProperty("releaseVersion") as String?) ?: "0.1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("net.dv8tion:JDA:6.7.0")
    implementation("com.squareup.okhttp3:okhttp:5.5.1")
    implementation("org.json:json:20260719")
    implementation("com.github.ben-manes.caffeine:caffeine:3.3.1")

    implementation("ch.qos.logback:logback-classic:1.5.6")
    implementation("org.slf4j:slf4j-api:2.0.20")

    runtimeOnly("org.postgresql:postgresql:42.7.12")

    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")

    testCompileOnly("org.projectlombok:lombok:1.18.34")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.34")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("org.AniSocial.Main")
}

tasks.test {
    useJUnitPlatform()
}