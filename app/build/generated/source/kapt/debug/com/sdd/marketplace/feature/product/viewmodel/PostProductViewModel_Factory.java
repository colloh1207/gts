package com.sdd.marketplace.feature.product.viewmodel;

import android.content.Context;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.ProductRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class PostProductViewModel_Factory implements Factory<PostProductViewModel> {
  private final Provider<ProductRepository> productRepositoryProvider;

  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<Context> contextProvider;

  public PostProductViewModel_Factory(Provider<ProductRepository> productRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    this.productRepositoryProvider = productRepositoryProvider;
    this.authRepositoryProvider = authRepositoryProvider;
    this.contextProvider = contextProvider;
  }

  @Override
  public PostProductViewModel get() {
    return newInstance(productRepositoryProvider.get(), authRepositoryProvider.get(), contextProvider.get());
  }

  public static PostProductViewModel_Factory create(
      Provider<ProductRepository> productRepositoryProvider,
      Provider<AuthRepository> authRepositoryProvider, Provider<Context> contextProvider) {
    return new PostProductViewModel_Factory(productRepositoryProvider, authRepositoryProvider, contextProvider);
  }

  public static PostProductViewModel newInstance(ProductRepository productRepository,
      AuthRepository authRepository, Context context) {
    return new PostProductViewModel(productRepository, authRepository, context);
  }
}
