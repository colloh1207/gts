package com.sdd.marketplace.feature.product.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.sdd.marketplace.domain.repository.BlockRepository;
import com.sdd.marketplace.domain.repository.ChatRepository;
import com.sdd.marketplace.domain.repository.FavoriteRepository;
import com.sdd.marketplace.domain.repository.ProductRepository;
import com.sdd.marketplace.domain.repository.ReviewRepository;
import com.sdd.marketplace.domain.repository.UserRepository;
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
public final class ProductViewModel_Factory implements Factory<ProductViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<FavoriteRepository> favoriteRepositoryProvider;

  private final Provider<ReviewRepository> reviewRepositoryProvider;

  private final Provider<UserRepository> userRepositoryProvider;

  private final Provider<ChatRepository> chatRepositoryProvider;

  private final Provider<BlockRepository> blockRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public ProductViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<FavoriteRepository> favoriteRepositoryProvider,
      Provider<ReviewRepository> reviewRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.favoriteRepositoryProvider = favoriteRepositoryProvider;
    this.reviewRepositoryProvider = reviewRepositoryProvider;
    this.userRepositoryProvider = userRepositoryProvider;
    this.chatRepositoryProvider = chatRepositoryProvider;
    this.blockRepositoryProvider = blockRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public ProductViewModel get() {
    return newInstance(productRepositoryProvider.get(), favoriteRepositoryProvider.get(), reviewRepositoryProvider.get(), userRepositoryProvider.get(), chatRepositoryProvider.get(), blockRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static ProductViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider,
      Provider<FavoriteRepository> favoriteRepositoryProvider,
      Provider<ReviewRepository> reviewRepositoryProvider,
      Provider<UserRepository> userRepositoryProvider,
      Provider<ChatRepository> chatRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new ProductViewModel_Factory(productRepositoryProvider, favoriteRepositoryProvider, reviewRepositoryProvider, userRepositoryProvider, chatRepositoryProvider, blockRepositoryProvider, savedStateHandleProvider);
  }

  public static ProductViewModel newInstance(ProductRepository productRepository,
      FavoriteRepository favoriteRepository, ReviewRepository reviewRepository,
      UserRepository userRepository, ChatRepository chatRepository, BlockRepository blockRepository,
      SavedStateHandle savedStateHandle) {
    return new ProductViewModel(productRepository, favoriteRepository, reviewRepository, userRepository, chatRepository, blockRepository, savedStateHandle);
  }
}
