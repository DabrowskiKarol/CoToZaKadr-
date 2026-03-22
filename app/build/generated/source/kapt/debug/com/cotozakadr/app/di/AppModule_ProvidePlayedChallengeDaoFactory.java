package com.cotozakadr.app.di;

import com.cotozakadr.app.data.local.CotoZaKadrDatabase;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvidePlayedChallengeDaoFactory implements Factory<PlayedChallengeDao> {
  private final Provider<CotoZaKadrDatabase> dbProvider;

  public AppModule_ProvidePlayedChallengeDaoFactory(Provider<CotoZaKadrDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public PlayedChallengeDao get() {
    return providePlayedChallengeDao(dbProvider.get());
  }

  public static AppModule_ProvidePlayedChallengeDaoFactory create(
      Provider<CotoZaKadrDatabase> dbProvider) {
    return new AppModule_ProvidePlayedChallengeDaoFactory(dbProvider);
  }

  public static PlayedChallengeDao providePlayedChallengeDao(CotoZaKadrDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.providePlayedChallengeDao(db));
  }
}
