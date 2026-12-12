package com.elitestocks.tvplus.app.diagnostics

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView

/** Plain-view screen that shows the last saved crash or freeze report. Scrollable with a remote. */
class CrashReportActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val report = CrashReportStore.latestReport(this)
        if (report == null) {
            finish()
            return
        }
        val density = resources.displayMetrics.density
        fun dp(value: Int) = (value * density).toInt()

        val title = TextView(this).apply {
            text = "EliteStocks TV+ saved a problem report"
            textSize = 20f
            setTextColor(0xFFFFB300.toInt())
            setPadding(dp(24), dp(16), dp(24), dp(8))
        }
        val body = TextView(this).apply {
            text = report.content.take(MAX_CHARS)
            textSize = 11f
            typeface = Typeface.MONOSPACE
            setTextColor(0xFFEEEEEE.toInt())
            setPadding(dp(24), dp(8), dp(24), dp(8))
        }
        val scroll = ScrollView(this).apply {
            isFocusable = true
            isFocusableInTouchMode = true
            isVerticalScrollBarEnabled = true
            addView(body)
        }
        val button = Button(this).apply {
            text = "Clear report and continue"
            setOnClickListener {
                CrashReportStore.deleteLatestReport(this@CrashReportActivity)
                finish()
            }
        }
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(0xFF0B0B0B.toInt())
            addView(title)
            addView(scroll, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f))
            addView(button, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        }
        setContentView(root)
        scroll.requestFocus()
    }

    private companion object {
        const val MAX_CHARS = 9_000
    }
}
