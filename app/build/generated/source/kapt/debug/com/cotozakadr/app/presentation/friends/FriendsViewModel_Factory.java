package com.cotozakadr.app.presentation.friends;

import com.cotozakadr.app.domain.repository.FriendsRepository;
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
public final class FriendsViewModel_Factory implements Factory<FriendsViewModel> {
  private final Provider<FriendsRepository> friendsRepositoryProvider;

  public FriendsViewModel_Factory(Provider<FriendsRepository> friendsRepositoryProvider) {
    this.friendsRepositoryProvider = friendsRepositoryProvider;
  }

  @Override
  public FriendsViewModel get() {
    return newInstance(friendsRepositoryProvider.get());
  }

  public static FriendsViewModel_Factory create(
      Provider<FriendsRepository> friendsRepositoryProvider) {
    return new FriendsViewModel_Factory(friendsRepositoryProvider);
  }

  public static FriendsViewModel newInstance(FriendsRepository friendsRepository) {
    return new FriendsViewModel(friendsRepository);
  }
}
