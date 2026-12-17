dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":modules:audio:api"))
    implementation(project(":modules:playback:api"))
    implementation(project(":common"))
    implementation(project(":modules:user:api"))

    compileOnly(libs.jnanoid)
    
    // Spring Web
    compileOnly("org.springframework:spring-webmvc")
    compileOnly("jakarta.servlet:jakarta.servlet-api")

    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
