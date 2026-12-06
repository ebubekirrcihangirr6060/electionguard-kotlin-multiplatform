plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.serialization)
    application
}

repositories {
    mavenCentral()
}

kotlin {
    jvmToolchain(17)
}

dependencies {
    implementation(project(":egklib"))
    implementation(libs.bundles.eglib)
    implementation(libs.logback.classic)
}

tasks.register<Jar>("fatJar") {
    archiveClassifier.set("all")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE
    archiveBaseName.set("egklib")

    manifest {
        attributes("Main-Class" to "electionguard.cli.RunVerifier")
    }

    from(configurations.runtimeClasspath.map { cp -> cp.map { if (it.isDirectory) it else zipTree(it) } })
    from(sourceSets.main.map { it.output })
}
