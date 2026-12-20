package cat.freya.lodestone.buildinfo

import cat.freya.lodestone.gitCommitNumber
import cat.freya.lodestone.gitRevison
import java.time.Instant
import org.gradle.api.Project

class BuildInfoArguments(private val project: Project, private val jvmVersion: Int) {
    internal val values: MutableMap<String, Any> = mutableMapOf()

    fun put(key: String, value: Any) {
        values[key] = value
    }

    fun name(key: String = "name") {
        put(key, project.rootProject.name)
    }

    fun description(key: String = "description") {
        put(key, project.rootProject.description ?: "")
    }

    fun version(key: String = "version") {
        put(key, project.rootProject.version)
    }

    fun jvmVersion(key: String = "jvmVersion") {
        put(key, jvmVersion)
    }

    fun gitRevision(key: String = "gitRevision") {
        put(key, project.gitRevison())
    }

    fun gitCommitNumber(key: String = "gitCommitNumber") {
        put(key, project.gitCommitNumber())
    }

    fun buildDate(key: String = "buildDate") {
        put(key, Instant.now().toString())
    }
}
