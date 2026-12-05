plugins {
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.android.library) apply false
    alias(libs.plugins.ksp) apply false
    alias(libs.plugins.room3) apply false
}

allprojects {
    group = "com.architectpsg.commandlibrary"
    version = "0.1.0-k2"
}

// Approval acknowledges actual owner consent for the selected delivery scope.
// Generic build/check targets never turn into a test run, even in an approved shell.
fun isDeliveryTestTask(task: org.gradle.api.Task): Boolean =
    task is org.gradle.api.tasks.testing.Test ||
        task.name.matches(Regex("(?i)(connected|device|managedDevice).*AndroidTest")) ||
        task.javaClass.name.contains("DeviceInstrumentationTest", ignoreCase = true) ||
        task.javaClass.name.contains("ManagedDeviceTest", ignoreCase = true)

fun isExplicitDeliveryTestTask(task: org.gradle.api.Task): Boolean =
    gradle.startParameter.taskNames.any { requested ->
        val name = requested.substringAfterLast(':')
        val prefix = requested.substringBeforeLast(':', "").trim(':')
        val inScope = prefix.isEmpty() || task.path.startsWith(":" + prefix + ":")
        when (name) {
            "test" -> inScope && task is org.gradle.api.tasks.testing.Test
            "connectedCheck", "deviceCheck" -> inScope &&
                isDeliveryTestTask(task) && task !is org.gradle.api.tasks.testing.Test
            else -> if (requested.contains(':')) {
                task.path == ":" + requested.trimStart(':')
            } else {
                task.name == requested
            }
        }
    }

allprojects {
    tasks.configureEach {
        if (isDeliveryTestTask(this)) {
            onlyIf("Tests need actual Pat approval and an explicitly selected test task") {
                System.getenv("PAT_TEST_APPROVED") == "1" && isExplicitDeliveryTestTask(this)
            }
        }
    }
}

gradle.taskGraph.whenReady {
    val selectedTests = allTasks.filter { isDeliveryTestTask(it) && isExplicitDeliveryTestTask(it) }
    if (selectedTests.isNotEmpty() && System.getenv("PAT_TEST_APPROVED") != "1") {
        throw GradleException(
            "Actual Pat approval for this delivery test scope is required. " +
                "No tests run. Selected tasks: " + selectedTests.joinToString { it.path }
        )
    }
}
