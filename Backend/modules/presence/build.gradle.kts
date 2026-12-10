dependencies {
    implementation(project(":modules:user:api"))
    implementation("org.springframework:spring-context")
    implementation("org.slf4j:slf4j-api")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}