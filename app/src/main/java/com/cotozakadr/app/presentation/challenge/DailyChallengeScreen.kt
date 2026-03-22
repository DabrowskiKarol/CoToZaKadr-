package com.cotozakadr.app.presentation.challenge

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.cotozakadr.app.R
import com.cotozakadr.app.domain.model.HintType
import com.cotozakadr.app.presentation.challengeTypeLabel
import com.cotozakadr.app.presentation.components.CinematicTopAppBar
import com.cotozakadr.app.presentation.components.HintChip
import com.cotozakadr.app.presentation.hintTypeLabel

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DailyChallengeScreen(
    onBack: () -> Unit,
    viewModel: DailyChallengeViewModel = hiltViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val challenge = state.challenge
    LazyColumn(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(MaterialTheme.colorScheme.background, MaterialTheme.colorScheme.surface))),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                CinematicTopAppBar(titleRes = R.string.daily_challenge)
                challenge?.let {
                    AsyncImage(
                        model = it.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxWidth().height(260.dp).blur(if (state.attempts.isEmpty()) 10.dp else 0.dp),
                    )
                }
            }
        }
        item {
            Text(text = stringResource(R.string.daily_challenge_intro), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f))
        }
        if (challenge != null) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedTextField(
                        value = state.guessInput,
                        onValueChange = viewModel::updateGuess,
                        modifier = Modifier.fillMaxWidth(),
                        label = { Text(stringResource(R.string.guess_title_label)) },
                        supportingText = state.inputErrorRes?.let {
                            { Text(stringResource(it)) }
                        },
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(onClick = viewModel::submitGuess, modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.submit_guess))
                        }
                        OutlinedButton(onClick = viewModel::revealNextHint, modifier = Modifier.weight(1f)) {
                            Text(stringResource(R.string.use_hint))
                        }
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = stringResource(R.string.hints_title), style = MaterialTheme.typography.titleLarge)
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        challenge.hints.take(state.revealedHintCount).forEach { hint ->
                            val value = if (hint.type == HintType.TYPE) challengeTypeLabel(challenge.type) else hint.value
                            HintChip(label = "${hintTypeLabel(hint.type)}: $value")
                        }
                    }
                }
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(text = stringResource(R.string.attempts_title, state.attempts.size, 6), style = MaterialTheme.typography.titleLarge)
                    state.attempts.forEach { attempt ->
                        Card {
                            Row(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                Column {
                                    Text(text = attempt.guess)
                                    Text(text = stringResource(R.string.hints_used_format, attempt.revealedHints), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                                }
                                Text(
                                    text = if (attempt.isCorrect) stringResource(R.string.correct) else stringResource(R.string.wrong),
                                    color = if (attempt.isCorrect) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary,
                                )
                            }
                        }
                    }
                }
            }
            item {
                Text(text = stringResource(R.string.frame_credit, challenge.frameCredit), color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.58f))
            }
        }
    }

    val result = state.result
    if (result != null && state.showResultDialog) {
        AlertDialog(
            onDismissRequest = viewModel::dismissResult,
            confirmButton = { Button(onClick = { viewModel.dismissResult(); onBack() }) { Text(stringResource(R.string.done)) } },
            title = { Text(text = stringResource(if (result.isSuccess) R.string.result_success_title else R.string.result_failure_title)) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(text = stringResource(if (result.isSuccess) R.string.result_success_body else R.string.result_failure_body))
                    Text(text = stringResource(R.string.score_format, result.score))
                }
            },
        )
    }
}
