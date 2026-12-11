group = "${rootProject.group}.modules.authorization"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:authorization:api"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}