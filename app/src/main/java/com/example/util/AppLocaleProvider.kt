package com.example.util

import android.content.res.Configuration
import android.content.res.Resources
import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import java.util.Locale

enum class AppLanguage(val code: String) {
    BANGLA("bn"),
    ENGLISH("en");

    fun toggled(): AppLanguage = if (this == BANGLA) ENGLISH else BANGLA

    companion object {
        fun fromCode(code: String?): AppLanguage =
            if (code == ENGLISH.code) ENGLISH else BANGLA
    }
}

val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.BANGLA }

val LocalAppResources = staticCompositionLocalOf<Resources> {
    error("LocalAppResources is not provided")
}

@Composable
fun ProvideAppLanguage(
    language: AppLanguage,
    content: @Composable () -> Unit
) {
    val baseContext = LocalContext.current
    val localizedResources = remember(language, baseContext) {
        val locale = Locale(language.code)
        val config = Configuration(baseContext.resources.configuration).apply {
            setLocale(locale)
        }
        baseContext.createConfigurationContext(config).resources
    }

    CompositionLocalProvider(
        LocalAppLanguage provides language,
        LocalAppResources provides localizedResources,
        content = content
    )
}

@Composable
@ReadOnlyComposable
fun appString(@StringRes id: Int): String = LocalAppResources.current.getString(id)

@Composable
@ReadOnlyComposable
fun appString(@StringRes id: Int, vararg formatArgs: Any): String =
    LocalAppResources.current.getString(id, *formatArgs)
