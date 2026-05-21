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
public final class BlockRepositoryImpl_Factory implements Factory<BlockRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Auth> authProvider;

  private final Provider<Functions> functionsProvider;

  public BlockRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Functions> functionsProvider) {
    this.postgrestProvider = postgrestProvider;
    this.authProvider = authProvider;
    this.functionsProvider = functionsProvider;
  }

  @Override
  public BlockRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), authProvider.get(), functionsProvider.get());
  }

  public static BlockRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Functions> functionsProvider) {
    return new BlockRepositoryImpl_Factory(postgrestProvider, authProvider, functionsProvider);
  }

  public static BlockRepositoryImpl newInstance(Postgrest postgrest, Auth auth,
      Functions functions) {
    return new BlockRepositoryImpl(postgrest, auth, functions);
  }
}
