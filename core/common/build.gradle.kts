plugins {
    id("base.android.library")
}

android {
    namespace = "com.okuloj.baseandroid.core.common"
}

dependencies {
    implementation(libs.kotlinx.coroutines.android)
}
