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
public final class LotsListViewModel_Factory implements Factory<LotsListViewModel> {
  private final Provider<ParkingRepository> repositoryProvider;

  public LotsListViewModel_Factory(Provider<ParkingRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public LotsListViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static LotsListViewModel_Factory create(Provider<ParkingRepository> repositoryProvider) {
    return new LotsListViewModel_Factory(repositoryProvider);
  }

  public static LotsListViewModel newInstance(ParkingRepository repository) {
    return new LotsListViewModel(repository);
  }
}
