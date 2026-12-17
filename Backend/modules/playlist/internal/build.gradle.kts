dependencies {

    api(project(":modules:playlist:api"))

    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:audio:api"))
    implementation(project(":modules:playback:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":common"))

    compileOnly(libs.jnanoid)
    compileOnly(libs.jackson)
    compileOnly("jakarta.servlet:jakarta.servlet-api")
    
    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    // WebSocket
    compileOnly("org.springframework:spring-websocket")
    compileOnly("org.springframework:spring-messaging")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
