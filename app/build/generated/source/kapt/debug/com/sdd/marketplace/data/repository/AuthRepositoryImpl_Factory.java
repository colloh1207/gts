package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.UserDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.auth.Auth;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<Auth> authProvider;

  private final Provider<Postgrest> postgrestProvider;

  private final Provider<UserDao> userDaoProvider;

  public AuthRepositoryImpl_Factory(Provider<Auth> authProvider,
      Provider<Postgrest> postgrestProvider, Provider<UserDao> userDaoProvider) {
    this.authProvider = authProvider;
    this.postgrestProvider = postgrestProvider;
    this.userDaoProvider = userDaoProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(authProvider.get(), postgrestProvider.get(), userDaoProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(Provider<Auth> authProvider,
      Provider<Postgrest> postgrestProvider, Provider<UserDao> userDaoProvider) {
    return new AuthRepositoryImpl_Factory(authProvider, postgrestProvider, userDaoProvider);
  }

  public static AuthRepositoryImpl newInstance(Auth auth, Postgrest postgrest, UserDao userDao) {
    return new AuthRepositoryImpl(auth, postgrest, userDao);
  }
}
