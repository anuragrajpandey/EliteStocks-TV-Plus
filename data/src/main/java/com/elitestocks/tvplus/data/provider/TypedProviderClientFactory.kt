package com.elitestocks.tvplus.data.provider

import com.elitestocks.tvplus.data.preferences.PreferencesRepository
import com.elitestocks.tvplus.data.remote.http.buildGenericProviderRequestProfile
import com.elitestocks.tvplus.data.remote.jellyfin.JellyfinProvider
import com.elitestocks.tvplus.data.remote.stalker.StalkerApiService
import com.elitestocks.tvplus.data.remote.stalker.StalkerPlaybackMode
import com.elitestocks.tvplus.data.remote.stalker.StalkerPortalStateStore
import com.elitestocks.tvplus.data.remote.stalker.StalkerProvider
import com.elitestocks.tvplus.data.remote.stalker.StalkerRemoteIdentityResolver
import com.elitestocks.tvplus.data.remote.xtream.XtreamApiService
import com.elitestocks.tvplus.data.remote.xtream.XtreamProvider
import com.elitestocks.tvplus.domain.model.JellyfinConfig
import com.elitestocks.tvplus.domain.model.LiveStreamFormatMode
import com.elitestocks.tvplus.domain.model.LegacyProvider as Provider
import com.elitestocks.tvplus.domain.model.ProviderSnapshot
import com.elitestocks.tvplus.domain.model.StalkerBootstrapRecipe
import com.elitestocks.tvplus.domain.model.StalkerConfig
import com.elitestocks.tvplus.domain.model.StalkerCookieMode
import com.elitestocks.tvplus.domain.model.StalkerEndpointPreference
import com.elitestocks.tvplus.domain.model.StalkerMagPreset
import com.elitestocks.tvplus.domain.model.StalkerPlaybackBackendHint
import com.elitestocks.tvplus.domain.model.StalkerPortalFingerprint
import com.elitestocks.tvplus.domain.model.StalkerPortalProfile
import com.elitestocks.tvplus.domain.model.XtreamConfig
import com.elitestocks.tvplus.domain.provider.CapabilityResolution
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.first
import com.elitestocks.tvplus.data.remote.xtream.XtreamStreamKind

/**
 * Constructs provider protocol clients from the typed snapshot boundary.
 *
 * This is deliberately stateless. Playback's existing Stalker cache and learning side effects
 * remain owned by its resolver adapter until ARCH-004 is handled in WP5.
 */
@Singleton
class TypedProviderClientFactory @Inject constructor(
    private val xtreamApiService: XtreamApiService,
    private val stalkerApiService: StalkerApiService,
    private val jellyfinProvider: JellyfinProvider,
    private val preferencesRepository: PreferencesRepository,
    private val stalkerRemoteIdentityResolver: StalkerRemoteIdentityResolver,
    private val stalkerPortalStateStore: StalkerPortalStateStore
) {
    suspend fun xtream(
        snapshot: ProviderSnapshot,
        options: XtreamClientOptions = XtreamClientOptions()
    ): CapabilityResolution<XtreamProvider> {
        val config = snapshot.configuration as? XtreamConfig
            ?: return CapabilityResolution.ConfigurationError("Xtream capability requires XtreamConfig")
        if (config.serverUrl.isBlank() || config.username.isBlank() || config.password.isBlank()) {
            return CapabilityResolution.ConfigurationError("Xtream server URL and credentials are required")
        }
        return CapabilityResolution.Available(
            XtreamProvider(
                providerId = snapshot.provider.id,
                api = xtreamApiService,
                serverUrl = config.serverUrl,
                username = config.username,
                password = config.password,
                allowedOutputFormats = snapshot.accountRuntime.allowedOutputFormats,
                useTextClassification = options.useTextClassification,
                enableBase64TextCompatibility = options.enableBase64TextCompatibility
                    ?: preferencesRepository.xtreamBase64TextCompatibility.first(),
                requestProfile = buildGenericProviderRequestProfile(
                    ownerTag = "provider:${snapshot.provider.id}/xtream",
                    httpUserAgent = config.httpUserAgent,
                    httpHeaders = config.httpHeaders
                )
            )
        )
    }

    fun stalker(
        snapshot: ProviderSnapshot,
        options: StalkerClientOptions = StalkerClientOptions()
    ): CapabilityResolution<StalkerProvider> {
        val config = snapshot.configuration as? StalkerConfig
            ?: return CapabilityResolution.ConfigurationError("Stalker capability requires StalkerConfig")
        if (config.portalUrl.isBlank() || config.device.macAddress.isBlank()) {
            return CapabilityResolution.ConfigurationError("Stalker portal URL and MAC address are required")
        }
        val learning = snapshot.stalkerLearning
        val identity = learning?.effectiveIdentity?.value ?: config.device
        return CapabilityResolution.Available(
            StalkerProvider(
                providerId = snapshot.provider.id,
                api = stalkerApiService,
                portalUrl = config.portalUrl,
                macAddress = identity.macAddress,
                authMode = config.authMode,
                username = config.username,
                password = config.password,
                httpUserAgent = config.httpUserAgent,
                httpHeaders = config.httpHeaders,
                portalFingerprintHint = learning?.portalFingerprint?.value
                    ?: StalkerPortalFingerprint.BASIC_MAC,
                magPresetHint = learning?.magPreset?.value ?: StalkerMagPreset.GENERIC_SAFE,
                bootstrapRecipeHint = learning?.bootstrapRecipe?.value
                    ?: StalkerBootstrapRecipe.GENERIC_SAFE,
                endpointPreferenceHint = learning?.endpointPreference?.value
                    ?: StalkerEndpointPreference.AUTO,
                cookieModeHint = learning?.cookieMode?.value ?: StalkerCookieMode.NONE,
                playbackBackendHint = learning?.playbackBackendHint?.value
                    ?: StalkerPlaybackBackendHint.AUTO,
                portalProfileHint = learning?.portalProfile?.value ?: StalkerPortalProfile.MAG_BASIC,
                preferredPlaybackMode = learning?.lastPlaybackMode?.value
                    ?.let { runCatching { StalkerPlaybackMode.valueOf(it) }.getOrNull() },
                deviceProfile = identity.deviceProfile,
                timezone = identity.timezone,
                locale = identity.locale,
                serialNumber = identity.serialNumber,
                deviceId = identity.deviceId,
                deviceId2 = identity.deviceId2,
                signature = identity.signature,
                stalkerAdvancedOptionsJson = config.advancedOptionsJson,
                protocolPreference = config.protocolPreference,
                transportGrant = config.transportGrant,
                requestedProfileId = config.requestedProfileId,
                learnedProfileId = learning?.profileId?.value.orEmpty(),
                configurationGeneration = snapshot.configurationGeneration,
                requireCatalogValidation = options.requireCatalogValidation,
                catalogLayoutHint = snapshot.accountRuntime.catalogLayout,
                catalogLayoutDetectionVersionHint = snapshot.accountRuntime.catalogLayoutDetectionVersion,
                identityResolver = stalkerRemoteIdentityResolver,
                portalStateStore = stalkerPortalStateStore,
                onProgress = options.onProgress
            )
        )
    }

    fun jellyfin(snapshot: ProviderSnapshot): CapabilityResolution<JellyfinClientContext> {
        val config = snapshot.configuration as? JellyfinConfig
            ?: return CapabilityResolution.ConfigurationError("Jellyfin capability requires JellyfinConfig")
        if (config.serverUrl.isBlank() || config.credential.isBlank()) {
            return CapabilityResolution.ConfigurationError("Jellyfin server URL and credential are required")
        }
        return CapabilityResolution.Available(
            JellyfinClientContext(
                client = jellyfinProvider,
                provider = Provider(
                    id = snapshot.provider.id,
                    name = snapshot.provider.name,
                    type = snapshot.provider.type,
                    serverUrl = config.serverUrl,
                    username = config.username,
                    password = config.credential,
                    isActive = snapshot.provider.isActive,
                    status = snapshot.provider.status,
                    lastSyncedAt = snapshot.provider.lastSyncedAt,
                    createdAt = snapshot.provider.createdAt
                )
            )
        )
    }

    suspend fun resolveLiveContainerExtension(kind: XtreamStreamKind, value: String?): String? {
        if (kind != XtreamStreamKind.LIVE) return value
        return when (preferencesRepository.playerLiveStreamFormatMode.first()) {
            LiveStreamFormatMode.AUTO -> value
            LiveStreamFormatMode.HLS -> "m3u8"
            LiveStreamFormatMode.MPEG_TS -> "ts"
        }
    }
}

data class XtreamClientOptions(
    val useTextClassification: Boolean = true,
    val enableBase64TextCompatibility: Boolean? = null
)

data class StalkerClientOptions(
    val requireCatalogValidation: Boolean = true,
    val onProgress: ((String) -> Unit)? = null
)

data class JellyfinClientContext(
    val client: JellyfinProvider,
    val provider: Provider
)
