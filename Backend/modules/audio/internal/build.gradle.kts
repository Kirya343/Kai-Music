dependencies {
    api(project(":modules:audio:api"))
    
    implementation(project(":modules:user:api"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":infrastructure:security:api"))

    implementation(project(":modules:storage"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}