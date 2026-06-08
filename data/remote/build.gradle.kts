plugins {
    id("base.android.library")
}

android {
    namespace = "com.okuloj.baseandroid.data.remote"
}

dependencies {
    implementation(project(":core:network"))
    implementation(libs.retrofit)
}
