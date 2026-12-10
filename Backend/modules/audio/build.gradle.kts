dependencies {
    api(project(":modules:user:internal"))
    api(project(":infrastructure:security:api"))
    api(project(":infrastructure:security:internal"))
    api(project(":modules:storage"))

    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}