package com.cotozakadr.app.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class CheckGuessUseCase_Factory implements Factory<CheckGuessUseCase> {
  @Override
  public CheckGuessUseCase get() {
    return newInstance();
  }

  public static CheckGuessUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CheckGuessUseCase newInstance() {
    return new CheckGuessUseCase();
  }

  private static final class InstanceHolder {
    private static final CheckGuessUseCase_Factory INSTANCE = new CheckGuessUseCase_Factory();
  }
}
