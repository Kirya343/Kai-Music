group = "${rootProject.group}.modules.playlist"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:audio:api"))
    implementation(project(":modules:playback:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":common"))

    implementation("org.springframework.boot:spring-boot-starter-data-jpa")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}