package com.elitestocks.tvplus.app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.darkColorScheme
import com.elitestocks.tvplus.app.ui.design.AppColors
import com.elitestocks.tvplus.app.ui.design.AppShapes
import com.elitestocks.tvplus.app.ui.design.LocalAppShapes
import com.elitestocks.tvplus.app.ui.design.LocalAppSpacing
import com.elitestocks.tvplus.app.ui.design.rememberAppTypography

private val DarkColorScheme = darkColorScheme(
    primary = AppColors.Brand,
    onPrimary = AppColors.OnBrand,
    primaryContainer = AppColors.SurfaceAccent,
    onPrimaryContainer = AppColors.BrandStrong,
    inversePrimary = AppColors.BrandStrong,
    secondary = AppColors.BrandStrong,
    onSecondary = AppColors.OnBrand,
    secondaryContainer = AppColors.SurfaceEmphasis,
    onSecondaryContainer = AppColors.TextPrimary,
    surface = AppColors.Surface,
    onSurface = AppColors.TextPrimary,
    surfaceVariant = AppColors.SurfaceElevated,
    onSurfaceVariant = AppColors.TextSecondary,
    background = AppColors.CanvasElevated,
    onBackground = AppColors.TextPrimary,
    // Focused surfaces and buttons turn gold with dark text instead of the default white.
    inverseSurface = AppColors.Brand,
    inverseOnSurface = AppColors.OnBrand,
    error = AppColors.Live,
    onError = AppColors.TextPrimary,
    border = AppColors.Focus,
    borderVariant = AppColors.Outline,
    scrim = AppColors.Canvas
)

@Composable
fun EliteStocksTheme(content: @Composable () -> Unit) {
    val typography = rememberAppTypography()
    CompositionLocalProvider(
        LocalAppSpacing provides com.elitestocks.tvplus.app.ui.design.AppSpacing(),
        LocalAppShapes provides AppShapes()
    ) {
        MaterialTheme(
            colorScheme = DarkColorScheme,
            typography = typography,
            content = content
        )
    }
}
