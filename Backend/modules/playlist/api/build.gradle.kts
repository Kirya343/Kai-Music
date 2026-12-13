group = "${rootProject.group}.modules.playlist"

dependencies {
    api(project(":modules:user:api"))
    api(project(":modules:authorization:api"))
    api(project(":modules:audio:api"))

    compileOnly("org.springframework.data:spring-data-commons")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}