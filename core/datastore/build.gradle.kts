plugins {
    id("base.android.library")
}

android {
    namespace = "com.okuloj.baseandroid.core.datastore"
}

dependencies {
    implementation(libs.androidx.datastore.preferences)
}
