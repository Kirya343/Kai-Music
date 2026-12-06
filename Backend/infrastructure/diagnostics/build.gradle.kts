dependencies {
    implementation(project(":modules:playback:core"))
    implementation(project(":modules:presence"))

    implementation(libs.javaControlTerminal)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}