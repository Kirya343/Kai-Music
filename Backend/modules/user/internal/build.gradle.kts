group = "${rootProject.group}.modules.user"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))
    implementation(project(":common"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}