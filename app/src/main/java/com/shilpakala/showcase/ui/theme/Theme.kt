package com.shilpakala.showcase.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Material3 theme for Shilpa-Kala Showcase.
 *
 * Defaults to a dark gallery theme that makes sculpture images
 * the visual focus. A light variant is provided but the dark
 * theme is the primary design language.
 */

private val DarkColorScheme = darkColorScheme(
    primary = Gold60,
    onPrimary = GalleryBlack,
    primaryContainer = Gold20,
    onPrimaryContainer = Gold80,

    secondary = Stone50,
    onSecondary = GalleryBlack,
    secondaryContainer = Stone30,
    onSecondaryContainer = Stone90,

    tertiary = SandstoneWarm,
    onTertiary = GalleryBlack,

    background = GalleryBlack,
    onBackground = Ivory,

    surface = GalleryDarkGray,
    onSurface = Ivory,
    surfaceVariant = GalleryMediumGray,
    onSurfaceVariant = IvorySubtle,

    surfaceContainerLowest = GalleryBlack,
    surfaceContainerLow = SurfaceDim,
    surfaceContainer = SurfaceContainer,
    surfaceContainerHigh = GalleryMediumGray,
    surfaceContainerHighest = SurfaceBright,

    outline = Stone50,
    outlineVariant = Stone30
)

private val LightColorScheme = lightColorScheme(
    primary = Gold40,
    onPrimary = Ivory,
    primaryContainer = Gold80,
    onPrimaryContainer = Gold20,

    secondary = Stone50,
    onSecondary = Ivory,
    secondaryContainer = Stone90,
    onSecondaryContainer = Stone30,

    tertiary = TempleRed,
    onTertiary = Ivory,

    background = Ivory,
    onBackground = GalleryBlack,

    surface = Stone90,
    onSurface = GalleryBlack,
    surfaceVariant = Stone90,
    onSurfaceVariant = Stone30
)

@Composable
fun ShilpaKalaTheme(
    darkTheme: Boolean = true, // Gallery app defaults to dark
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    // Set status bar and navigation bar colors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ShilpaKalaTypography,
        content = content
    )
}
