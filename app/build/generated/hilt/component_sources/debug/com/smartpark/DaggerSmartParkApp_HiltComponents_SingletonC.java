package com.smartpark;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.smartpark.data.AuthInterceptor;
import com.smartpark.data.AuthRepository;
import com.smartpark.data.ParkingRepository;
import com.smartpark.data.SseClient;
import com.smartpark.data.TokenStore;
import com.smartpark.data.api.SmartParkApi;
import com.smartpark.di.NetworkModule_ProvideApiFactory;
import com.smartpark.di.NetworkModule_ProvideJsonFactory;
import com.smartpark.di.NetworkModule_ProvideLoggingInterceptorFactory;
import com.smartpark.di.NetworkModule_ProvideOkHttpClientFactory;
import com.smartpark.di.NetworkModule_ProvideRetrofitFactory;
import com.smartpark.ui.auth.LoginViewModel;
import com.smartpark.ui.auth.LoginViewModel_HiltModules;
import com.smartpark.ui.auth.RegisterViewModel;
import com.smartpark.ui.auth.RegisterViewModel_HiltModules;
import com.smartpark.ui.client.LotDetailViewModel;
import com.smartpark.ui.client.LotDetailViewModel_HiltModules;
import com.smartpark.ui.client.LotsListViewModel;
import com.smartpark.ui.client.LotsListViewModel_HiltModules;
import com.smartpark.ui.client.MyReservationsViewModel;
import com.smartpark.ui.client.MyReservationsViewModel_HiltModules;
import com.smartpark.ui.client.ReservationDetailViewModel;
import com.smartpark.ui.client.ReservationDetailViewModel_HiltModules;
import com.smartpark.ui.home.SessionViewModel;
import com.smartpark.ui.home.SessionViewModel_HiltModules;
import com.smartpark.ui.owner.OwnerLotStatsViewModel;
import com.smartpark.ui.owner.OwnerLotStatsViewModel_HiltModules;
import com.smartpark.ui.owner.OwnerLotsViewModel;
import com.smartpark.ui.owner.OwnerLotsViewModel_HiltModules;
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
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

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
public final class DaggerSmartParkApp_HiltComponents_SingletonC {
  private DaggerSmartParkApp_HiltComponents_SingletonC() {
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

    public SmartParkApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements SmartParkApp_HiltComponents.ActivityRetainedC.Builder {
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
    public SmartParkApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements SmartParkApp_HiltComponents.ActivityC.Builder {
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
    public SmartParkApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements SmartParkApp_HiltComponents.FragmentC.Builder {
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
    public SmartParkApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements SmartParkApp_HiltComponents.ViewWithFragmentC.Builder {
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
    public SmartParkApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements SmartParkApp_HiltComponents.ViewC.Builder {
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
    public SmartParkApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements SmartParkApp_HiltComponents.ViewModelC.Builder {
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
    public SmartParkApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements SmartParkApp_HiltComponents.ServiceC.Builder {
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
    public SmartParkApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends SmartParkApp_HiltComponents.ViewWithFragmentC {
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

  private static final class FragmentCImpl extends SmartParkApp_HiltComponents.FragmentC {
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

  private static final class ViewCImpl extends SmartParkApp_HiltComponents.ViewC {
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

  private static final class ActivityCImpl extends SmartParkApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity arg0) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(9).put(LazyClassKeyProvider.com_smartpark_ui_auth_LoginViewModel, LoginViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_client_LotDetailViewModel, LotDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_client_LotsListViewModel, LotsListViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_client_MyReservationsViewModel, MyReservationsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_owner_OwnerLotStatsViewModel, OwnerLotStatsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_owner_OwnerLotsViewModel, OwnerLotsViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_auth_RegisterViewModel, RegisterViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_client_ReservationDetailViewModel, ReservationDetailViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_smartpark_ui_home_SessionViewModel, SessionViewModel_HiltModules.KeyModule.provide()).build());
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
      static String com_smartpark_ui_owner_OwnerLotStatsViewModel = "com.smartpark.ui.owner.OwnerLotStatsViewModel";

      static String com_smartpark_ui_auth_RegisterViewModel = "com.smartpark.ui.auth.RegisterViewModel";

      static String com_smartpark_ui_home_SessionViewModel = "com.smartpark.ui.home.SessionViewModel";

      static String com_smartpark_ui_client_MyReservationsViewModel = "com.smartpark.ui.client.MyReservationsViewModel";

      static String com_smartpark_ui_client_ReservationDetailViewModel = "com.smartpark.ui.client.ReservationDetailViewModel";

      static String com_smartpark_ui_auth_LoginViewModel = "com.smartpark.ui.auth.LoginViewModel";

      static String com_smartpark_ui_client_LotDetailViewModel = "com.smartpark.ui.client.LotDetailViewModel";

      static String com_smartpark_ui_client_LotsListViewModel = "com.smartpark.ui.client.LotsListViewModel";

      static String com_smartpark_ui_owner_OwnerLotsViewModel = "com.smartpark.ui.owner.OwnerLotsViewModel";

      @KeepFieldType
      OwnerLotStatsViewModel com_smartpark_ui_owner_OwnerLotStatsViewModel2;

      @KeepFieldType
      RegisterViewModel com_smartpark_ui_auth_RegisterViewModel2;

      @KeepFieldType
      SessionViewModel com_smartpark_ui_home_SessionViewModel2;

      @KeepFieldType
      MyReservationsViewModel com_smartpark_ui_client_MyReservationsViewModel2;

      @KeepFieldType
      ReservationDetailViewModel com_smartpark_ui_client_ReservationDetailViewModel2;

      @KeepFieldType
      LoginViewModel com_smartpark_ui_auth_LoginViewModel2;

      @KeepFieldType
      LotDetailViewModel com_smartpark_ui_client_LotDetailViewModel2;

      @KeepFieldType
      LotsListViewModel com_smartpark_ui_client_LotsListViewModel2;

      @KeepFieldType
      OwnerLotsViewModel com_smartpark_ui_owner_OwnerLotsViewModel2;
    }
  }

  private static final class ViewModelCImpl extends SmartParkApp_HiltComponents.ViewModelC {
    private final SavedStateHandle savedStateHandle;

    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<LoginViewModel> loginViewModelProvider;

    private Provider<LotDetailViewModel> lotDetailViewModelProvider;

    private Provider<LotsListViewModel> lotsListViewModelProvider;

    private Provider<MyReservationsViewModel> myReservationsViewModelProvider;

    private Provider<OwnerLotStatsViewModel> ownerLotStatsViewModelProvider;

    private Provider<OwnerLotsViewModel> ownerLotsViewModelProvider;

    private Provider<RegisterViewModel> registerViewModelProvider;

    private Provider<ReservationDetailViewModel> reservationDetailViewModelProvider;

    private Provider<SessionViewModel> sessionViewModelProvider;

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
      this.loginViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.lotDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.lotsListViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.myReservationsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.ownerLotStatsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
      this.ownerLotsViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 5);
      this.registerViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 6);
      this.reservationDetailViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 7);
      this.sessionViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 8);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(9).put(LazyClassKeyProvider.com_smartpark_ui_auth_LoginViewModel, ((Provider) loginViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_client_LotDetailViewModel, ((Provider) lotDetailViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_client_LotsListViewModel, ((Provider) lotsListViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_client_MyReservationsViewModel, ((Provider) myReservationsViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_owner_OwnerLotStatsViewModel, ((Provider) ownerLotStatsViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_owner_OwnerLotsViewModel, ((Provider) ownerLotsViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_auth_RegisterViewModel, ((Provider) registerViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_client_ReservationDetailViewModel, ((Provider) reservationDetailViewModelProvider)).put(LazyClassKeyProvider.com_smartpark_ui_home_SessionViewModel, ((Provider) sessionViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_smartpark_ui_auth_RegisterViewModel = "com.smartpark.ui.auth.RegisterViewModel";

      static String com_smartpark_ui_client_LotsListViewModel = "com.smartpark.ui.client.LotsListViewModel";

      static String com_smartpark_ui_owner_OwnerLotsViewModel = "com.smartpark.ui.owner.OwnerLotsViewModel";

      static String com_smartpark_ui_client_LotDetailViewModel = "com.smartpark.ui.client.LotDetailViewModel";

      static String com_smartpark_ui_client_MyReservationsViewModel = "com.smartpark.ui.client.MyReservationsViewModel";

      static String com_smartpark_ui_auth_LoginViewModel = "com.smartpark.ui.auth.LoginViewModel";

      static String com_smartpark_ui_owner_OwnerLotStatsViewModel = "com.smartpark.ui.owner.OwnerLotStatsViewModel";

      static String com_smartpark_ui_home_SessionViewModel = "com.smartpark.ui.home.SessionViewModel";

      static String com_smartpark_ui_client_ReservationDetailViewModel = "com.smartpark.ui.client.ReservationDetailViewModel";

      @KeepFieldType
      RegisterViewModel com_smartpark_ui_auth_RegisterViewModel2;

      @KeepFieldType
      LotsListViewModel com_smartpark_ui_client_LotsListViewModel2;

      @KeepFieldType
      OwnerLotsViewModel com_smartpark_ui_owner_OwnerLotsViewModel2;

      @KeepFieldType
      LotDetailViewModel com_smartpark_ui_client_LotDetailViewModel2;

      @KeepFieldType
      MyReservationsViewModel com_smartpark_ui_client_MyReservationsViewModel2;

      @KeepFieldType
      LoginViewModel com_smartpark_ui_auth_LoginViewModel2;

      @KeepFieldType
      OwnerLotStatsViewModel com_smartpark_ui_owner_OwnerLotStatsViewModel2;

      @KeepFieldType
      SessionViewModel com_smartpark_ui_home_SessionViewModel2;

      @KeepFieldType
      ReservationDetailViewModel com_smartpark_ui_client_ReservationDetailViewModel2;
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
          case 0: // com.smartpark.ui.auth.LoginViewModel 
          return (T) new LoginViewModel(singletonCImpl.authRepositoryProvider.get());

          case 1: // com.smartpark.ui.client.LotDetailViewModel 
          return (T) new LotDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.parkingRepositoryProvider.get(), singletonCImpl.sseClientProvider.get());

          case 2: // com.smartpark.ui.client.LotsListViewModel 
          return (T) new LotsListViewModel(singletonCImpl.parkingRepositoryProvider.get());

          case 3: // com.smartpark.ui.client.MyReservationsViewModel 
          return (T) new MyReservationsViewModel(singletonCImpl.parkingRepositoryProvider.get());

          case 4: // com.smartpark.ui.owner.OwnerLotStatsViewModel 
          return (T) new OwnerLotStatsViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.parkingRepositoryProvider.get());

          case 5: // com.smartpark.ui.owner.OwnerLotsViewModel 
          return (T) new OwnerLotsViewModel(singletonCImpl.parkingRepositoryProvider.get());

          case 6: // com.smartpark.ui.auth.RegisterViewModel 
          return (T) new RegisterViewModel(singletonCImpl.authRepositoryProvider.get());

          case 7: // com.smartpark.ui.client.ReservationDetailViewModel 
          return (T) new ReservationDetailViewModel(viewModelCImpl.savedStateHandle, singletonCImpl.parkingRepositoryProvider.get());

          case 8: // com.smartpark.ui.home.SessionViewModel 
          return (T) new SessionViewModel(singletonCImpl.authRepositoryProvider.get(), singletonCImpl.tokenStoreProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends SmartParkApp_HiltComponents.ActivityRetainedC {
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

  private static final class ServiceCImpl extends SmartParkApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends SmartParkApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<TokenStore> tokenStoreProvider;

    private Provider<HttpLoggingInterceptor> provideLoggingInterceptorProvider;

    private Provider<OkHttpClient> provideOkHttpClientProvider;

    private Provider<Json> provideJsonProvider;

    private Provider<Retrofit> provideRetrofitProvider;

    private Provider<SmartParkApi> provideApiProvider;

    private Provider<AuthRepository> authRepositoryProvider;

    private Provider<ParkingRepository> parkingRepositoryProvider;

    private Provider<SseClient> sseClientProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private AuthInterceptor authInterceptor() {
      return new AuthInterceptor(tokenStoreProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.tokenStoreProvider = DoubleCheck.provider(new SwitchingProvider<TokenStore>(singletonCImpl, 4));
      this.provideLoggingInterceptorProvider = DoubleCheck.provider(new SwitchingProvider<HttpLoggingInterceptor>(singletonCImpl, 5));
      this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider<OkHttpClient>(singletonCImpl, 3));
      this.provideJsonProvider = DoubleCheck.provider(new SwitchingProvider<Json>(singletonCImpl, 6));
      this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider<Retrofit>(singletonCImpl, 2));
      this.provideApiProvider = DoubleCheck.provider(new SwitchingProvider<SmartParkApi>(singletonCImpl, 1));
      this.authRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AuthRepository>(singletonCImpl, 0));
      this.parkingRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<ParkingRepository>(singletonCImpl, 7));
      this.sseClientProvider = DoubleCheck.provider(new SwitchingProvider<SseClient>(singletonCImpl, 8));
    }

    @Override
    public void injectSmartParkApp(SmartParkApp arg0) {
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
          case 0: // com.smartpark.data.AuthRepository 
          return (T) new AuthRepository(singletonCImpl.provideApiProvider.get(), singletonCImpl.tokenStoreProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 1: // com.smartpark.data.api.SmartParkApi 
          return (T) NetworkModule_ProvideApiFactory.provideApi(singletonCImpl.provideRetrofitProvider.get());

          case 2: // retrofit2.Retrofit 
          return (T) NetworkModule_ProvideRetrofitFactory.provideRetrofit(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.provideJsonProvider.get());

          case 3: // okhttp3.OkHttpClient 
          return (T) NetworkModule_ProvideOkHttpClientFactory.provideOkHttpClient(singletonCImpl.authInterceptor(), singletonCImpl.provideLoggingInterceptorProvider.get());

          case 4: // com.smartpark.data.TokenStore 
          return (T) new TokenStore(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 5: // okhttp3.logging.HttpLoggingInterceptor 
          return (T) NetworkModule_ProvideLoggingInterceptorFactory.provideLoggingInterceptor();

          case 6: // kotlinx.serialization.json.Json 
          return (T) NetworkModule_ProvideJsonFactory.provideJson();

          case 7: // com.smartpark.data.ParkingRepository 
          return (T) new ParkingRepository(singletonCImpl.provideApiProvider.get());

          case 8: // com.smartpark.data.SseClient 
          return (T) new SseClient(singletonCImpl.provideOkHttpClientProvider.get(), singletonCImpl.tokenStoreProvider.get(), singletonCImpl.provideJsonProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
