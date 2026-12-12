package com.elitestocks.tvplus.app.ui.theme

import com.elitestocks.tvplus.app.ui.design.AppSpacing
import com.elitestocks.tvplus.app.ui.design.LocalAppSpacing

typealias Spacing = AppSpacing

val LocalSpacing = LocalAppSpacing

fun defaultSpacing(): Spacing = AppSpacing()
