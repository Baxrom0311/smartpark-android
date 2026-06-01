package com.smartpark.ui.home;

import com.smartpark.data.AuthRepository;
import com.smartpark.data.TokenStore;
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
public final class SessionViewModel_Factory implements Factory<SessionViewModel> {
  private final Provider<AuthRepository> authRepositoryProvider;

  private final Provider<TokenStore> tokenStoreProvider;

  public SessionViewModel_Factory(Provider<AuthRepository> authRepositoryProvider,
      Provider<TokenStore> tokenStoreProvider) {
    this.authRepositoryProvider = authRepositoryProvider;
    this.tokenStoreProvider = tokenStoreProvider;
  }

  @Override
  public SessionViewModel get() {
    return newInstance(authRepositoryProvider.get(), tokenStoreProvider.get());
  }

  public static SessionViewModel_Factory create(Provider<AuthRepository> authRepositoryProvider,
      Provider<TokenStore> tokenStoreProvider) {
    return new SessionViewModel_Factory(authRepositoryProvider, tokenStoreProvider);
  }

  public static SessionViewModel newInstance(AuthRepository authRepository, TokenStore tokenStore) {
    return new SessionViewModel(authRepository, tokenStore);
  }
}
