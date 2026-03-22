package com.cotozakadr.app.core.util

import java.text.Normalizer

object AnswerNormalizer {
    fun normalize(input: String): String = Normalizer.normalize(input, Normalizer.Form.NFD)
        .replace("\\p{Mn}+".toRegex(), "")
        .lowercase()
        .replace("[^a-z0-9]".toRegex(), " ")
        .trim()
        .replace("\\s+".toRegex(), " ")
}
