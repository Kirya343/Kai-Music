group = "${rootProject.group}.infrastructure.security"

dependencies {
    implementation(project(":modules:authorization:api"))

    api("org.springframework.boot:spring-boot-starter")
    api("org.springframework.boot:spring-boot-starter-oauth2-client")
    api("org.springframework.security:spring-security-oauth2-jose")
    api("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
    api("org.springframework.boot:spring-boot-starter-validation")
    api("org.springframework.boot:spring-boot-starter-security")
    api("org.springframework.boot:spring-boot-starter-web")
    api("org.springframework.security:spring-security-messaging")
    api("org.springframework.boot:spring-boot-starter-websocket")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}