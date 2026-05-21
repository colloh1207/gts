package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.ChatDao;
import com.sdd.marketplace.data.local.dao.MessageDao;
import com.sdd.marketplace.domain.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.realtime.Realtime;
import io.github.jan.supabase.storage.Storage;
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
public final class ChatRepositoryImpl_Factory implements Factory<ChatRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Realtime> realtimeProvider;

  private final Provider<Storage> storageProvider;

  private final Provider<ChatDao> chatDaoProvider;

  private final Provider<MessageDao> messageDaoProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public ChatRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Realtime> realtimeProvider, Provider<Storage> storageProvider,
      Provider<ChatDao> chatDaoProvider, Provider<MessageDao> messageDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.postgrestProvider = postgrestProvider;
    this.realtimeProvider = realtimeProvider;
    this.storageProvider = storageProvider;
    this.chatDaoProvider = chatDaoProvider;
    this.messageDaoProvider = messageDaoProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public ChatRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), realtimeProvider.get(), storageProvider.get(), chatDaoProvider.get(), messageDaoProvider.get(), authRepositoryProvider.get());
  }

  public static ChatRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Realtime> realtimeProvider, Provider<Storage> storageProvider,
      Provider<ChatDao> chatDaoProvider, Provider<MessageDao> messageDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new ChatRepositoryImpl_Factory(postgrestProvider, realtimeProvider, storageProvider, chatDaoProvider, messageDaoProvider, authRepositoryProvider);
  }

  public static ChatRepositoryImpl newInstance(Postgrest postgrest, Realtime realtime,
      Storage storage, ChatDao chatDao, MessageDao messageDao, AuthRepository authRepository) {
    return new ChatRepositoryImpl(postgrest, realtime, storage, chatDao, messageDao, authRepository);
  }
}
