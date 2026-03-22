package com.cotozakadr.app.domain.model

data class PremiumFeature(
    val id: String,
    val categoryCode: CategoryCode?,
    val featureKey: String,
    val isUnlocked: Boolean,
)
