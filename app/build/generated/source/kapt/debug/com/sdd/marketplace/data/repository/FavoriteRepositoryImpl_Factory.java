package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.FavoriteDao;
import com.sdd.marketplace.data.local.dao.ProductDao;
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
public final class FavoriteRepositoryImpl_Factory implements Factory<FavoriteRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<FavoriteDao> favoriteDaoProvider;

  private final Provider<ProductDao> productDaoProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  public FavoriteRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<FavoriteDao> favoriteDaoProvider, Provider<ProductDao> productDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    this.postgrestProvider = postgrestProvider;
    this.favoriteDaoProvider = favoriteDaoProvider;
    this.productDaoProvider = productDaoProvider;
    this.authRepositoryProvider = authRepositoryProvider;
  }

  @Override
  public FavoriteRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), favoriteDaoProvider.get(), productDaoProvider.get(), authRepositoryProvider.get());
  }

  public static FavoriteRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<FavoriteDao> favoriteDaoProvider, Provider<ProductDao> productDaoProvider,
      Provider<AuthRepository> authRepositoryProvider) {
    return new FavoriteRepositoryImpl_Factory(postgrestProvider, favoriteDaoProvider, productDaoProvider, authRepositoryProvider);
  }

  public static FavoriteRepositoryImpl newInstance(Postgrest postgrest, FavoriteDao favoriteDao,
      ProductDao productDao, AuthRepository authRepository) {
    return new FavoriteRepositoryImpl(postgrest, favoriteDao, productDao, authRepository);
  }
}
