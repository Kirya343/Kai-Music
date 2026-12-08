group = "${rootProject.group}.infrastructure.security"

dependencies {
    implementation(project(":common"))
    implementation(project(":modules:user"))
    implementation(project(":infrastructure:security:api"))

    implementation(libs.bouncycastle)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}