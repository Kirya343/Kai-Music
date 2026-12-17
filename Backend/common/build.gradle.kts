dependencies {
    // Spring Boot
    compileOnly("org.springframework.boot:spring-boot-starter")
    compileOnly("org.springframework.boot:spring-boot-starter-data-jpa")
    compileOnly("org.springframework.boot:spring-boot-starter-web")
    compileOnly("org.springframework.boot:spring-boot-autoconfigure")

    // Lombok
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
