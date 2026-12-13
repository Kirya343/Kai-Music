dependencies {
    implementation(project(":modules:audio:api"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":infrastructure:security:api"))
    implementation("org.springframework.data:spring-data-commons")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)

    //test
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}