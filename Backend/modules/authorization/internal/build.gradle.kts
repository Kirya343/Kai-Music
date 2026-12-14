dependencies {
    api(project(":modules:authorization:api"))
    
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}