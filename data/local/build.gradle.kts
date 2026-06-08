plugins {
    id("base.android.library")
    alias(libs.plugins.ksp)
}

android {
    namespace = "com.okuloj.baseandroid.data.local"
}

dependencies {
    implementation(libs.androidx.room.runtime)
    implementation(libs.androidx.room.ktx)
    ksp(libs.androidx.room.compiler)
}
