package com.sdd.marketplace;

import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerAssistedFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideChatDaoFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideFavoriteDaoFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideMessageDaoFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideNotificationDaoFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideProductDaoFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideSddDatabaseFactory;
import com.sdd.marketplace.core.di.DatabaseModule_ProvideUserDaoFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabaseAuthFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabaseClientFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabaseFunctionsFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabasePostgrestFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabaseRealtimeFactory;
import com.sdd.marketplace.core.di.SupabaseModule_ProvideSupabaseStorageFactory;
import com.sdd.marketplace.core.worker.SyncWorker;
import com.sdd.marketplace.core.worker.SyncWorker_AssistedFactory;
import com.sdd.marketplace.data.local.SddDatabase;
import com.sdd.marketplace.data.local.dao.ChatDao;
import com.sdd.marketplace.data.local.dao.FavoriteDao;
import com.sdd.marketplace.data.local.dao.MessageDao;
import com.sdd.marketplace.data.local.dao.NotificationDao;
import com.sdd.marketplace.data.local.dao.ProductDao;
import com.sdd.marketplace.data.local.dao.UserDao;
import com.sdd.marketplace.data.repository.AuthRepositoryImpl;
import com.sdd.marketplace.data.repository.BlockRepositoryImpl;
import com.sdd.marketplace.data.repository.ChatRepositoryImpl;
import com.sdd.marketplace.data.repository.FavoriteRepositoryImpl;
import com.sdd.marketplace.data.repository.KycRepositoryImpl;
import com.sdd.marketplace.data.repository.NotificationRepositoryImpl;
import com.sdd.marketplace.data.repository.OrderRepositoryImpl;
import com.sdd.marketplace.data.repository.ProductRepositoryImpl;
import com.sdd.marketplace.data.repository.ReviewRepositoryImpl;
import com.sdd.marketplace.data.repository.SearchRepositoryImpl;
import com.sdd.marketplace.data.repository.UserRepositoryImpl;
import com.sdd.marketplace.feature.auth.viewmodel.AuthViewModel;
import com.sdd.marketplace.feature.auth.viewmodel.AuthViewModel_HiltModules;
import com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel;
import com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel_HiltModules;
import com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel;
import com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel_HiltModules;
import com.sdd.marketplace.feature.followers.viewmodel.FollowersViewModel;
import com.sdd.marketplace.feature.followers.viewmodel.FollowersViewModel_HiltModules;
import com.sdd.marketplace.feature.home.viewmodel.HomeViewModel;
import com.sdd.marketplace.feature.home.viewmodel.HomeViewModel_HiltModules;
import com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel;
import com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel_HiltModules;
import com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel;
import com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel_HiltModules;
import com.sdd.marketplace.feature.orders.viewmodel.OrderViewModel;
import com.sdd.marketplace.feature.orders.viewmodel.OrderViewModel_HiltModules;
import com.sdd.marketplace.feature.product.ui.screens.WishlistViewModel;
import com.sdd.marketplace.feature.product.ui.screens.WishlistViewModel_HiltModules;
import com.sdd.marketplace.feature.product.viewmodel.PostProductViewModel;
import com.sdd.marketplace.feature.product.viewmodel.PostProductViewModel_HiltModules;
import com.sdd.marketplace.feature.product.viewmodel.ProductViewModel;
import com.sdd.marketplace.feature.product.viewmodel.ProductViewModel_HiltModules;
import com.sdd.marketplace.feature.profile.viewmodel.ProfileViewModel;
import com.sdd.marketplace.feature.profile.viewmodel.ProfileViewModel_HiltModules;
import com.sdd.marketplace.feature.search.viewmodel.SearchViewModel;
import com.sdd.marketplace.feature.search.viewmodel.SearchViewModel_HiltModules;
import com.sdd.marketplace.feature.settings.viewmodel.SettingsViewModel;
import com.sdd.marketplace.feature.settings.viewmodel.SettingsViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import io.github.jan.supabase.SupabaseClient;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.functions.Functions;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.realtime.Realtime;
import io.github.jan.supabase.storage.Storage;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerSddApplication_HiltComponents_SingletonC {
  private DaggerSddApplication_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public SddApplication_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SddApplication_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SddApplication_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SddApplication_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SddApplication_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SddApplication_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SddApplication_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SddApplication_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public SddApplication_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SddApplication_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends SddApplication_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends SddApplication_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends SddApplication_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(14).put(LazyClassKeyProvider.com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel, AuthViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel, ChatDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel, FollowersViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_home_viewmodel_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel, InboxViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel, KycViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel, NotificationsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel, OrderViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel, PostProductViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_viewmodel_ProductViewModel, ProductViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_search_viewmodel_SearchViewModel, SearchViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel, SettingsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel, WishlistViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel = "com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel";

      static String com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel = "com.sdd.marketplace.feature.auth.viewmodel.AuthViewModel";

      static String com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel = "com.sdd.marketplace.feature.followers.viewmodel.FollowersViewModel";

      static String com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel = "com.sdd.marketplace.feature.settings.viewmodel.SettingsViewModel";

      static String com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel = "com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel";

      static String com_sdd_marketplace_feature_search_viewmodel_SearchViewModel = "com.sdd.marketplace.feature.search.viewmodel.SearchViewModel";

      static String com_sdd_marketplace_feature_product_viewmodel_ProductViewModel = "com.sdd.marketplace.feature.product.viewmodel.ProductViewModel";

      static String com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel = "com.sdd.marketplace.feature.product.ui.screens.WishlistViewModel";

      static String com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel = "com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel";

      static String com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel = "com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel";

      static String com_sdd_marketplace_feature_home_viewmodel_HomeViewModel = "com.sdd.marketplace.feature.home.viewmodel.HomeViewModel";

      static String com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel = "com.sdd.marketplace.feature.product.viewmodel.PostProductViewModel";

      static String com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel = "com.sdd.marketplace.feature.orders.viewmodel.OrderViewModel";

      static String com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel = "com.sdd.marketplace.feature.profile.viewmodel.ProfileViewModel";

      @KeepFieldType
      NotificationsViewModel com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel2;

      @KeepFieldType
      AuthViewModel com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel2;

      @KeepFieldType
      FollowersViewModel com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel2;

      @KeepFieldType
      SettingsViewModel com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel2;

      @KeepFieldType
      InboxViewModel com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel2;

      @KeepFieldType
      SearchViewModel com_sdd_marketplace_feature_search_viewmodel_SearchViewModel2;

      @KeepFieldType
      ProductViewModel com_sdd_marketplace_feature_product_viewmodel_ProductViewModel2;

      @KeepFieldType
      WishlistViewModel com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel2;

      @KeepFieldType
      KycViewModel com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel2;

      @KeepFieldType
      ChatDetailViewModel com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel2;

      @KeepFieldType
      HomeViewModel com_sdd_marketplace_feature_home_viewmodel_HomeViewModel2;

      @KeepFieldType
      PostProductViewModel com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel2;

      @KeepFieldType
      OrderViewModel com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel2;

      @KeepFieldType
      ProfileViewModel com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel2;
    }
  }

  private static final class ViewModelCImpl extends SddApplication_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AuthViewModel> authViewModelProvider;

    private Provider<ChatDetailViewModel> chatDetailViewModelProvider;

    private Provider<FollowersViewModel> followersViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<InboxViewModel> inboxViewModelProvider;

    private Provider<KycViewModel> kycViewModelProvider;

    private Provider<NotificationsViewModel> notificationsViewModelProvider;

    private Provider<OrderViewModel> orderViewModelProvider;

    private Provider<PostProductViewModel> postProductViewModelProvider;

    private Provider<ProductViewModel> productViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<SearchViewModel> searchViewModelProvider;

    private Provider<SettingsViewModel> settingsViewModelProvider;

    private Provider<WishlistViewModel> wishlistViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.savedStateHandle = savedStateHandleParam;
      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.authViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.chatDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.followersViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.inboxViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.kycViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.notificationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.orderViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.postProductViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
      this.productViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 9);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 10);
      this.searchViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 11);
      this.settingsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 12);
      this.wishlistViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 13);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(14).put(LazyClassKeyProvider.com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel, ((Provider) authViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel, ((Provider) chatDetailViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel, ((Provider) followersViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_home_viewmodel_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel, ((Provider) inboxViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel, ((Provider) kycViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel, ((Provider) notificationsViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel, ((Provider) orderViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel, ((Provider) postProductViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_viewmodel_ProductViewModel, ((Provider) productViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_search_viewmodel_SearchViewModel, ((Provider) searchViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel, ((Provider) settingsViewModelProvider)).put(LazyClassKeyProvider.com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel, ((Provider) wishlistViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel = "com.sdd.marketplace.feature.orders.viewmodel.OrderViewModel";

      static String com_sdd_marketplace_feature_product_viewmodel_ProductViewModel = "com.sdd.marketplace.feature.product.viewmodel.ProductViewModel";

      static String com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel = "com.sdd.marketplace.feature.settings.viewmodel.SettingsViewModel";

      static String com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel = "com.sdd.marketplace.feature.auth.viewmodel.AuthViewModel";

      static String com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel = "com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel";

      static String com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel = "com.sdd.marketplace.feature.product.ui.screens.WishlistViewModel";

      static String com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel = "com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel";

      static String com_sdd_marketplace_feature_home_viewmodel_HomeViewModel = "com.sdd.marketplace.feature.home.viewmodel.HomeViewModel";

      static String com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel = "com.sdd.marketplace.feature.profile.viewmodel.ProfileViewModel";

      static String com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel = "com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel";

      static String com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel = "com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel";

      static String com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel = "com.sdd.marketplace.feature.product.viewmodel.PostProductViewModel";

      static String com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel = "com.sdd.marketplace.feature.followers.viewmodel.FollowersViewModel";

      static String com_sdd_marketplace_feature_search_viewmodel_SearchViewModel = "com.sdd.marketplace.feature.search.viewmodel.SearchViewModel";

      @KeepFieldType
      OrderViewModel com_sdd_marketplace_feature_orders_viewmodel_OrderViewModel2;

      @KeepFieldType
      ProductViewModel com_sdd_marketplace_feature_product_viewmodel_ProductViewModel2;

      @KeepFieldType
      SettingsViewModel com_sdd_marketplace_feature_settings_viewmodel_SettingsViewModel2;

      @KeepFieldType
      AuthViewModel com_sdd_marketplace_feature_auth_viewmodel_AuthViewModel2;

      @KeepFieldType
      NotificationsViewModel com_sdd_marketplace_feature_notifications_ui_NotificationsViewModel2;

      @KeepFieldType
      WishlistViewModel com_sdd_marketplace_feature_product_ui_screens_WishlistViewModel2;

      @KeepFieldType
      InboxViewModel com_sdd_marketplace_feature_chat_viewmodel_InboxViewModel2;

      @KeepFieldType
      HomeViewModel com_sdd_marketplace_feature_home_viewmodel_HomeViewModel2;

      @KeepFieldType
      ProfileViewModel com_sdd_marketplace_feature_profile_viewmodel_ProfileViewModel2;

      @KeepFieldType
      KycViewModel com_sdd_marketplace_feature_kyc_viewmodel_KycViewModel2;

      @KeepFieldType
      ChatDetailViewModel com_sdd_marketplace_feature_chat_viewmodel_ChatDetailViewModel2;

      @KeepFieldType
      PostProductViewModel com_sdd_marketplace_feature_product_viewmodel_PostProductViewModel2;

      @KeepFieldType
      FollowersViewModel com_sdd_marketplace_feature_followers_viewmodel_FollowersViewModel2;

      @KeepFieldType
      SearchViewModel com_sdd_marketplace_feature_search_viewmodel_SearchViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.sdd.marketplace.feature.auth.viewmodel.AuthViewModel 
          return (T) new AuthViewModel(singletonCImpl.authRepositoryImplProvider.get());

          case 1: // com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel 
          return (T) new ChatDetailViewModel(singletonCImpl.chatRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.blockRepositoryImplProvider.get(), viewModelCImpl.savedStateHandle);

          case 2: // com.sdd.marketplace.feature.followers.viewmodel.FollowersViewModel 
          return (T) new FollowersViewModel(singletonCImpl.userRepositoryImplProvider.get(), viewModelCImpl.savedStateHandle);

          case 3: // com.sdd.marketplace.feature.home.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.favoriteRepositoryImplProvider.get(), singletonCImpl.notificationRepositoryImplProvider.get());

          case 4: // com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel 
          return (T) new InboxViewModel(singletonCImpl.chatRepositoryImplProvider.get(), singletonCImpl.blockRepositoryImplProvider.get());

          case 5: // com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel 
          return (T) new KycViewModel(singletonCImpl.kycRepositoryImplProvider.get());

          case 6: // com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel 
          return (T) new NotificationsViewModel(singletonCImpl.notificationRepositoryImplProvider.get());

          case 7: // com.sdd.marketplace.feature.orders.viewmodel.OrderViewModel 
          return (T) new OrderViewModel(singletonCImpl.orderRepositoryImplProvider.get(), viewModelCImpl.savedStateHandle);

          case 8: // com.sdd.marketplace.feature.product.viewmodel.PostProductViewModel 
          return (T) new PostProductViewModel(singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 9: // com.sdd.marketplace.feature.product.viewmodel.ProductViewModel 
          return (T) new ProductViewModel(singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.favoriteRepositoryImplProvider.get(), singletonCImpl.reviewRepositoryImplProvider.get(), singletonCImpl.userRepositoryImplProvider.get(), singletonCImpl.chatRepositoryImplProvider.get(), singletonCImpl.blockRepositoryImplProvider.get(), viewModelCImpl.savedStateHandle);

          case 10: // com.sdd.marketplace.feature.profile.viewmodel.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.userRepositoryImplProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.chatRepositoryImplProvider.get(), viewModelCImpl.savedStateHandle);

          case 11: // com.sdd.marketplace.feature.search.viewmodel.SearchViewModel 
          return (T) new SearchViewModel(singletonCImpl.searchRepositoryImplProvider.get());

          case 12: // com.sdd.marketplace.feature.settings.viewmodel.SettingsViewModel 
          return (T) new SettingsViewModel(singletonCImpl.authRepositoryImplProvider.get(), singletonCImpl.blockRepositoryImplProvider.get());

          case 13: // com.sdd.marketplace.feature.product.ui.screens.WishlistViewModel 
          return (T) new WishlistViewModel(singletonCImpl.favoriteRepositoryImplProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SddApplication_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends SddApplication_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends SddApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<SupabaseClient> provideSupabaseClientProvider;

    private Provider<Postgrest> provideSupabasePostgrestProvider;

    private Provider<Storage> provideSupabaseStorageProvider;

    private Provider<SddDatabase> provideSddDatabaseProvider;

    private Provider<ProductRepositoryImpl> productRepositoryImplProvider;

    private Provider<Auth> provideSupabaseAuthProvider;

    private Provider<AuthRepositoryImpl> authRepositoryImplProvider;

    private Provider<UserRepositoryImpl> userRepositoryImplProvider;

    private Provider<SyncWorker_AssistedFactory> syncWorker_AssistedFactoryProvider;

    private Provider<Realtime> provideSupabaseRealtimeProvider;

    private Provider<ChatRepositoryImpl> chatRepositoryImplProvider;

    private Provider<Functions> provideSupabaseFunctionsProvider;

    private Provider<BlockRepositoryImpl> blockRepositoryImplProvider;

    private Provider<FavoriteRepositoryImpl> favoriteRepositoryImplProvider;

    private Provider<NotificationRepositoryImpl> notificationRepositoryImplProvider;

    private Provider<KycRepositoryImpl> kycRepositoryImplProvider;

    private Provider<OrderRepositoryImpl> orderRepositoryImplProvider;

    private Provider<ReviewRepositoryImpl> reviewRepositoryImplProvider;

    private Provider<SearchRepositoryImpl> searchRepositoryImplProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private ProductDao productDao() {
      return DatabaseModule_ProvideProductDaoFactory.provideProductDao(provideSddDatabaseProvider.get());
    }

    private UserDao userDao() {
      return DatabaseModule_ProvideUserDaoFactory.provideUserDao(provideSddDatabaseProvider.get());
    }

    private Map<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>> mapOfStringAndProviderOfWorkerAssistedFactoryOf(
        ) {
      return Collections.<String, javax.inject.Provider<WorkerAssistedFactory<? extends ListenableWorker>>>singletonMap("com.sdd.marketplace.core.worker.SyncWorker", ((Provider) syncWorker_AssistedFactoryProvider));
    }

    private HiltWorkerFactory hiltWorkerFactory() {
      return WorkerFactoryModule_ProvideFactoryFactory.provideFactory(mapOfStringAndProviderOfWorkerAssistedFactoryOf());
    }

    private ChatDao chatDao() {
      return DatabaseModule_ProvideChatDaoFactory.provideChatDao(provideSddDatabaseProvider.get());
    }

    private MessageDao messageDao() {
      return DatabaseModule_ProvideMessageDaoFactory.provideMessageDao(provideSddDatabaseProvider.get());
    }

    private FavoriteDao favoriteDao() {
      return DatabaseModule_ProvideFavoriteDaoFactory.provideFavoriteDao(provideSddDatabaseProvider.get());
    }

    private NotificationDao notificationDao() {
      return DatabaseModule_ProvideNotificationDaoFactory.provideNotificationDao(provideSddDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideSupabaseClientProvider = DoubleCheck.provider(new SwitchingProvider<SupabaseClient>(singletonCImpl, 3));
      this.provideSupabasePostgrestProvider = DoubleCheck.provider(new SwitchingProvider<Postgrest>(singletonCImpl, 2));
      this.provideSupabaseStorageProvider = DoubleCheck.provider(new SwitchingProvider<Storage>(singletonCImpl, 4));
      this.provideSddDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<SddDatabase>(singletonCImpl, 5));
      this.productRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ProductRepositoryImpl>(singletonCImpl, 1));
      this.provideSupabaseAuthProvider = DoubleCheck.provider(new SwitchingProvider<Auth>(singletonCImpl, 7));
      this.authRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepositoryImpl>(singletonCImpl, 8));
      this.userRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<UserRepositoryImpl>(singletonCImpl, 6));
      this.syncWorker_AssistedFactoryProvider = SingleCheck.provider(new SwitchingProvider<SyncWorker_AssistedFactory>(singletonCImpl, 0));
      this.provideSupabaseRealtimeProvider = DoubleCheck.provider(new SwitchingProvider<Realtime>(singletonCImpl, 10));
      this.chatRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ChatRepositoryImpl>(singletonCImpl, 9));
      this.provideSupabaseFunctionsProvider = DoubleCheck.provider(new SwitchingProvider<Functions>(singletonCImpl, 12));
      this.blockRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<BlockRepositoryImpl>(singletonCImpl, 11));
      this.favoriteRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<FavoriteRepositoryImpl>(singletonCImpl, 13));
      this.notificationRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<NotificationRepositoryImpl>(singletonCImpl, 14));
      this.kycRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<KycRepositoryImpl>(singletonCImpl, 15));
      this.orderRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<OrderRepositoryImpl>(singletonCImpl, 16));
      this.reviewRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<ReviewRepositoryImpl>(singletonCImpl, 17));
      this.searchRepositoryImplProvider = DoubleCheck.provider(new SwitchingProvider<SearchRepositoryImpl>(singletonCImpl, 18));
    }

    @Override
    public void injectSddApplication(SddApplication sddApplication) {
      injectSddApplication2(sddApplication);
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    @CanIgnoreReturnValue
    private SddApplication injectSddApplication2(SddApplication instance) {
      SddApplication_MembersInjector.injectWorkerFactory(instance, hiltWorkerFactory());
      return instance;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.sdd.marketplace.core.worker.SyncWorker_AssistedFactory 
          return (T) new SyncWorker_AssistedFactory() {
            @Override
            public SyncWorker create(Context context, WorkerParameters workerParams) {
              return new SyncWorker(context, workerParams, singletonCImpl.productRepositoryImplProvider.get(), singletonCImpl.userRepositoryImplProvider.get());
            }
          };

          case 1: // com.sdd.marketplace.data.repository.ProductRepositoryImpl 
          return (T) new ProductRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseStorageProvider.get(), singletonCImpl.productDao());

          case 2: // io.github.jan.supabase.postgrest.Postgrest 
          return (T) SupabaseModule_ProvideSupabasePostgrestFactory.provideSupabasePostgrest(singletonCImpl.provideSupabaseClientProvider.get());

          case 3: // io.github.jan.supabase.SupabaseClient 
          return (T) SupabaseModule_ProvideSupabaseClientFactory.provideSupabaseClient();

          case 4: // io.github.jan.supabase.storage.Storage 
          return (T) SupabaseModule_ProvideSupabaseStorageFactory.provideSupabaseStorage(singletonCImpl.provideSupabaseClientProvider.get());

          case 5: // com.sdd.marketplace.data.local.SddDatabase 
          return (T) DatabaseModule_ProvideSddDatabaseFactory.provideSddDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 6: // com.sdd.marketplace.data.repository.UserRepositoryImpl 
          return (T) new UserRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseStorageProvider.get(), singletonCImpl.userDao(), singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.authRepositoryImplProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 7: // io.github.jan.supabase.auth.Auth 
          return (T) SupabaseModule_ProvideSupabaseAuthFactory.provideSupabaseAuth(singletonCImpl.provideSupabaseClientProvider.get());

          case 8: // com.sdd.marketplace.data.repository.AuthRepositoryImpl 
          return (T) new AuthRepositoryImpl(singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.userDao());

          case 9: // com.sdd.marketplace.data.repository.ChatRepositoryImpl 
          return (T) new ChatRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseRealtimeProvider.get(), singletonCImpl.provideSupabaseStorageProvider.get(), singletonCImpl.chatDao(), singletonCImpl.messageDao(), singletonCImpl.authRepositoryImplProvider.get());

          case 10: // io.github.jan.supabase.realtime.Realtime 
          return (T) SupabaseModule_ProvideSupabaseRealtimeFactory.provideSupabaseRealtime(singletonCImpl.provideSupabaseClientProvider.get());

          case 11: // com.sdd.marketplace.data.repository.BlockRepositoryImpl 
          return (T) new BlockRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.provideSupabaseFunctionsProvider.get());

          case 12: // io.github.jan.supabase.functions.Functions 
          return (T) SupabaseModule_ProvideSupabaseFunctionsFactory.provideSupabaseFunctions(singletonCImpl.provideSupabaseClientProvider.get());

          case 13: // com.sdd.marketplace.data.repository.FavoriteRepositoryImpl 
          return (T) new FavoriteRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.favoriteDao(), singletonCImpl.productDao(), singletonCImpl.authRepositoryImplProvider.get());

          case 14: // com.sdd.marketplace.data.repository.NotificationRepositoryImpl 
          return (T) new NotificationRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.notificationDao(), singletonCImpl.authRepositoryImplProvider.get());

          case 15: // com.sdd.marketplace.data.repository.KycRepositoryImpl 
          return (T) new KycRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.provideSupabaseStorageProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 16: // com.sdd.marketplace.data.repository.OrderRepositoryImpl 
          return (T) new OrderRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.provideSupabaseFunctionsProvider.get());

          case 17: // com.sdd.marketplace.data.repository.ReviewRepositoryImpl 
          return (T) new ReviewRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), singletonCImpl.provideSupabaseAuthProvider.get(), singletonCImpl.authRepositoryImplProvider.get());

          case 18: // com.sdd.marketplace.data.repository.SearchRepositoryImpl 
          return (T) new SearchRepositoryImpl(singletonCImpl.provideSupabasePostgrestProvider.get(), ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
