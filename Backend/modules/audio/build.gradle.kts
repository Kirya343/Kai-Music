dependencies {
    implementation(project(":modules:user:api"))
    implementation(project(":infrastructure:security:api"))
    implementation(project(":infrastructure:security:internal"))
    implementation(project(":modules:storage"))

    implementation(libs.acrcloud)
    implementation(libs.mp3agic)
    implementation(libs.jave)
    implementation(libs.jaudiotagger)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}