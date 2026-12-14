dependencies {
    implementation(project(":common"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:authorization:api"))
    api(project(":infrastructure:security:api"))

    compileOnly(libs.jackson)
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

    compileOnly("org.slf4j:slf4j-api")
    compileOnly("jakarta.servlet:jakarta.servlet-api")

    // Spring AOP
    compileOnly("org.springframework:spring-aop")
    compileOnly("org.springframework:spring-webmvc")
    compileOnly("org.aspectj:aspectjweaver")
    compileOnly("jakarta.annotation:jakarta.annotation-api")

    // OAuth2 Client
    compileOnly("org.springframework.security:spring-security-oauth2-client")

    // OAuth2 Resource Server / JWT
    compileOnly("org.springframework.security:spring-security-oauth2-resource-server")
    compileOnly("org.springframework.security:spring-security-oauth2-jose")

    // Spring Security Messaging
    compileOnly("org.springframework.security:spring-security-messaging")

    // WebSocket
    compileOnly("org.springframework:spring-websocket")
    compileOnly("org.springframework:spring-messaging")

    // Spring Boot
    compileOnly("org.springframework.boot:spring-boot-autoconfigure")
    compileOnly("org.springframework.security:spring-security-config")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}