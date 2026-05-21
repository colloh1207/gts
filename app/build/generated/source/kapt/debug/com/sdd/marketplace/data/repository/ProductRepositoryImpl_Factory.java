package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.ProductDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.github.jan.supabase.postgrest.Postgrest;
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
public final class ProductRepositoryImpl_Factory implements Factory<ProductRepositoryImpl> {
  private final Provider<Postgrest> postgrestProvider;

  private final Provider<Storage> storageProvider;

  private final Provider<ProductDao> productDaoProvider;

  public ProductRepositoryImpl_Factory(Provider<Postgrest> postgrestProvider,
      Provider<Storage> storageProvider, Provider<ProductDao> productDaoProvider) {
    this.postgrestProvider = postgrestProvider;
    this.storageProvider = storageProvider;
    this.productDaoProvider = productDaoProvider;
  }

  @Override
  public ProductRepositoryImpl get() {
    return newInstance(postgrestProvider.get(), storageProvider.get(), productDaoProvider.get());
  }

  public static ProductRepositoryImpl_Factory create(Provider<Postgrest> postgrestProvider,
      Provider<Storage> storageProvider, Provider<ProductDao> productDaoProvider) {
    return new ProductRepositoryImpl_Factory(postgrestProvider, storageProvider, productDaoProvider);
  }

  public static ProductRepositoryImpl newInstance(Postgrest postgrest, Storage storage,
      ProductDao productDao) {
    return new ProductRepositoryImpl(postgrest, storage, productDao);
  }
}
