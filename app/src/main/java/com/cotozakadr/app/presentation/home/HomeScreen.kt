package com.cotozakadr.app.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cotozakadr.app.R
import com.cotozakadr.app.presentation.components.ChallengeHeroCard
import com.cotozakadr.app.presentation.components.CinematicTopAppBar
import com.cotozakadr.app.presentation.components.PremiumBanner
import com.cotozakadr.app.presentation.components.StreakBadge
import com.cotozakadr.app.presentation.descriptionRes
import com.cotozakadr.app.presentation.titleRes

@Composable
fun HomeScreen(
    onDailyChallenge: () -> Unit,
    onCategories: () -> Unit,
    onRankings: () -> Unit,
    onFriends: () -> Unit,
    onProfile: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                CinematicTopAppBar(titleRes = R.string.home_title)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = stringResource(R.string.welcome_back, state.profile?.username ?: stringResource(R.string.guest_user)), style = MaterialTheme.typography.headlineMedium)
                        Text(text = stringResource(R.string.home_subtitle), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
                    }
                    StreakBadge(streak = state.profile?.stats?.currentStreak ?: 0)
                }
            }
        }
        state.dailyChallenge?.let { challenge -> item { ChallengeHeroCard(challenge = challenge, onClick = onDailyChallenge) } }
        if (!state.isPremium) item { PremiumBanner() }
        item { Text(text = stringResource(R.string.categories), style = MaterialTheme.typography.titleLarge) }
        items(state.categories) { category ->
            Card(onClick = onCategories) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(text = stringResource(category.code.titleRes()), style = MaterialTheme.typography.titleLarge)
                    Text(text = stringResource(category.code.descriptionRes()), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
                }
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                QuickLink(title = stringResource(R.string.rankings), onClick = onRankings)
                QuickLink(title = stringResource(R.string.friends), onClick = onFriends)
                QuickLink(title = stringResource(R.string.profile), onClick = onProfile)
            }
        }
    }
}

@Composable
private fun QuickLink(title: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.padding(top = 4.dp)) {
        Text(text = title, modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp))
    }
}
