val mockitoAgent by configurations.creating

dependencies {
    api(project(":modules:playback:api"))

    implementation(project(":modules:room"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:audio:api"))
    implementation(project(":infrastructure:security:api"))

    compileOnly(libs.javaControlTerminal)

    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    // WebSocket
    compileOnly("org.springframework:spring-websocket")
    compileOnly("org.springframework:spring-messaging")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("org.springframework:spring-messaging")
    testRuntimeOnly("org.springframework.data:spring-data-jpa")
    testImplementation("org.mockito:mockito-core:5.14.2")
    testImplementation(libs.javaControlTerminal)

    // Mockito Java Agent
    mockitoAgent("org.mockito:mockito-core:5.14.2") {
        isTransitive = false
    }
}

tasks.test {
    useJUnitPlatform()
    jvmArgs("-javaagent:${mockitoAgent.singleFile}")
}