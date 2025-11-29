plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.android)
}


android {
  namespace = "me.saket.cascade.sample"
  compileSdk = libs.versions.compileSdk.get().toInt()

  defaultConfig {
    applicationId = "me.saket.cascade.sample"
    minSdk = libs.versions.minSdk.get().toInt()
    targetSdk = libs.versions.compileSdk.get().toInt()
    versionCode = 1
    versionName = "1.0"
  }

  buildTypes {
    release {
      isMinifyEnabled = true
    }
  }

  buildFeatures {
    compose = true
  }

  composeOptions {
    kotlinCompilerExtensionVersion = libs.versions.composeCompiler.get()
  }

  kotlinOptions {
    jvmTarget = "1.8"
  }

  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
  }

  lint {
    abortOnError = true
  }
}

dependencies {
  implementation(project(":cascade"))
  implementation(project(":cascade-compose"))

  implementation(libs.appcompat)
  implementation(libs.ktx)
  implementation(libs.recyclerview)

  implementation(libs.activity.compose)
  implementation(libs.material)
  implementation(libs.compose.material3)
  implementation(libs.compose.icons.extended)
  implementation(libs.taptargetview)
  implementation(libs.introshowcaseview)
}
