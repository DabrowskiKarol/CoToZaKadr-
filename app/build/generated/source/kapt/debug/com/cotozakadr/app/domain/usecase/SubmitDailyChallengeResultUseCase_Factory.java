package com.cotozakadr.app.domain.usecase;

import com.cotozakadr.app.domain.repository.ChallengeRepository;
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
public final class SubmitDailyChallengeResultUseCase_Factory implements Factory<SubmitDailyChallengeResultUseCase> {
  private final Provider<ChallengeRepository> challengeRepositoryProvider;

  public SubmitDailyChallengeResultUseCase_Factory(
      Provider<ChallengeRepository> challengeRepositoryProvider) {
    this.challengeRepositoryProvider = challengeRepositoryProvider;
  }

  @Override
  public SubmitDailyChallengeResultUseCase get() {
    return newInstance(challengeRepositoryProvider.get());
  }

  public static SubmitDailyChallengeResultUseCase_Factory create(
      Provider<ChallengeRepository> challengeRepositoryProvider) {
    return new SubmitDailyChallengeResultUseCase_Factory(challengeRepositoryProvider);
  }

  public static SubmitDailyChallengeResultUseCase newInstance(
      ChallengeRepository challengeRepository) {
    return new SubmitDailyChallengeResultUseCase(challengeRepository);
  }
}
