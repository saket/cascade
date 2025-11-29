import java.time.Duration

plugins {
  alias(libs.plugins.dropshots)
  alias(libs.plugins.emulator)
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.paparazzi)
  alias(libs.plugins.roborazzi)
  alias(libs.plugins.maven.publish)
}

android {
  resourcePrefix = "cascade_"
  namespace = "me.saket.cascade"

  compileSdk = libs.versions.compileSdk.get().toInt()

  defaultConfig {
    minSdk = libs.versions.minSdk.get().toInt()
    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildFeatures {
    compose = true
    buildConfig = true
  }
  composeOptions {
    kotlinCompilerExtensionVersion = libs.versions.composeCompiler.get()
  }
  kotlinOptions {
    jvmTarget = "1.8"
  }
  lint {
    abortOnError = true
  }
  testOptions {
    animationsDisabled = true
    unitTests {
      isIncludeAndroidResources = true  // Required by Robolectric.
    }
  }
}

emulatorwtf {
  devices.set(
    listOf(
      mapOf(
        "model" to "Pixel7",
        "version" to 31,
        "atd" to false
      )
    )
  )  // ATD emulators don't have any soft keyboard.
  directoriesToPull.set(listOf("/sdcard/Download/"))
  numFlakyTestAttempts.set(2) // 3 runs in total.
  fileCacheTtl.set(Duration.ofDays(30))
  timeout.set(Duration.ofMinutes(15)) // Note to self: this is per shard and not per test.
  printOutput.set(true) // Print report URL even for successful test runs.
}

dependencies {
  implementation(libs.activity.compose)
  implementation(libs.compose.ui)
  implementation(libs.compose.ui.tooling)
  implementation(libs.compose.foundation)
  implementation(libs.compose.material3)

  testImplementation(libs.junit)
  testImplementation(libs.testparaminjector)
  testImplementation(libs.truth)

  testImplementation(libs.compose.ui.test)
  testImplementation(libs.robolectric)
  testImplementation(libs.roborazzi)
  testImplementation(libs.roborazzi.junit)
  testImplementation(libs.compose.icons.extended)
  testImplementation(libs.hamcrest)

  debugImplementation(libs.compose.ui.manifest)

  debugImplementation(libs.appcompat)

  androidTestImplementation(libs.test.core)
  androidTestImplementation(libs.test.rules)
  androidTestImplementation(libs.test.junit.ext)
  androidTestImplementation(libs.compose.ui.test)
  androidTestImplementation(libs.testparaminjector)
  androidTestImplementation(libs.compose.icons.extended)
}
