package com.cotozakadr.app.presentation.categories;

import androidx.lifecycle.SavedStateHandle;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class CategoryDetailsViewModel_Factory implements Factory<CategoryDetailsViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<CategoryRepository> categoryRepositoryProvider;

  public CategoryDetailsViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CategoryRepository> categoryRepositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.categoryRepositoryProvider = categoryRepositoryProvider;
  }

  @Override
  public CategoryDetailsViewModel get() {
    return newInstance(savedStateHandleProvider.get(), categoryRepositoryProvider.get());
  }

  public static CategoryDetailsViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<CategoryRepository> categoryRepositoryProvider) {
    return new CategoryDetailsViewModel_Factory(savedStateHandleProvider, categoryRepositoryProvider);
  }

  public static CategoryDetailsViewModel newInstance(SavedStateHandle savedStateHandle,
      CategoryRepository categoryRepository) {
    return new CategoryDetailsViewModel(savedStateHandle, categoryRepository);
  }
}
