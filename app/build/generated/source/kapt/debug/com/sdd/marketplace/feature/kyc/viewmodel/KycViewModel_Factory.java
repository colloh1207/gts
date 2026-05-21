package com.sdd.marketplace.feature.kyc.viewmodel;

import com.sdd.marketplace.domain.repository.KycRepository;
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
public final class KycViewModel_Factory implements Factory<KycViewModel> {
  private final Provider<KycRepository> kycRepositoryProvider;

  public KycViewModel_Factory(Provider<KycRepository> kycRepositoryProvider) {
    this.kycRepositoryProvider = kycRepositoryProvider;
  }

  @Override
  public KycViewModel get() {
    return newInstance(kycRepositoryProvider.get());
  }

  public static KycViewModel_Factory create(Provider<KycRepository> kycRepositoryProvider) {
    return new KycViewModel_Factory(kycRepositoryProvider);
  }

  public static KycViewModel newInstance(KycRepository kycRepository) {
    return new KycViewModel(kycRepository);
  }
}
