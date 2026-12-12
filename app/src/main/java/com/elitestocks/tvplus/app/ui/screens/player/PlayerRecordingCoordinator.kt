package com.elitestocks.tvplus.app.ui.screens.player

import com.elitestocks.tvplus.domain.manager.RecordingManager
import com.elitestocks.tvplus.domain.model.RecordingItem
import com.elitestocks.tvplus.domain.model.RecordingRequest
import com.elitestocks.tvplus.domain.model.Result
import com.elitestocks.tvplus.domain.usecase.ScheduleRecording
import com.elitestocks.tvplus.domain.usecase.ScheduleRecordingCommand
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/** Owns recording observation and player-originated recording commands. */
class PlayerRecordingCoordinator @Inject constructor(
    private val recordingManager: RecordingManager,
    private val scheduleRecording: ScheduleRecording
) {
    internal fun observeRecordingItems(): Flow<List<RecordingItem>> =
        recordingManager.observeRecordingItems()

    internal suspend fun startManualRecording(request: RecordingRequest): Result<RecordingItem> =
        recordingManager.startManualRecording(request)

    internal suspend fun scheduleRecording(command: ScheduleRecordingCommand): Result<RecordingItem> =
        scheduleRecording(command)

    internal suspend fun stopRecording(recordingId: String): Result<Unit> =
        recordingManager.stopRecording(recordingId)
}
