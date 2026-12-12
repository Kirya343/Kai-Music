group = "${rootProject.group}.modules.authorization"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:authorization:api"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}