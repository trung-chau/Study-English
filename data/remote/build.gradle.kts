plugins {
    id("base.android.library")
    alias(libs.plugins.ksp)
    alias(libs.plugins.hilt)
}

android {
    namespace = "com.okuloj.baseandroid.data.remote"
}

dependencies {
    implementation(project(":core:network"))
    implementation(libs.hilt.android)
    implementation(libs.retrofit)
    implementation(libs.retrofit.gson)
    ksp(libs.hilt.compiler)
}
