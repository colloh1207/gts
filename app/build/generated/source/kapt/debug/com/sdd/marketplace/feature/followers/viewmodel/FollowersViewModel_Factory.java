package com.sdd.marketplace.feature.followers.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.sdd.marketplace.domain.repository.UserRepository;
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
public final class FollowersViewModel_Factory implements Factory<FollowersViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public FollowersViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public FollowersViewModel get() {
    return newInstance(userRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static FollowersViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new FollowersViewModel_Factory(userRepositoryProvider, savedStateHandleProvider);
  }

  public static FollowersViewModel newInstance(UserRepository userRepository,
      SavedStateHandle savedStateHandle) {
    return new FollowersViewModel(userRepository, savedStateHandle);
  }
}
