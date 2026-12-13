package com.elitestocks.tvplus.app.ui.screens.player.overlay

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.tv.material3.Icon
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.elitestocks.tvplus.app.ui.design.AppColors
import com.elitestocks.tvplus.app.ui.design.AppIcons
import com.elitestocks.tvplus.app.ui.design.AppMotion
import com.elitestocks.tvplus.app.ui.design.AppVideoButtonShape
import kotlin.math.abs

/** What the on-screen skip indicator shows after a Left/Right press during Movies and Shows. */
internal data class PlayerSeekHudState(
    val deltaSeconds: Int,
    val targetMs: Long,
    val durationMs: Long,
    val token: Long
)

/** Small pill that confirms a remote skip: amount skipped, new time and a progress line. */
@Composable
internal fun PlayerSeekHud(state: PlayerSeekHudState?, modifier: Modifier = Modifier) {
    val lastShown = remember { mutableStateOf(state) }
    if (state != null) lastShown.value = state
    AnimatedVisibility(
        visible = state != null,
        enter = fadeIn(tween(AppMotion.Fast, easing = AppMotion.Emphasized)),
        exit = fadeOut(tween(AppMotion.Standard, easing = AppMotion.Emphasized)),
        modifier = modifier
    ) {
        val shown = lastShown.value ?: return@AnimatedVisibility
        val forward = shown.deltaSeconds >= 0
        val fraction = if (shown.durationMs > 0) {
            (shown.targetMs.toFloat() / shown.durationMs.toFloat()).coerceIn(0f, 1f)
        } else {
            0f
        }
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .background(AppColors.SurfaceElevated.copy(alpha = 0.94f), AppVideoButtonShape)
                .padding(horizontal = 24.dp, vertical = 14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = if (forward) AppIcons.Forward10 else AppIcons.Replay10,
                    contentDescription = null,
                    tint = AppColors.Brand,
                    modifier = Modifier.size(30.dp)
                )
                Text(
                    text = (if (forward) "+" else "\u2212") + seekAmountLabel(abs(shown.deltaSeconds)),
                    style = MaterialTheme.typography.titleMedium,
                    color = AppColors.TextPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "${seekClock(shown.targetMs)} / ${seekClock(shown.durationMs)}",
                style = MaterialTheme.typography.labelMedium,
                color = AppColors.TextSecondary
            )
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { fraction },
                modifier = Modifier
                    .width(260.dp)
                    .height(4.dp),
                color = AppColors.Brand,
                trackColor = Color.White.copy(alpha = 0.2f)
            )
        }
    }
}

private fun seekAmountLabel(seconds: Int): String = when {
    seconds < 60 -> "${seconds}s"
    seconds % 60 == 0 -> "${seconds / 60}m"
    else -> "${seconds / 60}m ${seconds % 60}s"
}

private fun seekClock(ms: Long): String {
    val total = (ms / 1000L).coerceAtLeast(0L)
    val h = total / 3600
    val m = (total % 3600) / 60
    val s = total % 60
    return if (h > 0) "%d:%02d:%02d".format(h, m, s) else "%d:%02d".format(m, s)
}
