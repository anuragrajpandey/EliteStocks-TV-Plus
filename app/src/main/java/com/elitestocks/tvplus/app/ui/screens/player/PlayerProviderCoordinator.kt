package com.elitestocks.tvplus.app.ui.screens.player

import com.elitestocks.tvplus.domain.model.LegacyProvider
import com.elitestocks.tvplus.domain.model.Result
import com.elitestocks.tvplus.domain.repository.ProviderRepository
import com.elitestocks.tvplus.data.security.CredentialDecryptionException
import javax.inject.Inject

/** Feature-owned provider access for playback, catch-up, and recovery decisions. */
class PlayerProviderCoordinator @Inject constructor(
    private val repository: ProviderRepository
) {
    internal suspend fun getProvider(providerId: Long): LegacyProvider? =
        repository.getProvider(providerId)

    internal suspend fun buildCatchUpUrls(
        providerId: Long,
        streamId: Long,
        start: Long,
        end: Long
    ): Result<List<String>> = try {
        Result.success(repository.buildCatchUpUrls(providerId, streamId, start, end))
    } catch (error: CredentialDecryptionException) {
        Result.error(error.message ?: CredentialDecryptionException.MESSAGE, error)
    }
}
