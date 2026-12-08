dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:audio"))
    implementation(project(":modules:playback:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}