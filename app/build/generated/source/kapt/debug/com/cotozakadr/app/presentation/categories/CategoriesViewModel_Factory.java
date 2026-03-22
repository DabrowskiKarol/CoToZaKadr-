package com.cotozakadr.app.presentation.categories;

import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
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
public final class CategoriesViewModel_Factory implements Factory<CategoriesViewModel> {
  private final Provider<CategoryRepository> categoryRepositoryProvider;

  private final Provider<PremiumRepository> premiumRepositoryProvider;

  public CategoriesViewModel_Factory(Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    this.categoryRepositoryProvider = categoryRepositoryProvider;
    this.premiumRepositoryProvider = premiumRepositoryProvider;
  }

  @Override
  public CategoriesViewModel get() {
    return newInstance(categoryRepositoryProvider.get(), premiumRepositoryProvider.get());
  }

  public static CategoriesViewModel_Factory create(
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    return new CategoriesViewModel_Factory(categoryRepositoryProvider, premiumRepositoryProvider);
  }

  public static CategoriesViewModel newInstance(CategoryRepository categoryRepository,
      PremiumRepository premiumRepository) {
    return new CategoriesViewModel(categoryRepository, premiumRepository);
  }
}
