dependencies {
    implementation(project(":modules:audio"))
    implementation(project(":modules:playlist"))
    implementation(project(":infrastructure:security:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}