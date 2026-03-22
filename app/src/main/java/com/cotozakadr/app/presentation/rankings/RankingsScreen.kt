package com.cotozakadr.app.presentation.rankings

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.R
import com.cotozakadr.app.presentation.components.CinematicTopAppBar
import com.cotozakadr.app.presentation.components.LeaderboardRow

@Composable
fun RankingsScreen(viewModel: RankingsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val tabs = listOf(RankingsTab.GLOBAL, RankingsTab.FRIENDS, RankingsTab.WEEKLY, RankingsTab.MONTHLY)
    val content = when (state.selectedTab) {
        RankingsTab.GLOBAL -> state.global
        RankingsTab.FRIENDS -> state.friends
        RankingsTab.WEEKLY -> state.global
        RankingsTab.MONTHLY -> state.global
    }
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CinematicTopAppBar(titleRes = R.string.rankings) }
        item {
            TabRow(selectedTabIndex = tabs.indexOf(state.selectedTab)) {
                tabs.forEach { tab ->
                    Tab(
                        selected = tab == state.selectedTab,
                        onClick = { viewModel.selectTab(tab) },
                        text = { Text(stringResource(tab.label())) },
                    )
                }
            }
        }
        items(content) { entry -> LeaderboardRow(entry) }
        if (content.isEmpty()) {
            item { Text(text = stringResource(R.string.empty_state), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f)) }
        }
    }
}

private fun RankingsTab.label(): Int = when (this) {
    RankingsTab.GLOBAL -> R.string.tab_global
    RankingsTab.FRIENDS -> R.string.tab_friends
    RankingsTab.WEEKLY -> R.string.tab_weekly
    RankingsTab.MONTHLY -> R.string.tab_monthly
}
