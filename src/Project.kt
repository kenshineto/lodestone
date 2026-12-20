package cat.freya.lodestone

import org.gradle.api.Project
import org.gradle.api.artifacts.ExternalModuleDependency
import org.gradle.api.artifacts.VersionCatalogsExtension
import org.gradle.kotlin.dsl.exclude
import org.gradle.kotlin.dsl.getByType

val excludeKotlin: ExternalModuleDependency.() -> Unit = {
    exclude(group = "org.jetbrains.kotlin")
    exclude(group = "org.jetbrains.kotlinx")
    exclude(group = "org.slf4j")
}

fun Project.getVersion(name: String): String {
    val libs = rootProject.extensions.getByType<VersionCatalogsExtension>().named("libs")
    return libs.findVersion(name).get().requiredVersion.replace(".+", "").split("+")[0]
}

fun Project.runCommandLine(vararg commandLine: String): String? {
    val result = providers.exec {
        commandLine(commandLine.asIterable())
        isIgnoreExitValue = true
    }

    return if (result.result.get().exitValue == 0) {
        result.standardOutput.asText.get().trim()
    } else {
        null
    }
}

fun Project.gitRevison(): String {
    return runCommandLine("git", "rev-parse", "--short", "HEAD") ?: ""
}

fun Project.gitCommitNumber(): Int {
    return runCommandLine("git", "rev-list", "--count", "HEAD")?.toIntOrNull() ?: 0
}

fun Project.isSnapshot(): Boolean {
    return rootProject.version.toString().endsWith("-SNAPSHOT")
}
