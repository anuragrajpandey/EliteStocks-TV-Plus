package com.elitestocks.tvplus.domain.repository

import com.elitestocks.tvplus.domain.model.ProviderSnapshot
import com.elitestocks.tvplus.domain.model.StalkerPortalLearning
import com.elitestocks.tvplus.domain.model.CatalogLayout

interface ProviderSnapshotRepository {
    suspend fun getSnapshot(providerId: Long): ProviderSnapshot?

    /** Returns false when the observation was produced by a stale configuration generation. */
    suspend fun compareAndSetStalkerLearning(
        providerId: Long,
        learning: StalkerPortalLearning
    ): Boolean

    suspend fun updateCatalogLayout(providerId: Long, layout: CatalogLayout, detectionVersion: Int)
}
