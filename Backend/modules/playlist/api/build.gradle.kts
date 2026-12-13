group = "${rootProject.group}.modules.playlist"

dependencies {
    implementation(project(":modules:user:api"))

    compileOnly("org.springframework.data:spring-data-commons")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}