dependencies {
    implementation(project(":infrastructure:security-core"))
    implementation(project(":modules:permission"))
    implementation(project(":common"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}