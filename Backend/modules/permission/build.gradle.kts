dependencies {
    implementation(project(":infrastructure:security:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}