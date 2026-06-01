package com.smartpark.ui.owner;

import androidx.lifecycle.SavedStateHandle;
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
public final class OwnerLotStatsViewModel_Factory implements Factory<OwnerLotStatsViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ParkingRepository> repositoryProvider;

  public OwnerLotStatsViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ParkingRepository> repositoryProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public OwnerLotStatsViewModel get() {
    return newInstance(savedStateHandleProvider.get(), repositoryProvider.get());
  }

  public static OwnerLotStatsViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ParkingRepository> repositoryProvider) {
    return new OwnerLotStatsViewModel_Factory(savedStateHandleProvider, repositoryProvider);
  }

  public static OwnerLotStatsViewModel newInstance(SavedStateHandle savedStateHandle,
      ParkingRepository repository) {
    return new OwnerLotStatsViewModel(savedStateHandle, repository);
  }
}
