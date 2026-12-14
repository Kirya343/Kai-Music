dependencies {
    api(project(":modules:audio:api"))
    
    implementation(project(":modules:user:api"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":infrastructure:security:api"))

    implementation(project(":modules:storage"))

    // Spring Data JPA
    compileOnly("org.springframework.data:spring-data-jpa")
    compileOnly("org.hibernate.orm:hibernate-core")

    // Spring Web
    compileOnly("org.springframework:spring-webmvc")
    compileOnly("org.springframework.boot:spring-boot")

    compileOnly(libs.acrcloud)
    compileOnly(libs.mp3agic)
    compileOnly(libs.jave)
    compileOnly(libs.jaudiotagger)
    compileOnly(libs.jackson)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
