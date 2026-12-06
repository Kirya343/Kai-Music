dependencies {
    implementation(project(":infrastructure:security"))
    implementation(project(":infrastructure:security-core"))
    implementation(project(":modules:user"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}