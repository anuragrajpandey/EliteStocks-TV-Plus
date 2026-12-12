package com.elitestocks.tvplus.app.ui.screens.player

import com.elitestocks.tvplus.app.cast.CastConnectionState
import com.elitestocks.tvplus.app.cast.CastManager
import com.elitestocks.tvplus.app.cast.CastMediaRequest
import com.elitestocks.tvplus.app.cast.CastMediaRequestBuildResult
import com.elitestocks.tvplus.app.cast.CastMediaRequestFactory
import com.elitestocks.tvplus.app.cast.CastPlaybackCoordinator
import com.elitestocks.tvplus.app.cast.CastPlaybackEvent
import com.elitestocks.tvplus.app.cast.CastStartResult
import com.elitestocks.tvplus.domain.model.StreamInfo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

/** Bundles cast route lifecycle, request construction, and playback events for the player. */
class PlayerCastCoordinator @Inject constructor(
    private val castManager: CastManager,
    private val requestFactory: CastMediaRequestFactory,
    private val playbackCoordinator: CastPlaybackCoordinator
) {
    val connectionState: StateFlow<CastConnectionState> = castManager.connectionState
    val playbackEvents: Flow<CastPlaybackEvent> = playbackCoordinator.playbackEvents

    internal suspend fun startCasting(request: CastMediaRequest): CastStartResult =
        playbackCoordinator.startCasting(request)

    internal fun stopCasting() {
        castManager.stopCasting()
    }

    internal fun buildFromStreamInfo(
        streamInfo: StreamInfo,
        title: String,
        subtitle: String?,
        artworkUrl: String?,
        isLive: Boolean,
        startPositionMs: Long
    ): CastMediaRequestBuildResult = requestFactory.buildFromStreamInfo(
        streamInfo = streamInfo,
        title = title,
        subtitle = subtitle,
        artworkUrl = artworkUrl,
        isLive = isLive,
        startPositionMs = startPositionMs
    )
}
