package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.domain.repository.AuthRepository;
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
public final class ReviewRepositoryImpl_Factory implements Factory<ReviewRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Auth> authProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public ReviewRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<AuthRepository> authRepositoryProvider) {
    this.postgrestProvider = postgrestProvider;
    this.authProvider = authProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public ReviewRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), authProvider.get(), authRepositoryProvider.get());
  }

  public static ReviewRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Auth> authProvider, Provider<AuthRepository> authRepositoryProvider) {
    return new ReviewRepositoryImpl_Factory(postgrestProvider, authProvider, authRepositoryProvider);
  }

  public static ReviewRepositoryImpl newInstance(Postgrest postgrest, Auth auth,
      AuthRepository authRepository) {
    return new ReviewRepositoryImpl(postgrest, auth, authRepository);
  }
}
