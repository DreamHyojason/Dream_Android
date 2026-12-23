plugins {
    id("hyoja.jvm.library")
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":local"))
}