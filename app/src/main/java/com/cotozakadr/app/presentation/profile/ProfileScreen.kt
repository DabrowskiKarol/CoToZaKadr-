package com.cotozakadr.app.presentation.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.R
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.core.model.ThemeMode
import com.cotozakadr.app.presentation.components.CinematicTopAppBar
import com.cotozakadr.app.presentation.components.LanguagePickerItem
import com.cotozakadr.app.presentation.labelRes

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileScreen(viewModel: ProfileViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val profile = state.profile
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CinematicTopAppBar(titleRes = R.string.profile) }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = profile?.username ?: stringResource(R.string.loading), style = MaterialTheme.typography.headlineMedium)
                    Text(text = stringResource(R.string.stats_summary, profile?.stats?.currentStreak ?: 0, profile?.stats?.totalWins ?: 0), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
                    Text(text = stringResource(if (state.isPremium) R.string.premium_active else R.string.premium_inactive), color = MaterialTheme.colorScheme.primary)
                }
            }
        }
        item { Text(text = stringResource(R.string.select_language), style = MaterialTheme.typography.titleLarge) }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                AppLanguage.entries.forEach { language ->
                    LanguagePickerItem(
                        label = stringResource(language.labelRes()),
                        selected = state.settings.language == language,
                        onClick = { viewModel.updateLanguage(language) },
                    )
                }
            }
        }
        item { Text(text = stringResource(R.string.theme), style = MaterialTheme.typography.titleLarge) }
        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                ThemeMode.entries.forEach { theme ->
                    LanguagePickerItem(
                        label = stringResource(theme.labelRes()),
                        selected = state.settings.themeMode == theme,
                        onClick = { viewModel.updateTheme(theme) },
                    )
                }
            }
        }
        item {
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column {
                        Text(text = stringResource(R.string.mock_premium_toggle), style = MaterialTheme.typography.titleLarge)
                        Text(text = stringResource(R.string.mock_premium_subtitle), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
                    }
                    Switch(checked = state.isPremium, onCheckedChange = viewModel::togglePremium)
                }
            }
        }
        item {
            Button(onClick = viewModel::restorePurchases, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(R.string.restore_purchase))
            }
        }
        item {
            Button(onClick = viewModel::logout, modifier = Modifier.fillMaxWidth()) {
                Text(text = stringResource(R.string.logout))
            }
        }
    }
}
