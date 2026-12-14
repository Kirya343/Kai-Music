dependencies {
    implementation(project(":modules:audio:api"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":infrastructure:security:api"))

    compileOnly("org.springframework.data:spring-data-commons")
    compileOnly("org.springframework:spring-webmvc")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
    compileOnly("jakarta.servlet:jakarta.servlet-api")
    
    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")

    // WebSocket
    compileOnly("org.springframework:spring-websocket")
    compileOnly("org.springframework:spring-messaging")

    //test
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.springframework:spring-webmvc")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("jakarta.servlet:jakarta.servlet-api")
}
