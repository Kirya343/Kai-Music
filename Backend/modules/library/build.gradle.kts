dependencies {
    implementation(project(":modules:audio"))
    implementation(project(":modules:playlist"))
    implementation(project(":infrastructure:security-core"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}