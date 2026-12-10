group = "${rootProject.group}.modules.user"

dependencies {
    api(project(":infrastructure:security:api"))
    implementation(project(":modules:user:api"))
    api(project(":modules:permission"))
    api(project(":common"))

    compileOnly(libs.lombok)
    annotationProcessor(libs.lombok)
}