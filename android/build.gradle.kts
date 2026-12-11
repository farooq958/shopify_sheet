plugins {
    id("com.android.library")
}

val agpVersion: String = com.android.Version.ANDROID_GRADLE_PLUGIN_VERSION
if (agpVersion.split(".")[0].toInt() < 9) {
    apply(plugin = "kotlin-android")
}

android {
    namespace = "com.checkoutsheetshopify.shopify_sheet"
    compileSdk = 36

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    sourceSets {
        getByName("main") {
            java.srcDirs("src/main/kotlin")
        }
        getByName("test") {
            java.srcDirs("src/test/kotlin")
        }
    }

    defaultConfig {
        minSdk = 24
    }

    dependencies {
        implementation("com.shopify:checkout-kit:4.1.1")
        //the checkout model is serialized for dart with its own serializer; checkout-kit has this only at runtime
        implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
        implementation("androidx.appcompat:appcompat:1.7.1")
        implementation("androidx.activity:activity:1.13.0")
        testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
        testImplementation(platform("org.junit:junit-bom:6.1.3"))
        testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
        testRuntimeOnly("org.junit.platform:junit-platform-launcher")
        testImplementation("org.mockito:mockito-core:5.23.0")
    }

    testOptions {
        unitTests.all {
            it.useJUnitPlatform()

            it.outputs.upToDateWhen { false }
            it.testLogging {
                events("passed", "skipped", "failed", "standardOut", "standardError")
                showStandardStreams = true
            }
        }
    }
}

//the kotlin plugin is applied by AGP 9, by flutter (`android.builtInKotlin=false`) or above, so there is no `kotlin {}` here
tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinJvmCompile>().configureEach {
    compilerOptions.jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
}
