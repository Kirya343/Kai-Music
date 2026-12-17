dependencies {

    api(platform("software.amazon.awssdk:bom:2.40.8"))
    api("software.amazon.awssdk:s3") {
        exclude(group = "commons-logging", module = "commons-logging")
    }

    compileOnly("org.springframework.boot:spring-boot-autoconfigure")
    compileOnly("org.springframework:spring-context")
    compileOnly("jakarta.validation:jakarta.validation-api")

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}
