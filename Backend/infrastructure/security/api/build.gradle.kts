dependencies {
    implementation(project(":modules:authorization:api"))

    compileOnly("org.springframework.security:spring-security-oauth2-jose")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}