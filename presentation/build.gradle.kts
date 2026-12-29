plugins {
    id("hyoja.android.library")
    id("hyoja.android.compose")
}

android {
    namespace = "com.dream.hyoja.presentation"
    buildFeatures.viewBinding = true
}

dependencies {
    implementation(project(":domain"))
    implementation(project(":local"))
    implementation(project(":cafe-data"))
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.material3)
    implementation(libs.core.ktx)
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.constraintlayout)
    implementation(libs.recyclerview)
    implementation(libs.viewpager2)
    implementation(libs.lifecycle.runtime.ktx)
}
