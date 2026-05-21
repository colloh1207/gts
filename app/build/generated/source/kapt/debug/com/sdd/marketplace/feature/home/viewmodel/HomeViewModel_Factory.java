package com.sdd.marketplace.feature.home.viewmodel;

import com.sdd.marketplace.domain.repository.FavoriteRepository;
import com.sdd.marketplace.domain.repository.NotificationRepository;
import com.sdd.marketplace.domain.repository.ProductRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<FavoriteRepository> favoriteRepositoryProvider;

  private final Provider<NotificationRepository> notificationRepositoryProvider;

  public HomeViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<FavoriteRepository> favoriteRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.favoriteRepositoryProvider = favoriteRepositoryProvider;
    this.notificationRepositoryProvider = notificationRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(productRepositoryProvider.get(), favoriteRepositoryProvider.get(), notificationRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ProductRepository> productRepositoryProvider,
      Provider<FavoriteRepository> favoriteRepositoryProvider,
      Provider<NotificationRepository> notificationRepositoryProvider) {
    return new HomeViewModel_Factory(productRepositoryProvider, favoriteRepositoryProvider, notificationRepositoryProvider);
  }

  public static HomeViewModel newInstance(ProductRepository productRepository,
      FavoriteRepository favoriteRepository, NotificationRepository notificationRepository) {
    return new HomeViewModel(productRepository, favoriteRepository, notificationRepository);
  }
}
