dependencies {
    api(project(":modules:user"))
    api(project(":infrastructure:security"))
    api(project(":modules:storage"))

    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}