plugins {
    alias(libs.plugins.kotlin.jvm)
    `java-gradle-plugin`
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(11))
    }
}

kotlin {
    jvmToolchain(11)
}

dependencies {
    // Jar包依赖
    implementation(fileTree(mapOf("dir" to "libs", "include" to listOf("*.jar", "*.aar"))))

    // gradle api
    implementation(libs.android.gradle.api.plugin)
    implementation(gradleKotlinDsl())
}

gradlePlugin {
    plugins {
        create("TestSettingsPlugin") {
            id = "com.vinvince.settings"
            implementationClass = "com.vinvince.settings.TestSettingsPlugin"
        }
    }
}