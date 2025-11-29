// Top-level build file where you can add configuration options common to all sub-projects/modules.

plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.android.library) apply false
  alias(libs.plugins.kotlin.android) apply false
  alias(libs.plugins.maven.publish) apply false
  alias(libs.plugins.dokka) apply false
  alias(libs.plugins.paparazzi) apply false
  alias(libs.plugins.roborazzi) apply false
}


tasks.register<Delete>("clean") {
  delete(rootProject.buildDir)
}

// Used on CI to prevent publishing of non-snapshot versions.
tasks.register("throwIfVersionIsNotSnapshot") {
  val libraryVersion = project.findProperty("VERSION_NAME") as String
  if (!libraryVersion.endsWith("SNAPSHOT")) {
    throw IllegalStateException("Project isn't using a snapshot version = $libraryVersion")
  }
}
