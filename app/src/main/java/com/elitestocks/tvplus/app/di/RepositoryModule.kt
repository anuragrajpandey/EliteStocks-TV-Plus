package com.elitestocks.tvplus.app.di

import com.elitestocks.tvplus.data.local.DatabaseTransactionRunner
import com.elitestocks.tvplus.data.local.RoomDatabaseTransactionRunner
import com.elitestocks.tvplus.data.preferences.PreferencesRepository
import com.elitestocks.tvplus.data.security.AndroidKeystoreCredentialCrypto
import com.elitestocks.tvplus.data.security.CredentialCrypto
import com.elitestocks.tvplus.data.sync.ProviderSyncStateReaderImpl
import com.elitestocks.tvplus.data.sync.CatalogHydrationCommands
import com.elitestocks.tvplus.data.sync.ProviderSyncCommands
import com.elitestocks.tvplus.data.sync.ProviderSyncLifecycle
import com.elitestocks.tvplus.data.sync.ProviderSyncStateSource
import com.elitestocks.tvplus.data.sync.SyncManager
import com.elitestocks.tvplus.data.provider.RoomProviderSnapshotRepository
import com.elitestocks.tvplus.data.provider.DefaultProviderCapabilityRegistry
import com.elitestocks.tvplus.data.provider.JellyfinCapabilityFactory
import com.elitestocks.tvplus.data.provider.M3uCapabilityFactory
import com.elitestocks.tvplus.data.provider.StalkerCapabilityFactory
import com.elitestocks.tvplus.data.provider.XtreamCapabilityFactory
import com.elitestocks.tvplus.data.remote.xtream.PlaybackObservationCoordinator
import com.elitestocks.tvplus.data.remote.xtream.PlaybackObservationSink
import com.elitestocks.tvplus.data.validation.ProviderSetupInputValidatorImpl
import com.elitestocks.tvplus.domain.manager.ParentalPinVerifier
import com.elitestocks.tvplus.domain.manager.ProviderSetupInputValidator
import com.elitestocks.tvplus.domain.manager.ProviderSyncStateReader
import com.elitestocks.tvplus.data.repository.*
import com.elitestocks.tvplus.domain.manager.ParentalControlSessionStore
import com.elitestocks.tvplus.domain.repository.*
import com.elitestocks.tvplus.domain.provider.ProviderCapabilityRegistry
import com.elitestocks.tvplus.domain.provider.ProviderSourceRegistry
import com.elitestocks.tvplus.app.plugins.EliteStocksPluginManager
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton
    abstract fun bindProviderRepository(impl: ProviderRepositoryImpl): ProviderRepository

    @Binds @Singleton
    abstract fun bindProviderSnapshotRepository(impl: RoomProviderSnapshotRepository): ProviderSnapshotRepository

    @Binds @Singleton
    abstract fun bindChannelRepository(impl: ChannelRepositoryImpl): ChannelRepository

    @Binds @Singleton
    abstract fun bindCombinedM3uRepository(impl: CombinedM3uRepositoryImpl): CombinedM3uRepository

    @Binds @Singleton
    abstract fun bindMovieRepository(impl: MovieRepositoryImpl): MovieRepository

    @Binds @Singleton
    abstract fun bindSeriesRepository(impl: SeriesRepositoryImpl): SeriesRepository

    @Binds @Singleton
    abstract fun bindVodRepository(impl: VodRepositoryImpl): VodRepository

    @Binds @Singleton
    abstract fun bindSearchRepository(impl: SearchRepositoryImpl): SearchRepository

    @Binds @Singleton
    abstract fun bindEpgRepository(impl: EpgRepositoryImpl): EpgRepository

    @Binds @Singleton
    abstract fun bindEpgSourceRepository(impl: EpgSourceRepositoryImpl): EpgSourceRepository

    @Binds @Singleton
    abstract fun bindFavoriteRepository(impl: FavoriteRepositoryImpl): FavoriteRepository

    @Binds @Singleton
    abstract fun bindCategoryRepository(impl: CategoryRepositoryImpl): CategoryRepository

    @Binds @Singleton
    abstract fun bindPlaybackHistoryRepository(impl: PlaybackHistoryRepositoryImpl): PlaybackHistoryRepository

    @Binds @Singleton
    abstract fun bindM3uClassificationRepository(impl: M3uClassificationRepositoryImpl): M3uClassificationRepository

    @Binds @Singleton
    abstract fun bindExternalRatingsRepository(impl: ExternalRatingsRepositoryImpl): ExternalRatingsRepository

    @Binds @Singleton
    abstract fun bindSyncMetadataRepository(impl: SyncMetadataRepositoryImpl): SyncMetadataRepository

    @Binds @Singleton
    abstract fun bindPlaybackCompatibilityRepository(impl: PlaybackCompatibilityRepositoryImpl): PlaybackCompatibilityRepository

    @Binds @Singleton
    abstract fun bindDatabaseTransactionRunner(impl: RoomDatabaseTransactionRunner): DatabaseTransactionRunner

    @Binds @Singleton
    abstract fun bindRecordingManager(impl: com.elitestocks.tvplus.data.manager.RecordingManagerImpl): com.elitestocks.tvplus.domain.manager.RecordingManager

    @Binds @Singleton
    abstract fun bindProgramReminderManager(impl: com.elitestocks.tvplus.data.manager.ProgramReminderManagerImpl): com.elitestocks.tvplus.domain.manager.ProgramReminderManager

    @Binds @Singleton
    abstract fun bindParentalControlSessionStore(impl: PreferencesRepository): ParentalControlSessionStore

    @Binds @Singleton
    abstract fun bindParentalPinVerifier(impl: PreferencesRepository): ParentalPinVerifier

    @Binds @Singleton
    abstract fun bindProviderSetupInputValidator(impl: ProviderSetupInputValidatorImpl): ProviderSetupInputValidator

    @Binds @Singleton
    abstract fun bindProviderSyncStateReader(impl: ProviderSyncStateReaderImpl): ProviderSyncStateReader

    @Binds @Singleton
    abstract fun bindProviderSyncCommands(impl: SyncManager): ProviderSyncCommands

    @Binds @Singleton
    abstract fun bindCatalogHydrationCommands(impl: SyncManager): CatalogHydrationCommands

    @Binds @Singleton
    abstract fun bindProviderSyncStateSource(impl: SyncManager): ProviderSyncStateSource

    @Binds @Singleton
    abstract fun bindProviderSyncLifecycle(impl: SyncManager): ProviderSyncLifecycle

    @Binds @Singleton
    abstract fun bindCredentialCrypto(impl: AndroidKeystoreCredentialCrypto): CredentialCrypto

    @Binds @Singleton
    abstract fun bindProviderSourceRegistry(impl: EliteStocksPluginManager): ProviderSourceRegistry

    @Binds @Singleton
    abstract fun bindPlaybackObservationSink(impl: PlaybackObservationCoordinator): PlaybackObservationSink

    companion object {
        @Provides
        @Singleton
        fun provideRepositoryCoroutineScope(): CoroutineScope {
            return CoroutineScope(SupervisorJob() + Dispatchers.Default)
        }

        @Provides
        @Singleton
        fun provideM3uParser(): com.elitestocks.tvplus.data.parser.M3uParser {
            return com.elitestocks.tvplus.data.parser.M3uParser()
        }

        @Provides
        @Singleton
        fun provideProviderCapabilityRegistry(
            xtream: XtreamCapabilityFactory,
            stalker: StalkerCapabilityFactory,
            m3u: M3uCapabilityFactory,
            jellyfin: JellyfinCapabilityFactory
        ): ProviderCapabilityRegistry = DefaultProviderCapabilityRegistry(
            listOf(xtream, stalker, m3u, jellyfin)
        )
    }
}
