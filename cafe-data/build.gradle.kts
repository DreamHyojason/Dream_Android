plugins {
    id("hyoja.android.library")
}

android {
    namespace = "com.dream.hyoja.data.cafe"
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":local"))
}
