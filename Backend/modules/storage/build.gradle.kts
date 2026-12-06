dependencies {
    implementation(project(":infrastructure:security-core"))

    implementation("software.amazon.awssdk:s3") {
        exclude(group = "commons-logging", module = "commons-logging")
    }

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}