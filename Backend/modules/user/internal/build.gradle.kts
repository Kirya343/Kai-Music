dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:authorization:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":common"))

    compileOnly(libs.jnanoid)
    compileOnly("jakarta.servlet:jakarta.servlet-api")

    // Spring Web
    compileOnly("org.springframework:spring-webmvc")

    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    // Spring Security
    compileOnly("org.springframework.security:spring-security-core")
    compileOnly("org.springframework.security:spring-security-web")
    compileOnly("org.springframework.security:spring-security-config")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
