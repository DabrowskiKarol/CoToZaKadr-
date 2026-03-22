package com.cotozakadr.app.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.cotozakadr.app.domain.model.Category
import com.cotozakadr.app.domain.model.CategoryCode
import com.cotozakadr.app.domain.model.ChallengeHint
import com.cotozakadr.app.domain.model.ChallengeType
import com.cotozakadr.app.domain.model.DifficultyLevel
import com.cotozakadr.app.domain.model.HintType
import com.cotozakadr.app.domain.model.MovieFrameChallenge
import com.cotozakadr.app.ui.theme.CotoZaKadrTheme

@Preview(showBackground = true, backgroundColor = 0xFF090B10)
@Composable
private fun PremiumBannerPreview() {
    CotoZaKadrTheme(themeMode = com.cotozakadr.app.core.model.ThemeMode.DARK) {
        PremiumBanner()
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF090B10)
@Composable
private fun ChallengeHeroCardPreview() {
    CotoZaKadrTheme(themeMode = com.cotozakadr.app.core.model.ThemeMode.DARK) {
        ChallengeHeroCard(
            challenge = MovieFrameChallenge(
                id = "preview",
                imageUrl = "https://picsum.photos/seed/preview/1200/800",
                correctTitle = "Inception",
                acceptableAnswers = listOf("Inception"),
                year = 2010,
                genres = listOf("Sci-Fi"),
                type = ChallengeType.MOVIE,
                hints = listOf(ChallengeHint(HintType.YEAR, "2010")),
                categoryCode = CategoryCode.DAILY,
                difficulty = DifficultyLevel.MEDIUM,
                frameCredit = "Preview",
            ),
            onClick = {},
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF090B10)
@Composable
private fun CategoryCardPreview() {
    CotoZaKadrTheme(themeMode = com.cotozakadr.app.core.model.ThemeMode.DARK) {
        CategoryCard(
            category = Category(
                id = "action",
                code = CategoryCode.ACTION,
                challengeCount = 85,
                isPremium = true,
                coverImageUrl = "https://picsum.photos/seed/action_preview/900/600",
                accentHex = "#DA5F4A",
                description = "",
            ),
            isLocked = true,
            title = "Action",
            subtitle = "Explosive set pieces and legendary chases.",
            onClick = {},
        )
    }
}
