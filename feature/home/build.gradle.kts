plugins {
    id("base.android.compose")
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "com.okuloj.baseandroid.feature.home"
}

dependencies {
    implementation(project(":core:ui"))
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.compose.ui)
}
