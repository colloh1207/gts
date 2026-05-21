package com.sdd.marketplace.feature.settings.viewmodel;

import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.BlockRepository;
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
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<BlockRepository> blockRepositoryProvider;

  public SettingsViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.blockRepositoryProvider = blockRepositoryProvider;
  }

  @Override
  public SettingsViewModel get() {
    return newInstance(authRepositoryProvider.get(), blockRepositoryProvider.get());
  }

  public static SettingsViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<BlockRepository> blockRepositoryProvider) {
    return new SettingsViewModel_Factory(authRepositoryProvider, blockRepositoryProvider);
  }

  public static SettingsViewModel newInstance(AuthRepository authRepository,
      BlockRepository blockRepository) {
    return new SettingsViewModel(authRepository, blockRepository);
  }
}
