package com.cotozakadr.app.domain.model

data class AppSettings(
    val language: com.cotozakadr.app.core.model.AppLanguage,
    val themeMode: com.cotozakadr.app.core.model.ThemeMode,
    val hasCompletedOnboarding: Boolean,
    val isPremiumMockEnabled: Boolean,
)
