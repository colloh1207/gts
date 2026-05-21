package com.sdd.marketplace.feature.orders.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.sdd.marketplace.domain.repository.OrderRepository;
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
public final class OrderViewModel_Factory implements Factory<OrderViewModel> {
  private final Provider<OrderRepository> orderRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public OrderViewModel_Factory(Provider<OrderRepository> orderRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.orderRepositoryProvider = orderRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public OrderViewModel get() {
    return newInstance(orderRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static OrderViewModel_Factory create(Provider<OrderRepository> orderRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new OrderViewModel_Factory(orderRepositoryProvider, savedStateHandleProvider);
  }

  public static OrderViewModel newInstance(OrderRepository orderRepository,
      SavedStateHandle savedStateHandle) {
    return new OrderViewModel(orderRepository, savedStateHandle);
  }
}
