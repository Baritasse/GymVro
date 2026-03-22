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
public final class ProgressViewModel_Factory implements Factory<ProgressViewModel> {
  private final Provider<FitTrackRepository> repoProvider;

  public ProgressViewModel_Factory(Provider<FitTrackRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public ProgressViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static ProgressViewModel_Factory create(Provider<FitTrackRepository> repoProvider) {
    return new ProgressViewModel_Factory(repoProvider);
  }

  public static ProgressViewModel newInstance(FitTrackRepository repo) {
    return new ProgressViewModel(repo);
  }
}
