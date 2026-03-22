package com.cotozakadr.app.presentation.home;

import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.CategoryRepository;
import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ChallengeRepository> challengeRepositoryProvider;

  private final Provider<CategoryRepository> categoryRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<PremiumRepository> premiumRepositoryProvider;

  private final Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider;

  public HomeViewModel_Factory(Provider<ChallengeRepository> challengeRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider,
      Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider) {
    this.challengeRepositoryProvider = challengeRepositoryProvider;
    this.categoryRepositoryProvider = categoryRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.premiumRepositoryProvider = premiumRepositoryProvider;
    this.refreshDailyChallengeUseCaseProvider = refreshDailyChallengeUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(challengeRepositoryProvider.get(), categoryRepositoryProvider.get(), authRepositoryProvider.get(), premiumRepositoryProvider.get(), refreshDailyChallengeUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<ChallengeRepository> challengeRepositoryProvider,
      Provider<CategoryRepository> categoryRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider,
      Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider) {
    return new HomeViewModel_Factory(challengeRepositoryProvider, categoryRepositoryProvider, authRepositoryProvider, premiumRepositoryProvider, refreshDailyChallengeUseCaseProvider);
  }

  public static HomeViewModel newInstance(ChallengeRepository challengeRepository,
      CategoryRepository categoryRepository, AuthRepository authRepository,
      PremiumRepository premiumRepository,
      RefreshDailyChallengeUseCase refreshDailyChallengeUseCase) {
    return new HomeViewModel(challengeRepository, categoryRepository, authRepository, premiumRepository, refreshDailyChallengeUseCase);
  }
}
