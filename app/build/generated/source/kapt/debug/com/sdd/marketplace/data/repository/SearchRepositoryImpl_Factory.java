package com.sdd.marketplace.data.repository;

import android.content.Context;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.postgrest.Postgrest;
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
public final class SearchRepositoryImpl_Factory implements Factory<SearchRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Context> contextProvider;

  public SearchRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Context> contextProvider) {
    this.postgrestProvider = postgrestProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public SearchRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), contextProvider.get());
  }

  public static SearchRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Context> contextProvider) {
    return new SearchRepositoryImpl_Factory(postgrestProvider, contextProvider);
  }

  public static SearchRepositoryImpl newInstance(Postgrest postgrest, Context context) {
    return new SearchRepositoryImpl(postgrest, context);
  }
}
