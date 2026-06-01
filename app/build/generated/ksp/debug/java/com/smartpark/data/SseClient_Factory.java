package com.smartpark.data;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;
import kotlinx.serialization.json.Json;
import okhttp3.OkHttpClient;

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
public final class SseClient_Factory implements Factory<SseClient> {
  private final Provider<OkHttpClient> okHttpClientProvider;

  private final Provider<TokenStore> tokenStoreProvider;

  private final Provider<Json> jsonProvider;

  public SseClient_Factory(Provider<OkHttpClient> okHttpClientProvider,
      Provider<TokenStore> tokenStoreProvider, Provider<Json> jsonProvider) {
    this.okHttpClientProvider = okHttpClientProvider;
    this.tokenStoreProvider = tokenStoreProvider;
    this.jsonProvider = jsonProvider;
  }

  @Override
  public SseClient get() {
    return newInstance(okHttpClientProvider.get(), tokenStoreProvider.get(), jsonProvider.get());
  }

  public static SseClient_Factory create(Provider<OkHttpClient> okHttpClientProvider,
      Provider<TokenStore> tokenStoreProvider, Provider<Json> jsonProvider) {
    return new SseClient_Factory(okHttpClientProvider, tokenStoreProvider, jsonProvider);
  }

  public static SseClient newInstance(OkHttpClient okHttpClient, TokenStore tokenStore, Json json) {
    return new SseClient(okHttpClient, tokenStore, json);
  }
}
