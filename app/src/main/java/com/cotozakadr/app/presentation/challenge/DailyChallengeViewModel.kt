package com.cotozakadr.app.presentation.challenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.R
import com.cotozakadr.app.domain.model.DailyChallengeResult
import com.cotozakadr.app.domain.model.GuessAttempt
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.domain.repository.ChallengeRepository
import com.cotozakadr.app.domain.usecase.CalculateScoreUseCase
import com.cotozakadr.app.domain.usecase.CheckGuessUseCase
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase
import com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class DailyChallengeViewModel @Inject constructor(
    private val challengeRepository: ChallengeRepository,
    private val refreshDailyChallengeUseCase: RefreshDailyChallengeUseCase,
    private val checkGuessUseCase: CheckGuessUseCase,
    private val calculateScoreUseCase: CalculateScoreUseCase,
    private val submitDailyChallengeResultUseCase: SubmitDailyChallengeResultUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(DailyChallengeUiState(isLoading = true))
    val state: StateFlow<DailyChallengeUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            refreshDailyChallengeUseCase()
            challengeRepository.observeDailyChallenge().collectLatest { challenge ->
                _state.update { it.copy(isLoading = false, challenge = challenge) }
            }
        }
    }

    fun updateGuess(value: String) {
        _state.update { it.copy(guessInput = value, inputErrorRes = null) }
    }

    fun revealNextHint() {
        val current = _state.value
        val challenge = current.challenge ?: return
        if (current.revealedHintCount < challenge.hints.size && !current.isCompleted) {
            _state.update { it.copy(revealedHintCount = it.revealedHintCount + 1) }
        }
    }

    fun submitGuess() {
        val current = _state.value
        val challenge = current.challenge ?: return
        val trimmedGuess = current.guessInput.trim()
        if (trimmedGuess.isBlank()) {
            _state.update { it.copy(inputErrorRes = R.string.error_empty_guess) }
            return
        }
        if (current.isCompleted) return

        val nextAttempt = current.attempts.size + 1
        val isCorrect = checkGuessUseCase(challenge, trimmedGuess)
        val attempt = GuessAttempt(
            challengeId = challenge.id,
            attemptNumber = nextAttempt,
            guess = trimmedGuess,
            isCorrect = isCorrect,
            revealedHints = current.revealedHintCount,
        )

        viewModelScope.launch {
            challengeRepository.saveGuessAttempt(attempt)
        }

        val updatedAttempts = current.attempts + attempt
        val isFinished = isCorrect || updatedAttempts.size >= 6
        val hintsToReveal = if (isCorrect) current.revealedHintCount else minOf(challenge.hints.size, updatedAttempts.size)
        val result = if (isFinished) {
            val score = calculateScoreUseCase(isCorrect, updatedAttempts.size, hintsToReveal).value
            DailyChallengeResult(
                challengeId = challenge.id,
                isSuccess = isCorrect,
                attemptsUsed = updatedAttempts.size,
                score = score,
                hintsUsed = hintsToReveal,
            )
        } else {
            null
        }

        _state.update {
            it.copy(
                guessInput = "",
                attempts = updatedAttempts,
                revealedHintCount = hintsToReveal,
                isCompleted = isFinished,
                result = result,
                showResultDialog = result != null,
            )
        }

        if (result != null) {
            viewModelScope.launch {
                submitDailyChallengeResultUseCase(result)
            }
        }
    }

    fun dismissResult() {
        _state.update { it.copy(showResultDialog = false) }
    }
}

data class DailyChallengeUiState(
    val isLoading: Boolean = false,
    val challenge: MovieFrameChallenge? = null,
    val guessInput: String = "",
    val attempts: List<GuessAttempt> = emptyList(),
    val revealedHintCount: Int = 0,
    val isCompleted: Boolean = false,
    val result: DailyChallengeResult? = null,
    val showResultDialog: Boolean = true,
    val inputErrorRes: Int? = null,
)
