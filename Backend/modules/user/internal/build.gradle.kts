dependencies {
    api(project(":infrastructure:security:api"))
    api(project(":modules:permission"))
    api(project(":common"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}