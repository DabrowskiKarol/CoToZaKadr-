package com.cotozakadr.app.domain.usecase

import com.cotozakadr.app.core.util.AnswerNormalizer
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import javax.inject.Inject

class CheckGuessUseCase @Inject constructor() {
    operator fun invoke(challenge: MovieFrameChallenge, guess: String): Boolean {
        val normalizedGuess = AnswerNormalizer.normalize(guess)
        return challenge.acceptableAnswers
            .map(AnswerNormalizer::normalize)
            .any { it == normalizedGuess }
    }
}
