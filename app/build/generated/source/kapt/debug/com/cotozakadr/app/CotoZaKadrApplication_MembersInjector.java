package com.cotozakadr.app;

import com.cotozakadr.app.core.localization.LocaleManager;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class CotoZaKadrApplication_MembersInjector implements MembersInjector<CotoZaKadrApplication> {
  private final Provider<LocaleManager> localeManagerProvider;

  public CotoZaKadrApplication_MembersInjector(Provider<LocaleManager> localeManagerProvider) {
    this.localeManagerProvider = localeManagerProvider;
  }

  public static MembersInjector<CotoZaKadrApplication> create(
      Provider<LocaleManager> localeManagerProvider) {
    return new CotoZaKadrApplication_MembersInjector(localeManagerProvider);
  }

  @Override
  public void injectMembers(CotoZaKadrApplication instance) {
    injectLocaleManager(instance, localeManagerProvider.get());
  }

  @InjectedFieldSignature("com.cotozakadr.app.CotoZaKadrApplication.localeManager")
  public static void injectLocaleManager(CotoZaKadrApplication instance,
      LocaleManager localeManager) {
    instance.localeManager = localeManager;
  }
}
