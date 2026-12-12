package com.elitestocks.tvplus.app.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.framework.FrameworkSQLiteOpenHelperFactory
import com.elitestocks.tvplus.app.BuildConfig
import com.elitestocks.tvplus.data.local.EliteStocksDatabase
import com.elitestocks.tvplus.data.local.EliteStocksDatabaseMigrationRegistry
import com.elitestocks.tvplus.data.local.dao.*
import com.elitestocks.tvplus.data.remote.jellyfin.JellyfinProvider
import com.google.gson.Gson
import okhttp3.OkHttpClient
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    private const val DEBUG_SLOW_QUERY_THRESHOLD_MS = 100L

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): EliteStocksDatabase =
        Room.databaseBuilder(
            context,
            EliteStocksDatabase::class.java,
            "elitestocks.db"
        )
            .setJournalMode(RoomDatabase.JournalMode.WRITE_AHEAD_LOGGING)
            .openHelperFactory(
                if (BuildConfig.DEBUG) {
                    SlowQueryLoggingOpenHelperFactory(
                        delegate = FrameworkSQLiteOpenHelperFactory(),
                        slowQueryThresholdMs = DEBUG_SLOW_QUERY_THRESHOLD_MS
                    )
                } else {
                    FrameworkSQLiteOpenHelperFactory()
                }
            )
            .addMigrations(*EliteStocksDatabaseMigrationRegistry.all.toTypedArray())
            // NOTE: fallbackToDestructiveMigration() intentionally removed.
            // All future schema changes MUST add a corresponding Migration in EliteStocksDatabase.
            .build()

    @Provides @Singleton
    fun provideJellyfinProvider(okHttpClient: OkHttpClient, gson: Gson): JellyfinProvider = JellyfinProvider(okHttpClient, gson)

    @Provides fun provideProviderDao(db: EliteStocksDatabase): ProviderDao = db.providerDao()
    @Provides fun provideProviderSnapshotDao(db: EliteStocksDatabase): ProviderSnapshotDao = db.providerSnapshotDao()
    @Provides fun provideChannelDao(db: EliteStocksDatabase): ChannelDao = db.channelDao()
    @Provides fun provideChannelPreferenceDao(db: EliteStocksDatabase): ChannelPreferenceDao = db.channelPreferenceDao()
    @Provides fun provideMovieDao(db: EliteStocksDatabase): MovieDao = db.movieDao()
    @Provides fun provideSeriesDao(db: EliteStocksDatabase): SeriesDao = db.seriesDao()
    @Provides fun provideEpisodeDao(db: EliteStocksDatabase): EpisodeDao = db.episodeDao()
    @Provides fun provideCategoryDao(db: EliteStocksDatabase): CategoryDao = db.categoryDao()
    @Provides fun provideCatalogSyncDao(db: EliteStocksDatabase): CatalogSyncDao = db.catalogSyncDao()
    @Provides fun provideProgramDao(db: EliteStocksDatabase): ProgramDao = db.programDao()
    @Provides fun provideFavoriteDao(db: EliteStocksDatabase): FavoriteDao = db.favoriteDao()
    @Provides fun provideVirtualGroupDao(db: EliteStocksDatabase): VirtualGroupDao = db.virtualGroupDao()
    @Provides fun providePlaybackHistoryDao(db: EliteStocksDatabase): PlaybackHistoryDao = db.playbackHistoryDao()
    @Provides fun provideTmdbIdentityDao(db: EliteStocksDatabase): TmdbIdentityDao = db.tmdbIdentityDao()
    @Provides fun provideSearchHistoryDao(db: EliteStocksDatabase): SearchHistoryDao = db.searchHistoryDao()
    @Provides fun provideSearchDao(db: EliteStocksDatabase): SearchDao = db.searchDao()
    @Provides fun provideSyncMetadataDao(db: EliteStocksDatabase): SyncMetadataDao = db.syncMetadataDao()
    @Provides fun provideMovieCategoryHydrationDao(db: EliteStocksDatabase): MovieCategoryHydrationDao = db.movieCategoryHydrationDao()
    @Provides fun provideSeriesCategoryHydrationDao(db: EliteStocksDatabase): SeriesCategoryHydrationDao = db.seriesCategoryHydrationDao()
    @Provides fun provideVodCategoryHydrationDao(db: EliteStocksDatabase): VodCategoryHydrationDao = db.vodCategoryHydrationDao()
    @Provides fun provideVodCatalogEntryDao(db: EliteStocksDatabase): VodCatalogEntryDao = db.vodCatalogEntryDao()
    @Provides fun provideEpgSourceDao(db: EliteStocksDatabase): EpgSourceDao = db.epgSourceDao()
    @Provides fun provideProviderEpgSourceDao(db: EliteStocksDatabase): ProviderEpgSourceDao = db.providerEpgSourceDao()
    @Provides fun provideEpgChannelDao(db: EliteStocksDatabase): EpgChannelDao = db.epgChannelDao()
    @Provides fun provideEpgProgrammeDao(db: EliteStocksDatabase): EpgProgrammeDao = db.epgProgrammeDao()
    @Provides fun provideChannelEpgMappingDao(db: EliteStocksDatabase): ChannelEpgMappingDao = db.channelEpgMappingDao()
    @Provides fun provideCombinedM3uProfileDao(db: EliteStocksDatabase): CombinedM3uProfileDao = db.combinedM3uProfileDao()
    @Provides fun provideCombinedM3uProfileMemberDao(db: EliteStocksDatabase): CombinedM3uProfileMemberDao = db.combinedM3uProfileMemberDao()
    @Provides fun provideRecordingScheduleDao(db: EliteStocksDatabase): RecordingScheduleDao = db.recordingScheduleDao()
    @Provides fun provideRecordingRunDao(db: EliteStocksDatabase): RecordingRunDao = db.recordingRunDao()
    @Provides fun provideProgramReminderDao(db: EliteStocksDatabase): ProgramReminderDao = db.programReminderDao()
    @Provides fun provideRecordingStorageDao(db: EliteStocksDatabase): RecordingStorageDao = db.recordingStorageDao()
    @Provides fun providePlaybackCompatibilityDao(db: EliteStocksDatabase): PlaybackCompatibilityDao = db.playbackCompatibilityDao()
    @Provides fun provideXtreamContentIndexDao(db: EliteStocksDatabase): XtreamContentIndexDao = db.xtreamContentIndexDao()
    @Provides fun provideXtreamIndexJobDao(db: EliteStocksDatabase): XtreamIndexJobDao = db.xtreamIndexJobDao()
    @Provides fun provideXtreamLiveOnboardingDao(db: EliteStocksDatabase): XtreamLiveOnboardingDao = db.xtreamLiveOnboardingDao()
    @Provides fun provideStalkerIndexJobDao(db: EliteStocksDatabase): StalkerIndexJobDao = db.stalkerIndexJobDao()
    @Provides fun provideStalkerPortalStateDao(db: EliteStocksDatabase): StalkerPortalStateDao = db.stalkerPortalStateDao()
    @Provides fun provideStalkerRemoteIdentityDao(db: EliteStocksDatabase): StalkerRemoteIdentityDao = db.stalkerRemoteIdentityDao()
    @Provides fun provideStalkerDiscoveryStageDao(db: EliteStocksDatabase): StalkerDiscoveryStageDao = db.stalkerDiscoveryStageDao()
    @Provides fun provideProviderDeletionCleanupDao(db: EliteStocksDatabase): ProviderDeletionCleanupDao = db.providerDeletionCleanupDao()
    @Provides fun provideProviderConfigRevisionDao(db: EliteStocksDatabase): ProviderConfigRevisionDao = db.providerConfigRevisionDao()
    @Provides fun provideProviderWorkflowDao(db: EliteStocksDatabase): ProviderWorkflowDao = db.providerWorkflowDao()
    @Provides fun provideM3uClassificationDao(db: EliteStocksDatabase): M3uClassificationDao = db.m3uClassificationDao()
    @Provides fun providePluginProviderOwnershipDao(db: EliteStocksDatabase): PluginProviderOwnershipDao = db.pluginProviderOwnershipDao()
}
