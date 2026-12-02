import org.gradle.api.tasks.testing.logging.TestExceptionFormat

plugins {
    kotlin("jvm").version(managed.versions.kotlin)
    alias(managed.plugins.tms.jarBundling)
    application
}


kotlin {
    jvmToolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
    maven {
        url = uri("https://github-package-registry-mirror.gc.nav.no/cached/maven-release")
    }
    mavenLocal()
}

dependencies {
    implementation(managed.bundles.jackson)
    implementation(managed.bundles.ktorClient)
    implementation(managed.bundles.ktorServer)

    implementation(libs.tms.varsel.builder)
    implementation(managed.caffeine)
    implementation(managed.flyway.core)
    implementation(managed.flyway.postgres)
    implementation(managed.hikariCp)
    implementation(managed.kafka.clients)
    implementation(managed.kotlinLogging)
    implementation(managed.kotliQuery)
    implementation(managed.ktor.serialization.jackson)
    implementation(managed.ktor.server.html)
    implementation(managed.logback.encoder)
    implementation(managed.postgresql)
    implementation(managed.tms.commonLib.postgres)
    implementation(managed.tms.commonLib.teamLogger)
    implementation(managed.tms.commonLib.utils)
    implementation(managed.tms.kafka.application)
    implementation(managed.tms.ktorTokenSupport.entraId.verification)

    testImplementation(managed.bundles.junit)
    testImplementation(managed.bundles.kotest)
    testImplementation(managed.bundles.testContainers)

    testImplementation(managed.ktor.test.server)
    testImplementation(managed.mockk)
    testImplementation(managed.tms.ktorTokenSupport.entraId.verificationMock)
}

application {
    mainClass.set("no.nav.tms.brannslukning.ApplicationKt")
}

tasks {
    withType<Test> {
        useJUnitPlatform()
        testLogging {
            exceptionFormat = TestExceptionFormat.FULL
            events("passed", "skipped", "failed")
        }
    }
}
