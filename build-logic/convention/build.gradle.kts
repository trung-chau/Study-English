plugins {
    `kotlin-dsl`
    alias(libs.plugins.ktlint)
}

group = "com.okuloj.baseandroid.buildlogic"

dependencies {
    compileOnly(libs.android.gradle.plugin)
    compileOnly(libs.kotlin.gradle.plugin)
}

ktlint {
    outputToConsole.set(true)
    ignoreFailures.set(false)
    filter {
        exclude("**/build/**")
        exclude("**/generated/**")
        exclude { element ->
            element.file.path.contains("${project.layout.buildDirectory.get().asFile.path}/")
        }
    }
}

tasks
    .matching {
        it.name == "ktlintMainSourceSetCheck" ||
            it.name == "runKtlintCheckOverMainSourceSet"
    }.configureEach {
        enabled = false
    }
