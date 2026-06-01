package com.smartpark.ui.client;

import androidx.lifecycle.SavedStateHandle;
import com.smartpark.data.ParkingRepository;
import com.smartpark.data.SseClient;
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
public final class LotDetailViewModel_Factory implements Factory<LotDetailViewModel> {
  private final Provider<SavedStateHandle> savedStateHandleProvider;

  private final Provider<ParkingRepository> repositoryProvider;

  private final Provider<SseClient> sseClientProvider;

  public LotDetailViewModel_Factory(Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ParkingRepository> repositoryProvider, Provider<SseClient> sseClientProvider) {
    this.savedStateHandleProvider = savedStateHandleProvider;
    this.repositoryProvider = repositoryProvider;
    this.sseClientProvider = sseClientProvider;
  }

  @Override
  public LotDetailViewModel get() {
    return newInstance(savedStateHandleProvider.get(), repositoryProvider.get(), sseClientProvider.get());
  }

  public static LotDetailViewModel_Factory create(
      Provider<SavedStateHandle> savedStateHandleProvider,
      Provider<ParkingRepository> repositoryProvider, Provider<SseClient> sseClientProvider) {
    return new LotDetailViewModel_Factory(savedStateHandleProvider, repositoryProvider, sseClientProvider);
  }

  public static LotDetailViewModel newInstance(SavedStateHandle savedStateHandle,
      ParkingRepository repository, SseClient sseClient) {
    return new LotDetailViewModel(savedStateHandle, repository, sseClient);
  }
}
