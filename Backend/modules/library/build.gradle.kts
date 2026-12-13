dependencies {
    implementation(project(":modules:audio"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":infrastructure:security:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    //test
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}