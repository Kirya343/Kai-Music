val mockitoAgent by configurations.creating

dependencies {
    implementation(project(":modules:room"))
    implementation(project(":modules:playlist"))
    implementation(project(":modules:audio"))
    implementation(project(":infrastructure:security-core"))

    implementation(libs.javaControlTerminal)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    // Testing
    testImplementation("org.junit.jupiter:junit-jupiter")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.mockito:mockito-core:5.14.2")

    mockitoAgent("org.mockito:mockito-core:5.14.2") {
        isTransitive = false
    }
}

tasks.test {
    useJUnitPlatform()
    jvmArgs("-javaagent:${mockitoAgent.singleFile}")
}