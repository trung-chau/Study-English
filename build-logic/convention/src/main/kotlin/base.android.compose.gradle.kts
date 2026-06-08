import com.android.build.api.dsl.LibraryExtension

plugins {
    id("base.android.library")
}

extensions.configure<LibraryExtension>("android") {
    buildFeatures {
        compose = true
    }
}
