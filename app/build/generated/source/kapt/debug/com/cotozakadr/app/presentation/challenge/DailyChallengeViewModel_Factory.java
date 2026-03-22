package com.cotozakadr.app.presentation.challenge;

import com.cotozakadr.app.domain.repository.ChallengeRepository;
import com.cotozakadr.app.domain.usecase.CalculateScoreUseCase;
import com.cotozakadr.app.domain.usecase.CheckGuessUseCase;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
import com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase;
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
public final class DailyChallengeViewModel_Factory implements Factory<DailyChallengeViewModel> {
  private final Provider<ChallengeRepository> challengeRepositoryProvider;

  private final Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider;

  private final Provider<CheckGuessUseCase> checkGuessUseCaseProvider;

  private final Provider<CalculateScoreUseCase> calculateScoreUseCaseProvider;

  private final Provider<SubmitDailyChallengeResultUseCase> submitDailyChallengeResultUseCaseProvider;

  public DailyChallengeViewModel_Factory(Provider<ChallengeRepository> challengeRepositoryProvider,
      Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider,
      Provider<CheckGuessUseCase> checkGuessUseCaseProvider,
      Provider<CalculateScoreUseCase> calculateScoreUseCaseProvider,
      Provider<SubmitDailyChallengeResultUseCase> submitDailyChallengeResultUseCaseProvider) {
    this.challengeRepositoryProvider = challengeRepositoryProvider;
    this.refreshDailyChallengeUseCaseProvider = refreshDailyChallengeUseCaseProvider;
    this.checkGuessUseCaseProvider = checkGuessUseCaseProvider;
    this.calculateScoreUseCaseProvider = calculateScoreUseCaseProvider;
    this.submitDailyChallengeResultUseCaseProvider = submitDailyChallengeResultUseCaseProvider;
  }

  @Override
  public DailyChallengeViewModel get() {
    return newInstance(challengeRepositoryProvider.get(), refreshDailyChallengeUseCaseProvider.get(), checkGuessUseCaseProvider.get(), calculateScoreUseCaseProvider.get(), submitDailyChallengeResultUseCaseProvider.get());
  }

  public static DailyChallengeViewModel_Factory create(
      Provider<ChallengeRepository> challengeRepositoryProvider,
      Provider<RefreshDailyChallengeUseCase> refreshDailyChallengeUseCaseProvider,
      Provider<CheckGuessUseCase> checkGuessUseCaseProvider,
      Provider<CalculateScoreUseCase> calculateScoreUseCaseProvider,
      Provider<SubmitDailyChallengeResultUseCase> submitDailyChallengeResultUseCaseProvider) {
    return new DailyChallengeViewModel_Factory(challengeRepositoryProvider, refreshDailyChallengeUseCaseProvider, checkGuessUseCaseProvider, calculateScoreUseCaseProvider, submitDailyChallengeResultUseCaseProvider);
  }

  public static DailyChallengeViewModel newInstance(ChallengeRepository challengeRepository,
      RefreshDailyChallengeUseCase refreshDailyChallengeUseCase,
      CheckGuessUseCase checkGuessUseCase, CalculateScoreUseCase calculateScoreUseCase,
      SubmitDailyChallengeResultUseCase submitDailyChallengeResultUseCase) {
    return new DailyChallengeViewModel(challengeRepository, refreshDailyChallengeUseCase, checkGuessUseCase, calculateScoreUseCase, submitDailyChallengeResultUseCase);
  }
}
