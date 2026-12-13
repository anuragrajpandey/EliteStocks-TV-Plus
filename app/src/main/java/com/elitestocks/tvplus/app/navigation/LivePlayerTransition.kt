package com.elitestocks.tvplus.app.navigation

import android.os.SystemClock
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.layout.LayoutCoordinates
import androidx.compose.ui.layout.boundsInWindow
import androidx.compose.ui.layout.findRootCoordinates

/**
 * Remembers where on screen the tapped live channel was, so the full-screen player can pop out
 * of that spot and shrink back into it when closed.
 */
internal object LivePlayerTransition {
    private const val CLICK_VALIDITY_MS = 2_500L

    private var focusedCoordinates: LayoutCoordinates? = null
    private var pendingOrigin: Offset? = null
    private var pendingAtMs = 0L
    private var activeEntryId: String? = null
    private var activeOrigin: Offset? = null

    /** Called by the focused channel row; cheap, only keeps a reference. */
    fun updateFocusedBounds(coordinates: LayoutCoordinates) {
        focusedCoordinates = coordinates
    }

    /** Called right before navigating to the player for a live channel. */
    fun markClick() {
        val coordinates = focusedCoordinates
        pendingOrigin = if (coordinates != null && coordinates.isAttached) {
            val root = coordinates.findRootCoordinates().size
            val center = coordinates.boundsInWindow().center
            if (root.width > 0 && root.height > 0) {
                Offset(
                    (center.x / root.width).coerceIn(0f, 1f),
                    (center.y / root.height).coerceIn(0f, 1f)
                )
            } else {
                null
            }
        } else {
            null
        }
        pendingAtMs = SystemClock.uptimeMillis()
    }

    private fun hasFreshPending(): Boolean =
        pendingOrigin != null && SystemClock.uptimeMillis() - pendingAtMs < CLICK_VALIDITY_MS

    /** True when this player entry was opened from a live channel row. Safe to call repeatedly. */
    fun isLiveLaunch(entryId: String): Boolean =
        (entryId == activeEntryId && activeOrigin != null) || hasFreshPending()

    /** Origin (0..1 of the screen) the player should grow from. Idempotent per back stack entry. */
    fun originForEnter(entryId: String): Offset? {
        if (entryId == activeEntryId) return activeOrigin
        val fresh = pendingOrigin?.takeIf { hasFreshPending() }
        pendingOrigin = null
        activeEntryId = entryId
        activeOrigin = fresh
        return fresh
    }

    /** Origin the closing player should shrink back to, or null when it was not a live launch. */
    fun originForExit(entryId: String): Offset? =
        if (entryId == activeEntryId) activeOrigin else null
}
