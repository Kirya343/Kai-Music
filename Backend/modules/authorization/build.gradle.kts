dependencies {
    implementation(project(":infrastructure:security:core"))
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}