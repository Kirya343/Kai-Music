dependencies {
    implementation(project(":infrastructure:security:internal"))
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}