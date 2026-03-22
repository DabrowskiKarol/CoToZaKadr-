package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.domain.repository.PremiumRepository;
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
public final class MockAuthRepository_Factory implements Factory<MockAuthRepository> {
  private final Provider<FakeContentDataSource> fakeContentDataSourceProvider;

  private final Provider<PremiumRepository> premiumRepositoryProvider;

  public MockAuthRepository_Factory(Provider<FakeContentDataSource> fakeContentDataSourceProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    this.fakeContentDataSourceProvider = fakeContentDataSourceProvider;
    this.premiumRepositoryProvider = premiumRepositoryProvider;
  }

  @Override
  public MockAuthRepository get() {
    return newInstance(fakeContentDataSourceProvider.get(), premiumRepositoryProvider.get());
  }

  public static MockAuthRepository_Factory create(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    return new MockAuthRepository_Factory(fakeContentDataSourceProvider, premiumRepositoryProvider);
  }

  public static MockAuthRepository newInstance(FakeContentDataSource fakeContentDataSource,
      PremiumRepository premiumRepository) {
    return new MockAuthRepository(fakeContentDataSource, premiumRepository);
  }
}
