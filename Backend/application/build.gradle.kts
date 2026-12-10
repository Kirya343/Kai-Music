plugins {
    id("org.springframework.boot")
}

dependencies {
    // Internal modules
    implementation(project(":common"))

    implementation(project(":modules:audio"))
    implementation(project(":modules:authorization"))
    implementation(project(":modules:permission"))
    implementation(project(":modules:playback:internal"))
    implementation(project(":modules:playlist"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:room"))
    implementation(project(":modules:storage"))
    implementation(project(":modules:user:internal"))
    implementation(project(":modules:library"))

    implementation(project(":infrastructure:diagnostics"))
    implementation(project(":infrastructure:security:internal"))
    implementation(project(":infrastructure:security:api"))

    implementation(libs.javaControlTerminal)

    // Database
    runtimeOnly("org.mariadb.jdbc:mariadb-java-client:3.5.6")

    // Configuration
    implementation("org.yaml:snakeyaml")

    // Lombok
    compileOnly("org.projectlombok:lombok:1.18.48")
    annotationProcessor("org.projectlombok:lombok:1.18.48")
}

tasks.bootJar {
    archiveFileName.set("app.jar")
}

tasks.jar {
    enabled = false
}