dependencies {
    api(project(":infrastructure:security-core"))
    api(project(":modules:permission"))
    api(project(":common"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}