dependencies {
    api(project(":modules:authorization:api"))
    
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))

    implementation(libs.bouncycastle)

    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    // Spring Web
    compileOnly("org.springframework:spring-webmvc")

    // Validation
    compileOnly("jakarta.validation:jakarta.validation-api")
    compileOnly("jakarta.servlet:jakarta.servlet-api")

    // Spring Security
    compileOnly("org.springframework.security:spring-security-oauth2-jose")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
