package com.smartpark.data;

import com.smartpark.data.api.SmartParkApi;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;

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
public final class AuthRepository_Factory implements Factory<AuthRepository> {
  private final Provider<SmartParkApi> apiProvider;

  private final Provider<TokenStore> tokenStoreProvider;

  private final Provider<Json> jsonProvider;

  public AuthRepository_Factory(Provider<SmartParkApi> apiProvider,
      Provider<TokenStore> tokenStoreProvider, Provider<Json> jsonProvider) {
    this.apiProvider = apiProvider;
    this.tokenStoreProvider = tokenStoreProvider;
    this.jsonProvider = jsonProvider;
  }

  @Override
  public AuthRepository get() {
    return newInstance(apiProvider.get(), tokenStoreProvider.get(), jsonProvider.get());
  }

  public static AuthRepository_Factory create(Provider<SmartParkApi> apiProvider,
      Provider<TokenStore> tokenStoreProvider, Provider<Json> jsonProvider) {
    return new AuthRepository_Factory(apiProvider, tokenStoreProvider, jsonProvider);
  }

  public static AuthRepository newInstance(SmartParkApi api, TokenStore tokenStore, Json json) {
    return new AuthRepository(api, tokenStore, json);
  }
}
