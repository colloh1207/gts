package com.sdd.marketplace.feature.product.ui.screens;

import com.sdd.marketplace.domain.repository.FavoriteRepository;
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
public final class WishlistViewModel_Factory implements Factory<WishlistViewModel> {
  private final Provider<FavoriteRepository> favoriteRepositoryProvider;

  public WishlistViewModel_Factory(Provider<FavoriteRepository> favoriteRepositoryProvider) {
    this.favoriteRepositoryProvider = favoriteRepositoryProvider;
  }

  @Override
  public WishlistViewModel get() {
    return newInstance(favoriteRepositoryProvider.get());
  }

  public static WishlistViewModel_Factory create(
      Provider<FavoriteRepository> favoriteRepositoryProvider) {
    return new WishlistViewModel_Factory(favoriteRepositoryProvider);
  }

  public static WishlistViewModel newInstance(FavoriteRepository favoriteRepository) {
    return new WishlistViewModel(favoriteRepository);
  }
}
