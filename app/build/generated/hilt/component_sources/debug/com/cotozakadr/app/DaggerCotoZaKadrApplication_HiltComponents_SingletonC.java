package com.cotozakadr.app;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.cotozakadr.app.core.localization.LocaleManager;
import com.cotozakadr.app.data.local.CotoZaKadrDatabase;
import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.local.prefs.SettingsDataStore;
import com.cotozakadr.app.data.remote.FakeContentDataSource;
import com.cotozakadr.app.data.repository.CategoryRepositoryImpl;
import com.cotozakadr.app.data.repository.ChallengeRepositoryImpl;
import com.cotozakadr.app.data.repository.FriendsRepositoryImpl;
import com.cotozakadr.app.data.repository.LeaderboardRepositoryImpl;
import com.cotozakadr.app.data.repository.MockAuthRepository;
import com.cotozakadr.app.data.repository.PremiumRepositoryImpl;
import com.cotozakadr.app.data.repository.SettingsRepositoryImpl;
import com.cotozakadr.app.di.AppModule_ProvideChallengeDaoFactory;
import com.cotozakadr.app.di.AppModule_ProvideDatabaseFactory;
import com.cotozakadr.app.di.AppModule_ProvideGuessAttemptDaoFactory;
import com.cotozakadr.app.di.AppModule_ProvidePlayedChallengeDaoFactory;
import com.cotozakadr.app.domain.usecase.CalculateScoreUseCase;
import com.cotozakadr.app.domain.usecase.CheckGuessUseCase;
import com.cotozakadr.app.domain.usecase.RefreshDailyChallengeUseCase;
import com.cotozakadr.app.domain.usecase.SubmitDailyChallengeResultUseCase;
import com.cotozakadr.app.presentation.categories.CategoriesViewModel;
import com.cotozakadr.app.presentation.categories.CategoriesViewModel_HiltModules;
import com.cotozakadr.app.presentation.categories.CategoryDetailsViewModel;
import com.cotozakadr.app.presentation.categories.CategoryDetailsViewModel_HiltModules;
import com.cotozakadr.app.presentation.challenge.DailyChallengeViewModel;
import com.cotozakadr.app.presentation.challenge.DailyChallengeViewModel_HiltModules;
import com.cotozakadr.app.presentation.friends.FriendsViewModel;
import com.cotozakadr.app.presentation.friends.FriendsViewModel_HiltModules;
import com.cotozakadr.app.presentation.home.HomeViewModel;
import com.cotozakadr.app.presentation.home.HomeViewModel_HiltModules;
import com.cotozakadr.app.presentation.onboarding.OnboardingViewModel;
import com.cotozakadr.app.presentation.onboarding.OnboardingViewModel_HiltModules;
import com.cotozakadr.app.presentation.profile.ProfileViewModel;
import com.cotozakadr.app.presentation.profile.ProfileViewModel_HiltModules;
import com.cotozakadr.app.presentation.rankings.RankingsViewModel;
import com.cotozakadr.app.presentation.rankings.RankingsViewModel_HiltModules;
import com.cotozakadr.app.presentation.root.RootViewModel;
import com.cotozakadr.app.presentation.root.RootViewModel_HiltModules;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerCotoZaKadrApplication_HiltComponents_SingletonC {
  private DaggerCotoZaKadrApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public CotoZaKadrApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements CotoZaKadrApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements CotoZaKadrApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements CotoZaKadrApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements CotoZaKadrApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements CotoZaKadrApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements CotoZaKadrApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements CotoZaKadrApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public CotoZaKadrApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends CotoZaKadrApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends CotoZaKadrApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends CotoZaKadrApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends CotoZaKadrApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(9).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_categories_CategoriesViewModel, CategoriesViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel, CategoryDetailsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel, DailyChallengeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_friends_FriendsViewModel, FriendsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_home_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_onboarding_OnboardingViewModel, OnboardingViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_profile_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_rankings_RankingsViewModel, RankingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_root_RootViewModel, RootViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_cotozakadr_app_presentation_profile_ProfileViewModel = "com.cotozakadr.app.presentation.profile.ProfileViewModel";

      static String com_cotozakadr_app_presentation_home_HomeViewModel = "com.cotozakadr.app.presentation.home.HomeViewModel";

      static String com_cotozakadr_app_presentation_friends_FriendsViewModel = "com.cotozakadr.app.presentation.friends.FriendsViewModel";

      static String com_cotozakadr_app_presentation_root_RootViewModel = "com.cotozakadr.app.presentation.root.RootViewModel";

      static String com_cotozakadr_app_presentation_categories_CategoriesViewModel = "com.cotozakadr.app.presentation.categories.CategoriesViewModel";

      static String com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel = "com.cotozakadr.app.presentation.challenge.DailyChallengeViewModel";

      static String com_cotozakadr_app_presentation_onboarding_OnboardingViewModel = "com.cotozakadr.app.presentation.onboarding.OnboardingViewModel";

      static String com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel = "com.cotozakadr.app.presentation.categories.CategoryDetailsViewModel";

      static String com_cotozakadr_app_presentation_rankings_RankingsViewModel = "com.cotozakadr.app.presentation.rankings.RankingsViewModel";

      @KeepFieldType
      ProfileViewModel com_cotozakadr_app_presentation_profile_ProfileViewModel2;

      @KeepFieldType
      HomeViewModel com_cotozakadr_app_presentation_home_HomeViewModel2;

      @KeepFieldType
      FriendsViewModel com_cotozakadr_app_presentation_friends_FriendsViewModel2;

      @KeepFieldType
      RootViewModel com_cotozakadr_app_presentation_root_RootViewModel2;

      @KeepFieldType
      CategoriesViewModel com_cotozakadr_app_presentation_categories_CategoriesViewModel2;

      @KeepFieldType
      DailyChallengeViewModel com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel2;

      @KeepFieldType
      OnboardingViewModel com_cotozakadr_app_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      CategoryDetailsViewModel com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel2;

      @KeepFieldType
      RankingsViewModel com_cotozakadr_app_presentation_rankings_RankingsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends CotoZaKadrApplication_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<CategoriesViewModel> categoriesViewModelProvider;

    private Provider<CategoryDetailsViewModel> categoryDetailsViewModelProvider;

    private Provider<DailyChallengeViewModel> dailyChallengeViewModelProvider;

    private Provider<FriendsViewModel> friendsViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<OnboardingViewModel> onboardingViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<RankingsViewModel> rankingsViewModelProvider;

    private Provider<RootViewModel> rootViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    private RefreshDailyChallengeUseCase refreshDailyChallengeUseCase() {
      return new RefreshDailyChallengeUseCase(singletonCImpl.challengeRepositoryImplProvider.get());
    }

    private SubmitDailyChallengeResultUseCase submitDailyChallengeResultUseCase() {
      return new SubmitDailyChallengeResultUseCase(singletonCImpl.challengeRepositoryImplProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.categoriesViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.categoryDetailsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.dailyChallengeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.friendsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.onboardingViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.rankingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.rootViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(9).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_categories_CategoriesViewModel, ((Provider) categoriesViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel, ((Provider) categoryDetailsViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel, ((Provider) dailyChallengeViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_friends_FriendsViewModel, ((Provider) friendsViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_home_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_onboarding_OnboardingViewModel, ((Provider) onboardingViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_profile_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_rankings_RankingsViewModel, ((Provider) rankingsViewModelProvider)).put(LazyClassKeyProvider.com_cotozakadr_app_presentation_root_RootViewModel, ((Provider) rootViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_cotozakadr_app_presentation_onboarding_OnboardingViewModel = "com.cotozakadr.app.presentation.onboarding.OnboardingViewModel";

      static String com_cotozakadr_app_presentation_friends_FriendsViewModel = "com.cotozakadr.app.presentation.friends.FriendsViewModel";

      static String com_cotozakadr_app_presentation_categories_CategoriesViewModel = "com.cotozakadr.app.presentation.categories.CategoriesViewModel";

      static String com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel = "com.cotozakadr.app.presentation.categories.CategoryDetailsViewModel";

      static String com_cotozakadr_app_presentation_root_RootViewModel = "com.cotozakadr.app.presentation.root.RootViewModel";

      static String com_cotozakadr_app_presentation_home_HomeViewModel = "com.cotozakadr.app.presentation.home.HomeViewModel";

      static String com_cotozakadr_app_presentation_profile_ProfileViewModel = "com.cotozakadr.app.presentation.profile.ProfileViewModel";

      static String com_cotozakadr_app_presentation_rankings_RankingsViewModel = "com.cotozakadr.app.presentation.rankings.RankingsViewModel";

      static String com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel = "com.cotozakadr.app.presentation.challenge.DailyChallengeViewModel";

      @KeepFieldType
      OnboardingViewModel com_cotozakadr_app_presentation_onboarding_OnboardingViewModel2;

      @KeepFieldType
      FriendsViewModel com_cotozakadr_app_presentation_friends_FriendsViewModel2;

      @KeepFieldType
      CategoriesViewModel com_cotozakadr_app_presentation_categories_CategoriesViewModel2;

      @KeepFieldType
      CategoryDetailsViewModel com_cotozakadr_app_presentation_categories_CategoryDetailsViewModel2;

      @KeepFieldType
      RootViewModel com_cotozakadr_app_presentation_root_RootViewModel2;

      @KeepFieldType
      HomeViewModel com_cotozakadr_app_presentation_home_HomeViewModel2;

      @KeepFieldType
      ProfileViewModel com_cotozakadr_app_presentation_profile_ProfileViewModel2;

      @KeepFieldType
      RankingsViewModel com_cotozakadr_app_presentation_rankings_RankingsViewModel2;

      @KeepFieldType
      DailyChallengeViewModel com_cotozakadr_app_presentation_challenge_DailyChallengeViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.cotozakadr.app.presentation.categories.CategoriesViewModel 
          return (T) new CategoriesViewModel(singletonCImpl.categoryRepositoryImplProvider.get(), singletonCImpl.premiumRepositoryImplProvider.get());

          case 1: // com.cotozakadr.app.presentation.categories.CategoryDetailsViewModel 
          return (T) new CategoryDetailsViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.categoryRepositoryImplProvider.get());

          case 2: // com.cotozakadr.app.presentation.challenge.DailyChallengeViewModel 
          return (T) new DailyChallengeViewModel(singletonCImpl.challengeRepositoryImplProvider.get(), viewModelCImpl.refreshDailyChallengeUseCase(), new CheckGuessUseCase(), new CalculateScoreUseCase(), viewModelCImpl.submitDailyChallengeResultUseCase());

          case 3: // com.cotozakadr.app.presentation.friends.FriendsViewModel 
          return (T) new FriendsViewModel(singletonCImpl.friendsRepositoryImplProvider.get());

          case 4: // com.cotozakadr.app.presentation.home.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.challengeRepositoryImplProvider.get(), singletonCImpl.categoryRepositoryImplProvider.get(), singletonCImpl.mockAuthRepositoryProvider.get(), singletonCImpl.premiumRepositoryImplProvider.get(), viewModelCImpl.refreshDailyChallengeUseCase());

          case 5: // com.cotozakadr.app.presentation.onboarding.OnboardingViewModel 
          return (T) new OnboardingViewModel(singletonCImpl.settingsRepositoryImplProvider.get(), singletonCImpl.mockAuthRepositoryProvider.get());

          case 6: // com.cotozakadr.app.presentation.profile.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.mockAuthRepositoryProvider.get(), singletonCImpl.settingsRepositoryImplProvider.get(), singletonCImpl.premiumRepositoryImplProvider.get());

          case 7: // com.cotozakadr.app.presentation.rankings.RankingsViewModel 
          return (T) new RankingsViewModel(singletonCImpl.leaderboardRepositoryImplProvider.get());

          case 8: // com.cotozakadr.app.presentation.root.RootViewModel 
          return (T) new RootViewModel(singletonCImpl.settingsRepositoryImplProvider.get(), singletonCImpl.localeManagerProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends CotoZaKadrApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends CotoZaKadrApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends CotoZaKadrApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SettingsDataStore> settingsDataStoreProvider;

    private Provider<SettingsRepositoryImpl> settingsRepositoryImplProvider;

    private Provider<LocaleManager> localeManagerProvider;

    private Provider<FakeContentDataSource> fakeContentDataSourceProvider;

    private Provider<CategoryRepositoryImpl> categoryRepositoryImplProvider;

    private Provider<PremiumRepositoryImpl> premiumRepositoryImplProvider;

    private Provider<CotoZaKadrDatabase> provideDatabaseProvider;

    private Provider<ChallengeRepositoryImpl> challengeRepositoryImplProvider;

    private Provider<FriendsRepositoryImpl> friendsRepositoryImplProvider;

    private Provider<MockAuthRepository> mockAuthRepositoryProvider;

    private Provider<LeaderboardRepositoryImpl> leaderboardRepositoryImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private ChallengeDao challengeDao() {
      return AppModule_ProvideChallengeDaoFactory.provideChallengeDao(provideDatabaseProvider.get());
    }

    private PlayedChallengeDao playedChallengeDao() {
      return AppModule_ProvidePlayedChallengeDaoFactory.providePlayedChallengeDao(provideDatabaseProvider.get());
    }

    private GuessAttemptDao guessAttemptDao() {
      return AppModule_ProvideGuessAttemptDaoFactory.provideGuessAttemptDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.settingsDataStoreProvider = DoubleCheck.provider(new SwitchingProvider<SettingsDataStore>(singletonCImpl, 2));
      this.settingsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SettingsRepositoryImpl>(singletonCImpl, 1));
      this.localeManagerProvider = DoubleCheck.provider(new SwitchingProvider<LocaleManager>(singletonCImpl, 0));
      this.fakeContentDataSourceProvider = DoubleCheck.provider(new SwitchingProvider<FakeContentDataSource>(singletonCImpl, 4));
      this.categoryRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<CategoryRepositoryImpl>(singletonCImpl, 3));
      this.premiumRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<PremiumRepositoryImpl>(singletonCImpl, 5));
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<CotoZaKadrDatabase>(singletonCImpl, 7));
      this.challengeRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ChallengeRepositoryImpl>(singletonCImpl, 6));
      this.friendsRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<FriendsRepositoryImpl>(singletonCImpl, 8));
      this.mockAuthRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MockAuthRepository>(singletonCImpl, 9));
      this.leaderboardRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<LeaderboardRepositoryImpl>(singletonCImpl, 10));
    }

    @Override
    public void injectCotoZaKadrApplication(CotoZaKadrApplication cotoZaKadrApplication) {
      injectCotoZaKadrApplication2(cotoZaKadrApplication);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private CotoZaKadrApplication injectCotoZaKadrApplication2(CotoZaKadrApplication instance) {
      CotoZaKadrApplication_MembersInjector.injectLocaleManager(instance, localeManagerProvider.get());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.cotozakadr.app.core.localization.LocaleManager 
          return (T) new LocaleManager(singletonCImpl.settingsRepositoryImplProvider.get());

          case 1: // com.cotozakadr.app.data.repository.SettingsRepositoryImpl 
          return (T) new SettingsRepositoryImpl(singletonCImpl.settingsDataStoreProvider.get());

          case 2: // com.cotozakadr.app.data.local.prefs.SettingsDataStore 
          return (T) new SettingsDataStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 3: // com.cotozakadr.app.data.repository.CategoryRepositoryImpl 
          return (T) new CategoryRepositoryImpl(singletonCImpl.fakeContentDataSourceProvider.get());

          case 4: // com.cotozakadr.app.data.remote.FakeContentDataSource 
          return (T) new FakeContentDataSource();

          case 5: // com.cotozakadr.app.data.repository.PremiumRepositoryImpl 
          return (T) new PremiumRepositoryImpl(singletonCImpl.settingsRepositoryImplProvider.get());

          case 6: // com.cotozakadr.app.data.repository.ChallengeRepositoryImpl 
          return (T) new ChallengeRepositoryImpl(singletonCImpl.fakeContentDataSourceProvider.get(), singletonCImpl.challengeDao(), singletonCImpl.playedChallengeDao(), singletonCImpl.guessAttemptDao());

          case 7: // com.cotozakadr.app.data.local.CotoZaKadrDatabase 
          return (T) AppModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 8: // com.cotozakadr.app.data.repository.FriendsRepositoryImpl 
          return (T) new FriendsRepositoryImpl(singletonCImpl.fakeContentDataSourceProvider.get());

          case 9: // com.cotozakadr.app.data.repository.MockAuthRepository 
          return (T) new MockAuthRepository(singletonCImpl.fakeContentDataSourceProvider.get(), singletonCImpl.premiumRepositoryImplProvider.get());

          case 10: // com.cotozakadr.app.data.repository.LeaderboardRepositoryImpl 
          return (T) new LeaderboardRepositoryImpl(singletonCImpl.fakeContentDataSourceProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
