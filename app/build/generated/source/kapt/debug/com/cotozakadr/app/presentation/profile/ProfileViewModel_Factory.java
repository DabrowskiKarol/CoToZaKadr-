package com.cotozakadr.app.presentation.profile;

import com.cotozakadr.app.domain.repository.AuthRepository;
import com.cotozakadr.app.domain.repository.PremiumRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  private final Provider<PremiumRepository> premiumRepositoryProvider;

  public ProfileViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
    this.premiumRepositoryProvider = premiumRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(authRepositoryProvider.get(), settingsRepositoryProvider.get(), premiumRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider,
      Provider<PremiumRepository> premiumRepositoryProvider) {
    return new ProfileViewModel_Factory(authRepositoryProvider, settingsRepositoryProvider, premiumRepositoryProvider);
  }

  public static ProfileViewModel newInstance(AuthRepository authRepository,
      SettingsRepository settingsRepository, PremiumRepository premiumRepository) {
    return new ProfileViewModel(authRepository, settingsRepository, premiumRepository);
  }
}
