package com.sdd.marketplace.core.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.sdd.marketplace.domain.repository.ProductRepository;
import com.sdd.marketplace.domain.repository.UserRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class SyncWorker_Factory {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  public SyncWorker_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
  }

  public SyncWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, productRepositoryProvider.get(), userRepositoryProvider.get());
  }

  public static SyncWorker_Factory create(Provider<ProductRepository> productRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider) {
    return new SyncWorker_Factory(productRepositoryProvider, userRepositoryProvider);
  }

  public static SyncWorker newInstance(Context context, WorkerParameters workerParams,
      ProductRepository productRepository, UserRepository userRepository) {
    return new SyncWorker(context, workerParams, productRepository, userRepository);
  }
}
