dependencies {
    implementation(project(":infrastructure:security:internal"))
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:internal"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}