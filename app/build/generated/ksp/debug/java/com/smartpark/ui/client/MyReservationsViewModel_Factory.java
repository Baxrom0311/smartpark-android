package com.smartpark.ui.client;

import com.smartpark.data.ParkingRepository;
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
public final class MyReservationsViewModel_Factory implements Factory<MyReservationsViewModel> {
  private final Provider<ParkingRepository> repositoryProvider;

  public MyReservationsViewModel_Factory(Provider<ParkingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public MyReservationsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static MyReservationsViewModel_Factory create(
      Provider<ParkingRepository> repositoryProvider) {
    return new MyReservationsViewModel_Factory(repositoryProvider);
  }

  public static MyReservationsViewModel newInstance(ParkingRepository repository) {
    return new MyReservationsViewModel(repository);
  }
}
