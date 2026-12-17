plugins {
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.convention.android)
}

dependencies {
    implementation(projects.component.network)
    implementation(projects.component.presentation)
    implementation(projects.util.coroutines)
    implementation(projects.util.validation)

    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(libs.kotlin.serialization)
    implementation(libs.ktor.core)
}