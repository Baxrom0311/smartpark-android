package com.smartpark.data;

import com.smartpark.data.api.SmartParkApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class ParkingRepository_Factory implements Factory<ParkingRepository> {
  private final Provider<SmartParkApi> apiProvider;

  public ParkingRepository_Factory(Provider<SmartParkApi> apiProvider) {
    this.apiProvider = apiProvider;
  }

  @Override
  public ParkingRepository get() {
    return newInstance(apiProvider.get());
  }

  public static ParkingRepository_Factory create(Provider<SmartParkApi> apiProvider) {
    return new ParkingRepository_Factory(apiProvider);
  }

  public static ParkingRepository newInstance(SmartParkApi api) {
    return new ParkingRepository(api);
  }
}
