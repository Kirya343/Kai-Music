group = "${rootProject.group}.modules.playback"

val mockitoAgent by configurations.creating

dependencies {
    implementation(project(":modules:room"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":modules:playback:api"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:audio:api"))
    implementation(project(":infrastructure:security:api"))

    implementation(libs.javaControlTerminal)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testImplementation("org.mockito:mockito-core:5.14.2")

    mockitoAgent("org.mockito:mockito-core:5.14.2") {
        isTransitive = false
    }
}

tasks.test {
    useJUnitPlatform()
    jvmArgs("-javaagent:${mockitoAgent.singleFile}")
}