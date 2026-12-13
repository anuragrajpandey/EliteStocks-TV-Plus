package com.elitestocks.tvplus.app.ui.design

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.unit.dp

/** Rounded rectangle used by every button in the app (continuous-corner look, Apple style). */
val AppButtonShape = RoundedCornerShape(20.dp)

/** Extra-round shape for play and other video-function buttons. */
val AppVideoButtonShape = RoundedCornerShape(28.dp)

data class AppShapes(
    val small: RoundedCornerShape = RoundedCornerShape(12.dp),
    val medium: RoundedCornerShape = RoundedCornerShape(18.dp),
    val large: RoundedCornerShape = RoundedCornerShape(24.dp),
    val xSmall: RoundedCornerShape = RoundedCornerShape(8.dp),
    val xLarge: RoundedCornerShape = RoundedCornerShape(28.dp),
    val pill: RoundedCornerShape = RoundedCornerShape(20.dp),
    val button: RoundedCornerShape = RoundedCornerShape(20.dp)
)

val LocalAppShapes = staticCompositionLocalOf { AppShapes() }
