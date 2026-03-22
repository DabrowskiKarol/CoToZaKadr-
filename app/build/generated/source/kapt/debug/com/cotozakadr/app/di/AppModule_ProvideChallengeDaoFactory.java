package com.cotozakadr.app.di;

import com.cotozakadr.app.data.local.CotoZaKadrDatabase;
import com.cotozakadr.app.data.local.dao.ChallengeDao;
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
public final class AppModule_ProvideChallengeDaoFactory implements Factory<ChallengeDao> {
  private final Provider<CotoZaKadrDatabase> dbProvider;

  public AppModule_ProvideChallengeDaoFactory(Provider<CotoZaKadrDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ChallengeDao get() {
    return provideChallengeDao(dbProvider.get());
  }

  public static AppModule_ProvideChallengeDaoFactory create(
      Provider<CotoZaKadrDatabase> dbProvider) {
    return new AppModule_ProvideChallengeDaoFactory(dbProvider);
  }

  public static ChallengeDao provideChallengeDao(CotoZaKadrDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideChallengeDao(db));
  }
}
