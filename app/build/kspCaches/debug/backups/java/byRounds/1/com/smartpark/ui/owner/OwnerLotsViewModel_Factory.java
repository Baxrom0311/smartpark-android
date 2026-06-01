package com.smartpark.ui.owner;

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
public final class OwnerLotsViewModel_Factory implements Factory<OwnerLotsViewModel> {
  private final Provider<ParkingRepository> repositoryProvider;

  public OwnerLotsViewModel_Factory(Provider<ParkingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public OwnerLotsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static OwnerLotsViewModel_Factory create(Provider<ParkingRepository> repositoryProvider) {
    return new OwnerLotsViewModel_Factory(repositoryProvider);
  }

  public static OwnerLotsViewModel newInstance(ParkingRepository repository) {
    return new OwnerLotsViewModel(repository);
  }
}
