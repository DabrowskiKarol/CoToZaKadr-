package com.cotozakadr.app.presentation

import androidx.annotation.StringRes
import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.cotozakadr.app.R
import com.cotozakadr.app.core.model.AppLanguage
import com.cotozakadr.app.core.model.ThemeMode
import com.cotozakadr.app.domain.model.CategoryCode
import com.cotozakadr.app.domain.model.ChallengeType
import com.cotozakadr.app.domain.model.HintType

@StringRes
fun CategoryCode.titleRes(): Int = when (this) {
    CategoryCode.DAILY -> R.string.category_daily
    CategoryCode.POPULAR_MOVIES -> R.string.category_popular_movies
    CategoryCode.TV_SERIES -> R.string.category_tv_series
    CategoryCode.CLASSICS -> R.string.category_classics
    CategoryCode.ACTION -> R.string.category_action
    CategoryCode.HORROR -> R.string.category_horror
    CategoryCode.ROMANCE -> R.string.category_romance
    CategoryCode.SCI_FI -> R.string.category_sci_fi
    CategoryCode.ANIME -> R.string.category_anime
    CategoryCode.KOREAN_DRAMA -> R.string.category_korean_drama
    CategoryCode.POLISH_CINEMA -> R.string.category_polish_cinema
}

@StringRes
fun CategoryCode.descriptionRes(): Int = when (this) {
    CategoryCode.DAILY -> R.string.category_daily_desc
    CategoryCode.POPULAR_MOVIES -> R.string.category_popular_movies_desc
    CategoryCode.TV_SERIES -> R.string.category_tv_series_desc
    CategoryCode.CLASSICS -> R.string.category_classics_desc
    CategoryCode.ACTION -> R.string.category_action_desc
    CategoryCode.HORROR -> R.string.category_horror_desc
    CategoryCode.ROMANCE -> R.string.category_romance_desc
    CategoryCode.SCI_FI -> R.string.category_sci_fi_desc
    CategoryCode.ANIME -> R.string.category_anime_desc
    CategoryCode.KOREAN_DRAMA -> R.string.category_korean_drama_desc
    CategoryCode.POLISH_CINEMA -> R.string.category_polish_cinema_desc
}

@StringRes
fun AppLanguage.labelRes(): Int = when (this) {
    AppLanguage.SYSTEM -> R.string.language_system
    AppLanguage.ENGLISH -> R.string.language_english
    AppLanguage.POLISH -> R.string.language_polish
    AppLanguage.SPANISH -> R.string.language_spanish
    AppLanguage.GERMAN -> R.string.language_german
}

@StringRes
fun ThemeMode.labelRes(): Int = when (this) {
    ThemeMode.DARK -> R.string.theme_dark
    ThemeMode.LIGHT -> R.string.theme_light
    ThemeMode.SYSTEM -> R.string.theme_system
}

@Composable
fun challengeTypeLabel(type: ChallengeType): String = stringResource(
    if (type == ChallengeType.MOVIE) R.string.type_movie else R.string.type_series,
)

@Composable
fun hintTypeLabel(type: HintType): String = stringResource(
    when (type) {
        HintType.YEAR -> R.string.hint_year
        HintType.GENRE -> R.string.hint_genre
        HintType.TYPE -> R.string.hint_type
    },
)
