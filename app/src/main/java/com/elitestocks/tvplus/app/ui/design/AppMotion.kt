package com.elitestocks.tvplus.app.ui.design

import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FiniteAnimationSpec
import androidx.compose.animation.core.tween

object AppMotion {
    const val Fast = 140
    const val Standard = 220
    const val Emphasis = 300
    const val Screen = 340

    /** Fast start, long soft landing: the "butter" curve used for focus, overlays and screens. */
    val Emphasized: Easing = CubicBezierEasing(0.2f, 0f, 0f, 1f)

    val FocusSpec: FiniteAnimationSpec<Float> = tween(
        durationMillis = Standard,
        easing = Emphasized
    )
}
