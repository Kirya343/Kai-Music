dependencies {
    implementation(project(":infrastructure:security-core"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}