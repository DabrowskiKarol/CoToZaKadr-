package com.cotozakadr.app.presentation.categories

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cotozakadr.app.domain.model.Category
import com.cotozakadr.app.domain.repository.CategoryRepository
import com.cotozakadr.app.domain.repository.PremiumRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class CategoriesViewModel @Inject constructor(
    categoryRepository: CategoryRepository,
    premiumRepository: PremiumRepository,
) : ViewModel() {
    val state: StateFlow<CategoriesUiState> = combine(
        categoryRepository.observeCategories(),
        premiumRepository.observePremiumStatus(),
    ) { categories, isPremium ->
        CategoriesUiState(categories = categories, isPremium = isPremium)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), CategoriesUiState())
}

data class CategoriesUiState(
    val categories: List<Category> = emptyList(),
    val isPremium: Boolean = false,
)

@HiltViewModel
class CategoryDetailsViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    categoryRepository: CategoryRepository,
) : ViewModel() {
    private val categoryId: String = checkNotNull(savedStateHandle["categoryId"])
    val state: StateFlow<Category?> = flow { emit(categoryRepository.getCategory(categoryId)) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}
