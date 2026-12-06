dependencies {
    implementation(project(":infrastructure:security-core"))
    implementation(project(":modules:audio"))
    implementation(project(":modules:playback:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}