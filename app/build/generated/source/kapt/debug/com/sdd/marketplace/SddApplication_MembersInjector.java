package com.sdd.marketplace;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SddApplication_MembersInjector implements MembersInjector<SddApplication> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public SddApplication_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<SddApplication> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new SddApplication_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(SddApplication instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.sdd.marketplace.SddApplication.workerFactory")
  public static void injectWorkerFactory(SddApplication instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
