package com.cotozakadr.app.core.localization;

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
public final class LocaleManager_Factory implements Factory<LocaleManager> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public LocaleManager_Factory(Provider<SettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public LocaleManager get() {
    return newInstance(settingsRepositoryProvider.get());
  }

  public static LocaleManager_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new LocaleManager_Factory(settingsRepositoryProvider);
  }

  public static LocaleManager newInstance(SettingsRepository settingsRepository) {
    return new LocaleManager(settingsRepository);
  }
}
