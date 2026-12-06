dependencies {
    api(project(":infrastructure:security-core"))
    implementation("org.springframework:spring-context")

    api("software.amazon.awssdk:s3") {
        exclude(group = "commons-logging", module = "commons-logging")
    }

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}