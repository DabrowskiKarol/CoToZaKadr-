package com.cotozakadr.app.presentation.root;

import com.cotozakadr.app.core.localization.LocaleManager;
import com.cotozakadr.app.domain.repository.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class RootViewModel_Factory implements Factory<RootViewModel> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<LocaleManager> localeManagerProvider;

  public RootViewModel_Factory(Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<LocaleManager> localeManagerProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.localeManagerProvider = localeManagerProvider;
  }

  @Override
  public RootViewModel get() {
    return newInstance(settingsRepositoryProvider.get(), localeManagerProvider.get());
  }

  public static RootViewModel_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<LocaleManager> localeManagerProvider) {
    return new RootViewModel_Factory(settingsRepositoryProvider, localeManagerProvider);
  }

  public static RootViewModel newInstance(SettingsRepository settingsRepository,
      LocaleManager localeManager) {
    return new RootViewModel(settingsRepository, localeManager);
  }
}
