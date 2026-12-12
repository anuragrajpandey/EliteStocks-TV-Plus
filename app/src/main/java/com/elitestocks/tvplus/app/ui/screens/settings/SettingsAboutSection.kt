package com.elitestocks.tvplus.app.ui.screens.settings
import android.content.Context
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.tv.material3.ClickableSurfaceDefaults
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Text
import com.elitestocks.tvplus.app.BuildConfig
import com.elitestocks.tvplus.app.R
import com.elitestocks.tvplus.app.ui.interaction.TvClickableSurface
import com.elitestocks.tvplus.app.ui.theme.OnSurface
import com.elitestocks.tvplus.app.ui.theme.OnSurfaceDim
import com.elitestocks.tvplus.app.ui.theme.Primary
import com.elitestocks.tvplus.app.ui.theme.Secondary

internal fun LazyListScope.settingsAboutSection(
    uiState: SettingsUiState,
    context: Context,
    buildVerificationLabel: String,
    onOpenUri: (String) -> Unit,
    onViewCrashReport: () -> Unit,
    onShareCrashReport: () -> Unit,
    onDeleteCrashReport: () -> Unit
) {
    item {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            SettingsSectionHeader(title = stringResource(R.string.settings_about), subtitle = "EliteStocks TV+")
            SettingsRow(label = stringResource(R.string.settings_app_version), value = "${BuildConfig.VERSION_NAME} (${BuildConfig.VERSION_CODE})")
            SettingsRow(label = stringResource(R.string.settings_developed_by), value = "EliteStocks")
        }
    }
}
