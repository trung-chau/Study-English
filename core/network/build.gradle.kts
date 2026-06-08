plugins {
    id("base.android.library")
}

android {
    namespace = "com.okuloj.baseandroid.core.network"
}

dependencies {
    implementation(project(":core:logging"))
    implementation(libs.okhttp)
    implementation(libs.okhttp.logging.interceptor)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.kotlinx.serialization.json)
}
