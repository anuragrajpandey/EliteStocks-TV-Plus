package com.elitestocks.tvplus.domain.usecase

import com.elitestocks.tvplus.domain.model.ContentType
import com.elitestocks.tvplus.domain.model.PlaybackHistory
import com.elitestocks.tvplus.domain.model.Result
import com.elitestocks.tvplus.domain.repository.PlaybackHistoryRepository
import com.elitestocks.tvplus.domain.util.isPlaybackComplete
import javax.inject.Inject

class MarkAsWatched @Inject constructor(
    private val playbackHistoryRepository: PlaybackHistoryRepository
) {
    suspend operator fun invoke(history: PlaybackHistory): Result<Unit> {
        val normalizedHistory = if (
            history.contentType != ContentType.LIVE &&
            isPlaybackComplete(history.resumePositionMs, history.totalDurationMs)
        ) {
            history.copy(
                resumePositionMs = history.totalDurationMs.coerceAtLeast(history.resumePositionMs),
                lastWatchedAt = System.currentTimeMillis()
            )
        } else {
            history
        }
        return playbackHistoryRepository.markAsWatched(normalizedHistory)
    }
}