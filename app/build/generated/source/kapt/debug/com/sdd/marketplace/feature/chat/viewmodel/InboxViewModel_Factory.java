package com.sdd.marketplace.feature.chat.viewmodel;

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
public final class InboxViewModel_Factory implements Factory<InboxViewModel> {
  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<BlockRepository> blockRepositoryProvider;

  public InboxViewModel_Factory(Provider<ChatRepository> chatRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider) {
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.blockRepositoryProvider = blockRepositoryProvider;
  }

  @Override
  public InboxViewModel get() {
    return newInstance(chatRepositoryProvider.get(), blockRepositoryProvider.get());
  }

  public static InboxViewModel_Factory create(Provider<ChatRepository> chatRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider) {
    return new InboxViewModel_Factory(chatRepositoryProvider, blockRepositoryProvider);
  }

  public static InboxViewModel newInstance(ChatRepository chatRepository,
      BlockRepository blockRepository) {
    return new InboxViewModel(chatRepository, blockRepository);
  }
}
