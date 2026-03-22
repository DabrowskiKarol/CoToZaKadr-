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
public final class RefreshDailyChallengeUseCase_Factory implements Factory<RefreshDailyChallengeUseCase> {
  private final Provider<ChallengeRepository> challengeRepositoryProvider;

  public RefreshDailyChallengeUseCase_Factory(
      Provider<ChallengeRepository> challengeRepositoryProvider) {
    this.challengeRepositoryProvider = challengeRepositoryProvider;
  }

  @Override
  public RefreshDailyChallengeUseCase get() {
    return newInstance(challengeRepositoryProvider.get());
  }

  public static RefreshDailyChallengeUseCase_Factory create(
      Provider<ChallengeRepository> challengeRepositoryProvider) {
    return new RefreshDailyChallengeUseCase_Factory(challengeRepositoryProvider);
  }

  public static RefreshDailyChallengeUseCase newInstance(ChallengeRepository challengeRepository) {
    return new RefreshDailyChallengeUseCase(challengeRepository);
  }
}
