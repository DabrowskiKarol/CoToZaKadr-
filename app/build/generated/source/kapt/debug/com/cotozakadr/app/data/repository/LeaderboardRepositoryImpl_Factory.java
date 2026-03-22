package com.cotozakadr.app.data.repository;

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
public final class LeaderboardRepositoryImpl_Factory implements Factory<LeaderboardRepositoryImpl> {
  private final Provider<FakeContentDataSource> fakeContentDataSourceProvider;

  public LeaderboardRepositoryImpl_Factory(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider) {
    this.fakeContentDataSourceProvider = fakeContentDataSourceProvider;
  }

  @Override
  public LeaderboardRepositoryImpl get() {
    return newInstance(fakeContentDataSourceProvider.get());
  }

  public static LeaderboardRepositoryImpl_Factory create(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider) {
    return new LeaderboardRepositoryImpl_Factory(fakeContentDataSourceProvider);
  }

  public static LeaderboardRepositoryImpl newInstance(FakeContentDataSource fakeContentDataSource) {
    return new LeaderboardRepositoryImpl(fakeContentDataSource);
  }
}
