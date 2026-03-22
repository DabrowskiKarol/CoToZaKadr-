package com.cotozakadr.app.presentation.categories;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.domain.model.Category;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import javax.inject.Inject;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\f"}, d2 = {"Lcom/cotozakadr/app/presentation/categories/CategoriesViewModel;", "Landroidx/lifecycle/ViewModel;", "categoryRepository", "Lcom/cotozakadr/app/domain/repository/CategoryRepository;", "premiumRepository", "Lcom/cotozakadr/app/domain/repository/PremiumRepository;", "(Lcom/cotozakadr/app/domain/repository/CategoryRepository;Lcom/cotozakadr/app/domain/repository/PremiumRepository;)V", "state", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/cotozakadr/app/presentation/categories/CategoriesUiState;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class CategoriesViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.categories.CategoriesUiState> state = null;
    
    @javax.inject.Inject()
    public CategoriesViewModel(@org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.CategoryRepository categoryRepository, @org.jetbrains.annotations.NotNull()
    com.cotozakadr.app.domain.repository.PremiumRepository premiumRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.cotozakadr.app.presentation.categories.CategoriesUiState> getState() {
        return null;
    }
}