package com.sdd.marketplace.data.repository;

import android.content.Context;
import com.sdd.marketplace.data.local.dao.UserDao;
import com.sdd.marketplace.domain.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.storage.Storage;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata("dagger.hilt.android.qualifiers.ApplicationContext")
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
public final class UserRepositoryImpl_Factory implements Factory<UserRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Storage> storageProvider;

  private final Provider<UserDao> userDaoProvider;

  private final Provider<Auth> authProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<Context> contextProvider;

  public UserRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Storage> storageProvider, Provider<UserDao> userDaoProvider,
      Provider<Auth> authProvider, Provider<AuthRepository> authRepositoryProvider,
      Provider<Context> contextProvider) {
    this.postgrestProvider = postgrestProvider;
    this.storageProvider = storageProvider;
    this.userDaoProvider = userDaoProvider;
    this.authProvider = authProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public UserRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), storageProvider.get(), userDaoProvider.get(), authProvider.get(), authRepositoryProvider.get(), contextProvider.get());
  }

  public static UserRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Storage> storageProvider, Provider<UserDao> userDaoProvider,
      Provider<Auth> authProvider, Provider<AuthRepository> authRepositoryProvider,
      Provider<Context> contextProvider) {
    return new UserRepositoryImpl_Factory(postgrestProvider, storageProvider, userDaoProvider, authProvider, authRepositoryProvider, contextProvider);
  }

  public static UserRepositoryImpl newInstance(Postgrest postgrest, Storage storage,
      UserDao userDao, Auth auth, AuthRepository authRepository, Context context) {
    return new UserRepositoryImpl(postgrest, storage, userDao, auth, authRepository, context);
  }
}
