package com.elitestocks.tvplus.app.diagnostics

import android.content.Context
import android.os.Handler
import android.os.Looper
import java.util.concurrent.atomic.AtomicBoolean

/**
 * Detects a blocked main thread (the cause of "App not responding" dialogs) and saves
 * the main thread's stack trace so it can be shown on the next launch.
 */
object AnrWatchdog {
    private const val CHECK_INTERVAL_MS = 5_000L
    private val started = AtomicBoolean(false)

    fun start(context: Context) {
        if (!started.compareAndSet(false, true)) return
        val appContext = context.applicationContext
        val mainLooper = Looper.getMainLooper()
        val mainThread = mainLooper.thread
        val handler = Handler(mainLooper)
        Thread({
            var reported = false
            while (!Thread.currentThread().isInterrupted) {
                val responded = AtomicBoolean(false)
                handler.post { responded.set(true) }
                try {
                    Thread.sleep(CHECK_INTERVAL_MS)
                } catch (_: InterruptedException) {
                    return@Thread
                }
                if (responded.get()) {
                    reported = false
                    continue
                }
                if (!reported) {
                    reported = true
                    val blocked = Throwable("Main thread blocked for over ${CHECK_INTERVAL_MS / 1000}s (ANR)")
                    blocked.stackTrace = mainThread.stackTrace
                    CrashReportStore.recordHandledFailure(appContext, "anr-watchdog", blocked)
                }
            }
        }, "anr-watchdog").apply {
            isDaemon = true
            start()
        }
    }
}
