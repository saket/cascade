rootProject.name = "cascade"

include(":cascade")
include(":cascade-compose")
include(":sample")

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.PREFER_SETTINGS)
  repositories {
    maven(url = "https://maven.emulator.wtf/releases/") {
      content { includeGroup("wtf.emulator") }
    }
    google()
    mavenCentral()
  }
}

pluginManagement {
  repositories {
    google()
    gradlePluginPortal()
    mavenCentral()
  }
}
