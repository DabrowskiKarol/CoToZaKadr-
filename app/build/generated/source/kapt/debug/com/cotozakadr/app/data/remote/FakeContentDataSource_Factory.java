package com.cotozakadr.app.data.remote;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class FakeContentDataSource_Factory implements Factory<FakeContentDataSource> {
  @Override
  public FakeContentDataSource get() {
    return newInstance();
  }

  public static FakeContentDataSource_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static FakeContentDataSource newInstance() {
    return new FakeContentDataSource();
  }

  private static final class InstanceHolder {
    private static final FakeContentDataSource_Factory INSTANCE = new FakeContentDataSource_Factory();
  }
}
