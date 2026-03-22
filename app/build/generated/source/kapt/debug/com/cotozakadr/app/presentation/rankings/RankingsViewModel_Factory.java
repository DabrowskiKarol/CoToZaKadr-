package com.cotozakadr.app.presentation.rankings;

import com.cotozakadr.app.domain.repository.LeaderboardRepository;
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
public final class RankingsViewModel_Factory implements Factory<RankingsViewModel> {
  private final Provider<LeaderboardRepository> leaderboardRepositoryProvider;

  public RankingsViewModel_Factory(Provider<LeaderboardRepository> leaderboardRepositoryProvider) {
    this.leaderboardRepositoryProvider = leaderboardRepositoryProvider;
  }

  @Override
  public RankingsViewModel get() {
    return newInstance(leaderboardRepositoryProvider.get());
  }

  public static RankingsViewModel_Factory create(
      Provider<LeaderboardRepository> leaderboardRepositoryProvider) {
    return new RankingsViewModel_Factory(leaderboardRepositoryProvider);
  }

  public static RankingsViewModel newInstance(LeaderboardRepository leaderboardRepository) {
    return new RankingsViewModel(leaderboardRepository);
  }
}
