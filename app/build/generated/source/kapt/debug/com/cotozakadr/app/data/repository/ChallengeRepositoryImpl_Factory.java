package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.remote.FakeContentDataSource;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ChallengeRepositoryImpl_Factory implements Factory<ChallengeRepositoryImpl> {
  private final Provider<FakeContentDataSource> fakeContentDataSourceProvider;

  private final Provider<ChallengeDao> challengeDaoProvider;

  private final Provider<PlayedChallengeDao> playedChallengeDaoProvider;

  private final Provider<GuessAttemptDao> guessAttemptDaoProvider;

  public ChallengeRepositoryImpl_Factory(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider,
      Provider<ChallengeDao> challengeDaoProvider,
      Provider<PlayedChallengeDao> playedChallengeDaoProvider,
      Provider<GuessAttemptDao> guessAttemptDaoProvider) {
    this.fakeContentDataSourceProvider = fakeContentDataSourceProvider;
    this.challengeDaoProvider = challengeDaoProvider;
    this.playedChallengeDaoProvider = playedChallengeDaoProvider;
    this.guessAttemptDaoProvider = guessAttemptDaoProvider;
  }

  @Override
  public ChallengeRepositoryImpl get() {
    return newInstance(fakeContentDataSourceProvider.get(), challengeDaoProvider.get(), playedChallengeDaoProvider.get(), guessAttemptDaoProvider.get());
  }

  public static ChallengeRepositoryImpl_Factory create(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider,
      Provider<ChallengeDao> challengeDaoProvider,
      Provider<PlayedChallengeDao> playedChallengeDaoProvider,
      Provider<GuessAttemptDao> guessAttemptDaoProvider) {
    return new ChallengeRepositoryImpl_Factory(fakeContentDataSourceProvider, challengeDaoProvider, playedChallengeDaoProvider, guessAttemptDaoProvider);
  }

  public static ChallengeRepositoryImpl newInstance(FakeContentDataSource fakeContentDataSource,
      ChallengeDao challengeDao, PlayedChallengeDao playedChallengeDao,
      GuessAttemptDao guessAttemptDao) {
    return new ChallengeRepositoryImpl(fakeContentDataSource, challengeDao, playedChallengeDao, guessAttemptDao);
  }
}
