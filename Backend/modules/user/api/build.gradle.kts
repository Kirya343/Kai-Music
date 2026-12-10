group = "${rootProject.group}.modules.user"

dependencies {
    implementation(project(":infrastructure:security:api"))
    implementation(project(":modules:permission"))
}