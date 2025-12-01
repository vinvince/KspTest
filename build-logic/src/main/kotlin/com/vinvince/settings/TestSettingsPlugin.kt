package com.vinvince.settings

import org.gradle.api.Plugin
import org.gradle.api.initialization.Settings

/**
 * @Description:
 *
 * @author: vinvince  @Date: 2025年12月01日 20:37
 */
class TestSettingsPlugin : Plugin<Settings> {

    override fun apply(target: Settings) {
        print("Test for settings plugin.")
    }
}