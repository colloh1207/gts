package com.sdd.marketplace.feature.chat.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.BlockRepository;
import com.sdd.marketplace.domain.repository.ChatRepository;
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
public final class ChatDetailViewModel_Factory implements Factory<ChatDetailViewModel> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<BlockRepository> blockRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public ChatDetailViewModel_Factory(Provider<ChatRepository> chatRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.blockRepositoryProvider = blockRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public ChatDetailViewModel get() {
    return newInstance(chatRepositoryProvider.get(), authRepositoryProvider.get(), blockRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static ChatDetailViewModel_Factory create(Provider<ChatRepository> chatRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new ChatDetailViewModel_Factory(chatRepositoryProvider, authRepositoryProvider, blockRepositoryProvider, savedStateHandleProvider);
  }

  public static ChatDetailViewModel newInstance(ChatRepository chatRepository,
      AuthRepository authRepository, BlockRepository blockRepository,
      SavedStateHandle savedStateHandle) {
    return new ChatDetailViewModel(chatRepository, authRepository, blockRepository, savedStateHandle);
  }
}
