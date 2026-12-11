dependencies {
    // Spring Boot
    api("org.springframework.boot:spring-boot-starter")
    api("org.springframework.boot:spring-boot-starter-web")
    api("org.springframework.boot:spring-boot-starter-data-jpa")
    api("org.springframework.boot:spring-boot-autoconfigure")

    // Spring Data
    api("org.springframework.data:spring-data-commons")

    // Libraries
    implementation(libs.jnanoid)
    implementation(libs.jackson)

    // Lombok
    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}