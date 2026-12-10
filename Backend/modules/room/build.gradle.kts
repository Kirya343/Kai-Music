dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:playlist"))
    implementation(project(":modules:audio"))
    implementation(project(":common"))
    implementation(project(":modules:user:internal"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}