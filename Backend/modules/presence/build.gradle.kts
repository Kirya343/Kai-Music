dependencies {
    implementation(project(":modules:user"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}