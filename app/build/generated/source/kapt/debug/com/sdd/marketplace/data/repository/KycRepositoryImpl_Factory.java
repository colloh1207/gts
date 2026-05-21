package com.sdd.marketplace.data.repository;

import android.content.Context;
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
public final class KycRepositoryImpl_Factory implements Factory<KycRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Auth> authProvider;

  private final Provider<Storage> storageProvider;

  private final Provider<Context> contextProvider;

  public KycRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Storage> storageProvider,
      Provider<Context> contextProvider) {
    this.postgrestProvider = postgrestProvider;
    this.authProvider = authProvider;
    this.storageProvider = storageProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public KycRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), authProvider.get(), storageProvider.get(), contextProvider.get());
  }

  public static KycRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<Storage> storageProvider,
      Provider<Context> contextProvider) {
    return new KycRepositoryImpl_Factory(postgrestProvider, authProvider, storageProvider, contextProvider);
  }

  public static KycRepositoryImpl newInstance(Postgrest postgrest, Auth auth, Storage storage,
      Context context) {
    return new KycRepositoryImpl(postgrest, auth, storage, context);
  }
}
