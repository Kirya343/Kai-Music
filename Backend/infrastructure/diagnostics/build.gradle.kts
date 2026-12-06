dependencies {
    implementation(project(":modules:playback:core"))
    implementation(project(":modules:presence"))

    implementation("org.springframework:spring-context")

    implementation(libs.javaControlTerminal)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}