plugins {
    java

    id("org.springframework.boot") version "3.5.6" apply false
}

group = "org.kirya343"
version = "1.0"

allprojects {
    group = rootProject.group
    version = rootProject.version

    repositories {
        mavenCentral()

        maven {
            url = uri("https://jitpack.io")
        }
    }
}

subprojects {
    apply(plugin = "java-library")

    // layout.buildDirectory.set(
    //     rootProject.layout.buildDirectory.dir(
    //         path.removePrefix(":").replace(":", "/")
    //     )
    // )

    group = "${rootProject.group}.${path
        .removePrefix(":")
        .replace(":", ".")}"

    extensions.configure<JavaPluginExtension> {
        toolchain {
            languageVersion = JavaLanguageVersion.of(21)
        }
    }

    tasks.withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 21
    }

    tasks.withType<Test>().configureEach {
        useJUnitPlatform()
    }

    base {
        archivesName.set(
            path.removePrefix(":").replace(":", "-")
        )
    }

    dependencies {
        add(
            "implementation",
            platform("org.springframework.boot:spring-boot-dependencies:3.5.6")
        )

        add(
            "implementation",
            platform("software.amazon.awssdk:bom:2.40.8")
        )
    }
}