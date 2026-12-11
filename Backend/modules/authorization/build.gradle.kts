dependencies {
    implementation(project(":infrastructure:security:internal"))
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:permission"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}