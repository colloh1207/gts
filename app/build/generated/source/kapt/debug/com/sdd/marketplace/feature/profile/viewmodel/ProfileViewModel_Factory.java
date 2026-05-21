package com.sdd.marketplace.feature.profile.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.ChatRepository;
import com.sdd.marketplace.domain.repository.ProductRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public ProfileViewModel_Factory(Provider<UserRepository> userRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.userRepositoryProvider = userRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.productRepositoryProvider = productRepositoryProvider;
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(userRepositoryProvider.get(), authRepositoryProvider.get(), productRepositoryProvider.get(), chatRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static ProfileViewModel_Factory create(Provider<UserRepository> userRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<ProductRepository> productRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new ProfileViewModel_Factory(userRepositoryProvider, authRepositoryProvider, productRepositoryProvider, chatRepositoryProvider, savedStateHandleProvider);
  }

  public static ProfileViewModel newInstance(UserRepository userRepository,
      AuthRepository authRepository, ProductRepository productRepository,
      ChatRepository chatRepository, SavedStateHandle savedStateHandle) {
    return new ProfileViewModel(userRepository, authRepository, productRepository, chatRepository, savedStateHandle);
  }
}
