dependencies {
    implementation(project(":modules:user:internal"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}