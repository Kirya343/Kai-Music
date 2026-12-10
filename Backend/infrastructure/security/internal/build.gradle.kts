group = "${rootProject.group}.infrastructure.security"

dependencies {
    implementation(project(":common"))
    implementation(project(":modules:user:internal"))
    implementation(project(":modules:user:api"))
    implementation(project(":modules:permission"))
    implementation(project(":infrastructure:security:api"))

    implementation(libs.bouncycastle)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}