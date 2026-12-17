dependencies {
    implementation(project(":modules:playback:api"))
    implementation(project(":modules:presence"))

    compileOnly("org.springframework:spring-context")

    compileOnly(libs.javaControlTerminal)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
