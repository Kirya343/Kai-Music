dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:presence"))
    implementation(project(":modules:playlist:api"))
    implementation(project(":modules:audio:api"))
    implementation(project(":common"))
    implementation(project(":modules:user:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}