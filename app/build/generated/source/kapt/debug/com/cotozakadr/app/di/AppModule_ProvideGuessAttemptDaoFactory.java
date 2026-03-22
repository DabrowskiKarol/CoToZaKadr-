package com.cotozakadr.app.di;

import com.cotozakadr.app.data.local.CotoZaKadrDatabase;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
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
public final class AppModule_ProvideGuessAttemptDaoFactory implements Factory<GuessAttemptDao> {
  private final Provider<CotoZaKadrDatabase> dbProvider;

  public AppModule_ProvideGuessAttemptDaoFactory(Provider<CotoZaKadrDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public GuessAttemptDao get() {
    return provideGuessAttemptDao(dbProvider.get());
  }

  public static AppModule_ProvideGuessAttemptDaoFactory create(
      Provider<CotoZaKadrDatabase> dbProvider) {
    return new AppModule_ProvideGuessAttemptDaoFactory(dbProvider);
  }

  public static GuessAttemptDao provideGuessAttemptDao(CotoZaKadrDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGuessAttemptDao(db));
  }
}
