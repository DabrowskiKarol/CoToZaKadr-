package com.cotozakadr.app.core.model

enum class AppLanguage(val tag: String) {
    SYSTEM("system"),
    ENGLISH("en"),
    POLISH("pl"),
    SPANISH("es"),
    GERMAN("de");

    companion object {
        fun fromTag(tag: String): AppLanguage = entries.firstOrNull { it.tag == tag } ?: SYSTEM
    }
}
