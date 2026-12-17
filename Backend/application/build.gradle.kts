plugins {
    id("org.springframework.boot")
}

dependencies {
    // Internal modules
    implementation(project(":common"))

    implementation(project(":modules:audio:internal"))
    implementation(project(":modules:authorization:internal"))
    implementation(project(":modules:playback:internal"))
    implementation(project(":modules:playlist:internal"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:room"))
    implementation(project(":modules:storage"))
    implementation(project(":modules:user:internal"))
    implementation(project(":modules:library"))

    implementation(project(":infrastructure:diagnostics"))
    implementation(project(":infrastructure:security:internal"))

    implementation(libs.javaControlTerminal)
    implementation(libs.jnanoid)
    implementation(libs.jackson)
    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    implementation(platform("software.amazon.awssdk:bom:2.40.8"))
    implementation("software.amazon.awssdk:s3")

    // Database
    runtimeOnly("org.mariadb.jdbc:mariadb-java-client:3.5.6")

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-aop")
    implementation("org.springframework.security:spring-security-oauth2-jose")
    implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
    implementation("org.springframework.boot:spring-boot-starter-validation")
    implementation("org.springframework.boot:spring-boot-starter-security")
    implementation("org.springframework.security:spring-security-messaging")
    implementation("org.springframework.boot:spring-boot-starter-websocket")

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
