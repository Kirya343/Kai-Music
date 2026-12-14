dependencies {
    implementation(project(":modules:user:api"))
    compileOnly("org.springframework:spring-context")
    compileOnly("org.slf4j:slf4j-api")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
