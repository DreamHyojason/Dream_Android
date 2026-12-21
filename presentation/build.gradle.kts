plugins {
    id("hyoja.android.library")
    id("hyoja.android.compose")
}

android {
    namespace = "com.dream.hyoja.presentation"
    buildFeatures.viewBinding = true
}

dependencies {
    implementation(platform(libs.compose.bom))
    implementation(libs.material3)
}
