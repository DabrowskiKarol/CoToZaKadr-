package com.cotozakadr.app.core.model

enum class ThemeMode {
    DARK,
    LIGHT,
    SYSTEM;

    companion object {
        fun fromValue(value: String): ThemeMode = entries.firstOrNull { it.name == value } ?: DARK
    }
}
