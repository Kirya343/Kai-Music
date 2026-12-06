dependencies {
    implementation(project(":infrastructure:security-core"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:playlist"))
    implementation(project(":modules:audio"))
    implementation(project(":common"))
    implementation(project(":modules:user"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}