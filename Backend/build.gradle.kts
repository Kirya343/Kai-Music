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
        mavenLocal()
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

    if (subprojects.isNotEmpty()) {
        plugins.withId("java") {
            tasks.named<Jar>("jar") {
                enabled = false
            }
        }
    }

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
        options.compilerArgs.add("-parameters")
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
    }
}