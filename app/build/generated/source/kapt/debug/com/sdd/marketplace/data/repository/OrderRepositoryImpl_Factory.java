package com.sdd.marketplace.data.repository;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.functions.Functions;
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
public final class OrderRepositoryImpl_Factory implements Factory<OrderRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Auth> authProvider;

  private final Provider<Functions> functionsProvider;

  public OrderRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Functions> functionsProvider) {
    this.postgrestProvider = postgrestProvider;
    this.authProvider = authProvider;
    this.functionsProvider = functionsProvider;
  }

  @Override
  public OrderRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), authProvider.get(), functionsProvider.get());
  }

  public static OrderRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Functions> functionsProvider) {
    return new OrderRepositoryImpl_Factory(postgrestProvider, authProvider, functionsProvider);
  }

  public static OrderRepositoryImpl newInstance(Postgrest postgrest, Auth auth,
      Functions functions) {
    return new OrderRepositoryImpl(postgrest, auth, functions);
  }
}
