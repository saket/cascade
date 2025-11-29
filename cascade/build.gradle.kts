plugins {
  alias(libs.plugins.android.library)
  alias(libs.plugins.kotlin.android)
  alias(libs.plugins.maven.publish)
}

android {
  resourcePrefix = "cascade_"
  namespace = "me.saket.cascade"

  compileSdk = libs.versions.compileSdk.get().toInt()

  defaultConfig {
    minSdk = 21
  }

  kotlinOptions {
    jvmTarget = "1.8"
  }

  lint {
    abortOnError = true
  }
}

dependencies {
  implementation(libs.appcompat)
  implementation(libs.recyclerview)
  implementation(libs.ktx)
}
