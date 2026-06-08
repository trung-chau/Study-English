// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    base
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.hilt) apply false
    alias(libs.plugins.ktlint) apply false
    alias(libs.plugins.secrets) apply false
}

subprojects {
    apply(plugin = "org.jlleitschuh.gradle.ktlint")

    configure<org.jlleitschuh.gradle.ktlint.KtlintExtension> {
        android.set(true)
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
}

tasks.register("ktlintCheckAll") {
    group = "verification"
    description = "Runs ktlint for all project modules, including build logic."
    dependsOn(subprojects.map { it.tasks.named("ktlintCheck") })
    dependsOn(gradle.includedBuild("convention").task(":ktlintCheck"))
}

tasks.named("check") {
    dependsOn("ktlintCheckAll")
}
