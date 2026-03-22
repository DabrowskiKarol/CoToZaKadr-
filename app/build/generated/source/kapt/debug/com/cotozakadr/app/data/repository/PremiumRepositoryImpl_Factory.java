package com.cotozakadr.app.data.repository;

import com.cotozakadr.app.domain.repository.SettingsRepository;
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
public final class PremiumRepositoryImpl_Factory implements Factory<PremiumRepositoryImpl> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public PremiumRepositoryImpl_Factory(Provider<SettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public PremiumRepositoryImpl get() {
    return newInstance(settingsRepositoryProvider.get());
  }

  public static PremiumRepositoryImpl_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new PremiumRepositoryImpl_Factory(settingsRepositoryProvider);
  }

  public static PremiumRepositoryImpl newInstance(SettingsRepository settingsRepository) {
    return new PremiumRepositoryImpl(settingsRepository);
  }
}
