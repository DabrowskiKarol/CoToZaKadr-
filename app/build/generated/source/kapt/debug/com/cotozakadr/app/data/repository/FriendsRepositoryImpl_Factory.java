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
public final class FriendsRepositoryImpl_Factory implements Factory<FriendsRepositoryImpl> {
  private final Provider<FakeContentDataSource> fakeContentDataSourceProvider;

  public FriendsRepositoryImpl_Factory(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider) {
    this.fakeContentDataSourceProvider = fakeContentDataSourceProvider;
  }

  @Override
  public FriendsRepositoryImpl get() {
    return newInstance(fakeContentDataSourceProvider.get());
  }

  public static FriendsRepositoryImpl_Factory create(
      Provider<FakeContentDataSource> fakeContentDataSourceProvider) {
    return new FriendsRepositoryImpl_Factory(fakeContentDataSourceProvider);
  }

  public static FriendsRepositoryImpl newInstance(FakeContentDataSource fakeContentDataSource) {
    return new FriendsRepositoryImpl(fakeContentDataSource);
  }
}
