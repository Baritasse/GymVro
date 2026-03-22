package com.fittrack.app.viewmodel;

import com.fittrack.app.data.repository.FitTrackRepository;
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
    "cast"
})
public final class UserViewModel_Factory implements Factory<UserViewModel> {
  private final Provider<FitTrackRepository> repoProvider;

  public UserViewModel_Factory(Provider<FitTrackRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public UserViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static UserViewModel_Factory create(Provider<FitTrackRepository> repoProvider) {
    return new UserViewModel_Factory(repoProvider);
  }

  public static UserViewModel newInstance(FitTrackRepository repo) {
    return new UserViewModel(repo);
  }
}
