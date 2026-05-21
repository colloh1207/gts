package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.NotificationDao;
import com.sdd.marketplace.domain.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.postgrest.Postgrest;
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
public final class NotificationRepositoryImpl_Factory implements Factory<NotificationRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<NotificationDao> notificationDaoProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public NotificationRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<NotificationDao> notificationDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.postgrestProvider = postgrestProvider;
    this.notificationDaoProvider = notificationDaoProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public NotificationRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), notificationDaoProvider.get(), authRepositoryProvider.get());
  }

  public static NotificationRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<NotificationDao> notificationDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new NotificationRepositoryImpl_Factory(postgrestProvider, notificationDaoProvider, authRepositoryProvider);
  }

  public static NotificationRepositoryImpl newInstance(Postgrest postgrest,
      NotificationDao notificationDao, AuthRepository authRepository) {
    return new NotificationRepositoryImpl(postgrest, notificationDao, authRepository);
  }
}
