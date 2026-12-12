group = "${rootProject.group}.modules.user"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:authorization:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":common"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}