plugins {
    id("base.android.library")
}

android {
    namespace = "com.okuloj.baseandroid.core.media"
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.media3.exoplayer)
    implementation(libs.media3.session)
}

