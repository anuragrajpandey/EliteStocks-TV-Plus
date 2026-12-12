package com.elitestocks.tvplus.domain.manager

import com.elitestocks.tvplus.domain.model.SyncState
import com.elitestocks.tvplus.domain.model.StalkerReadinessSnapshot
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

interface ProviderSyncStateReader {
    fun currentSyncState(providerId: Long): SyncState
    fun currentStalkerReadiness(providerId: Long): StalkerReadinessSnapshot? = null
    fun observeStalkerReadiness(providerId: Long): Flow<StalkerReadinessSnapshot?> = flowOf(null)
    fun observeBackgroundIndexingActive(providerId: Long): Flow<Boolean>
}
