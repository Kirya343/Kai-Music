dependencies {
    implementation(project(":common"))
    implementation(project(":modules:user"))
    implementation(project(":infrastructure:security-core"))

    implementation(libs.bouncycastle)

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}