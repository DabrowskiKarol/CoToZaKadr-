package com.cotozakadr.app.presentation.friends

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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

@Composable
fun FriendsScreen(viewModel: FriendsViewModel = hiltViewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item { CinematicTopAppBar(titleRes = R.string.friends) }
        item {
            OutlinedTextField(
                value = state.usernameInput,
                onValueChange = viewModel::updateUsername,
                modifier = Modifier.fillMaxWidth(),
                label = { Text(stringResource(R.string.add_friend_placeholder)) },
            )
        }
        item {
            Button(onClick = viewModel::addFriend, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(R.string.add_friend))
            }
        }
        state.feedbackRes?.let { res ->
            item { Text(text = stringResource(res), color = MaterialTheme.colorScheme.primary) }
        }
        items(state.friends) { friend ->
            Card {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    androidx.compose.foundation.layout.Column {
                        Text(text = friend.username, style = MaterialTheme.typography.titleLarge)
                        Text(text = stringResource(R.string.streak_compare, friend.currentStreak, friend.bestStreak), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
                    }
                    Text(text = friend.totalScore.toString(), color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
