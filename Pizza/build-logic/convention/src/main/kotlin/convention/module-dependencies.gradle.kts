package convention

import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.artifacts.ProjectDependency
import org.gradle.api.provider.ListProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.TaskAction

val checkDependencies = tasks.register<CheckModuleDependenciesTask>("checkModuleDependencies") {
    group = "verification"
    description = "Проверяет, что зависимости модуля соответствуют архитектурным правилам"

    val providerDependencyPaths = provider {
        configurations.flatMap { cfg ->
            cfg.dependencies.withType(ProjectDependency::class.java).map { it.path }
        }.distinct()
    }

    ownPath.set(project.path)
    dependencyPaths.set(providerDependencyPaths)
}

tasks.matching { it.name == "check" }.configureEach { dependsOn(checkDependencies) }


abstract class CheckModuleDependenciesTask : DefaultTask() {

    @get:Input
    abstract val ownPath: Property<String>

    @get:Input
    abstract val dependencyPaths: ListProperty<String>

    @TaskAction
    fun check() {
        validate(ownPath.get(), dependencyPaths.get())
    }

    private val allowedDependencies = mapOf(
        ModuleType.APP to ModuleType.entries.toSet(),
        ModuleType.FEATURE to ModuleType.entries.toSet() - ModuleType.FEATURE,
        ModuleType.COMMON to ModuleType.entries.toSet() - ModuleType.FEATURE,
        ModuleType.DESIGN to setOf(ModuleType.DESIGN, ModuleType.COMPONENT, ModuleType.UTIL),
        ModuleType.COMPONENT to setOf(ModuleType.UTIL),
        ModuleType.UTIL to emptySet(),
        ModuleType.API to emptySet()
    )

    private fun validate(ownPath: String, dependencyPaths: List<String>) {
        val ownType = ModuleType.of(ownPath) ?: return
        val allowed = allowedDependencies.getValue(ownType)

        val violations = findViolations(ownPath, ownType, dependencyPaths, allowed)

        if (violations.isNotEmpty()) {
            throw GradleException(getViolationMessage(ownPath, ownType, violations, allowed))
        }
    }

    private fun findViolations(
        ownPath: String,
        ownType: ModuleType,
        dependencyPaths: List<String>,
        allowed: Set<ModuleType>,
    ): List<String> =
        dependencyPaths
            .filter { it != ownPath }
            .mapNotNull { depPath ->
                val depType = ModuleType.of(depPath) ?: return@mapNotNull null
                if (depType !in allowed) "  $ownPath ($ownType)  ->  $depPath ($depType)" else null
            }

    private fun getViolationMessage(
        ownPath: String,
        ownType: ModuleType,
        violations: List<String>,
        allowed: Set<ModuleType>,
    ): String =
        buildString {
            appendLine("Нарушение архитектурных правил зависимостей в модуле $ownPath ($ownType):")
            violations.forEach(::appendLine)
            appendLine("$ownType может зависеть только от: ${allowed.ifEmpty { "ни от кого" }}")
        }


    private enum class ModuleType {
        APP, FEATURE, COMMON, API, DESIGN, UTIL, COMPONENT;

        companion object {

            fun of(path: String): ModuleType? =
                when (path.rootSegment()) {
                    "app" -> APP
                    "feature" -> FEATURE
                    "common" -> COMMON
                    "api" -> API
                    "design" -> DESIGN
                    "util" -> UTIL
                    "component" -> COMPONENT
                    else -> null
                }

            private fun String.rootSegment(): String = removePrefix(":").substringBefore(":")
        }
    }
}