dependencies {
    implementation(project(":modules:user"))
    implementation(project(":infrastructure:security"))
    implementation(project(":modules:storage"))

    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}