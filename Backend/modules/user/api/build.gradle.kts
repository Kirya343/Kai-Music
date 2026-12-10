group = "${rootProject.group}.modules.user"

dependencies {
    api(project(":infrastructure:security:api"))
    implementation(project(":modules:permission"))
}