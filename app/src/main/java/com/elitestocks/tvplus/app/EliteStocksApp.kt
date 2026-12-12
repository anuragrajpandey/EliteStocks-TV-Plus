package com.elitestocks.tvplus.app

import android.app.Application
import android.util.Log
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.disk.DiskCache
import coil3.memory.MemoryCache
import coil3.network.okhttp.OkHttpNetworkFetcherFactory
import coil3.request.crossfade
import com.elitestocks.tvplus.app.diagnostics.RuntimeDiagnosticsManager
import com.elitestocks.tvplus.app.plugins.EliteStocksPluginManager
import com.elitestocks.tvplus.app.ui.accessibility.isReducedMotionEnabled
import com.elitestocks.tvplus.data.remote.jellyfin.JellyfinImageAuthInterceptor
import com.elitestocks.tvplus.domain.manager.ProgramReminderManager
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.first
import okio.Path.Companion.toOkioPath

import androidx.work.Constraints
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.NetworkType
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.elitestocks.tvplus.data.manager.recording.RecordingReconcileWorker
import com.elitestocks.tvplus.data.sync.ProviderSyncWorker
import com.elitestocks.tvplus.data.sync.XtreamIndexWorker
import com.elitestocks.tvplus.data.sync.ProviderSyncLifecycle
import com.elitestocks.tvplus.player.timeshift.TimeshiftDiskManager
import javax.inject.Inject
import okhttp3.OkHttpClient

@HiltAndroidApp
class EliteStocksApp : Application(), SingletonImageLoader.Factory {
    private val runtimeDiagnosticsManager by lazy { RuntimeDiagnosticsManager(this) }
    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    @Inject
    lateinit var okHttpClient: OkHttpClient

    @Inject
    lateinit var jellyfinImageAuthInterceptor: JellyfinImageAuthInterceptor

    @Inject
    lateinit var providerSyncLifecycle: ProviderSyncLifecycle


    @Inject
    lateinit var eliteStocksPluginManager: EliteStocksPluginManager

    @Inject
    lateinit var programReminderManager: ProgramReminderManager

    @Inject
    lateinit var startupWorkRegistry: StartupWorkRegistry


    @Inject
    lateinit var databaseStartupCoordinator: DatabaseStartupCoordinator

    private val imageOkHttpClient: OkHttpClient by lazy {
        okHttpClient.newBuilder()
            .addInterceptor(jellyfinImageAuthInterceptor)
            .build()
    }

    override fun onCreate() {
        super.onCreate()
        com.elitestocks.tvplus.app.diagnostics.CrashReportStore.install(this)
        com.elitestocks.tvplus.app.diagnostics.AnrWatchdog.start(this)
        runtimeDiagnosticsManager.start()
        applicationScope.launch {
            databaseStartupCoordinator.state
                .filterIsInstance<DatabaseStartupState.Ready>()
                .first()
            runDatabaseReadyStartupTasks()
        }
    }

    private suspend fun runDatabaseReadyStartupTasks() {
        runContainedStartupTasks(
            tasks = listOf(
                StartupTask("timeshift-cleanup") {
                    TimeshiftDiskManager(applicationContext)
                        .cleanupStaleDirectories(activeSessionDir = null)
                },
                StartupTask("plugin-reconcile") {
                    eliteStocksPluginManager.reconcilePluginProviders()
                },
                StartupTask("reminder-restore") {
                    programReminderManager.restoreScheduledReminders()
                },
                StartupTask("stalker-work-reconcile") {
                    providerSyncLifecycle.reconcileStalkerIndexWorkAtStartup()
                },
                StartupTask("work-registration") {
                    startupWorkRegistry.register()
                }
            ),
            onFailure = { name, error ->
                Log.e("EliteStocksStartup", "Startup task failed: $name", error)
            }
        )
    }

    override fun onTerminate() {
        runtimeDiagnosticsManager.stop()
        super.onTerminate()
    }

    override fun newImageLoader(context: PlatformContext): ImageLoader {
        return ImageLoader.Builder(context)
            .components {
                add(
                    OkHttpNetworkFetcherFactory(
                        callFactory = { imageOkHttpClient }
                    )
                )
            }
            .memoryCache {
                MemoryCache.Builder()
                    .maxSizePercent(context, 0.15) // Conservative TV memory cache
                    .build()
            }
            .diskCache {
                DiskCache.Builder()
                    .directory(this.cacheDir.resolve("image_cache").toOkioPath())
                    .maxSizeBytes(1024L * 1024L * 100L) // 100MB disk cache
                    .build()
            }
            // Limit concurrent decoding and fetching to 6 for TV hardware constraints
            .fetcherCoroutineContext(Dispatchers.IO.limitedParallelism(6))
            .decoderCoroutineContext(Dispatchers.Default.limitedParallelism(4))
            .crossfade(false)
            .build()
    }
}

internal fun dataMaintenanceConstraints(): Constraints = Constraints.Builder()
    .setRequiresBatteryNotLow(true)
    .setRequiresDeviceIdle(true)
    .build()
