import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.configure
import org.gradle.kotlin.dsl.getByType
import org.jetbrains.kotlin.gradle.plugin.KaptExtension

class AndroidHiltConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            pluginManager.apply("org.jetbrains.kotlin.kapt")
            pluginManager.apply("com.google.dagger.hilt.android")
            val catalog = extensions.getByType<VersionCatalogsExtension>().named("libs")
            dependencies.add("implementation", catalog.findLibrary("hilt-android").get())
            dependencies.add("kapt", catalog.findLibrary("hilt-compiler").get())
            extensions.configure<KaptExtension> { correctErrorTypes = true }
        }
    }
}
