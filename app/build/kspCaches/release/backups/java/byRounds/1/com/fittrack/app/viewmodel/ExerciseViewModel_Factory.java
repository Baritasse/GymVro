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
public final class ExerciseViewModel_Factory implements Factory<ExerciseViewModel> {
  private final Provider<FitTrackRepository> repoProvider;

  public ExerciseViewModel_Factory(Provider<FitTrackRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public ExerciseViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static ExerciseViewModel_Factory create(Provider<FitTrackRepository> repoProvider) {
    return new ExerciseViewModel_Factory(repoProvider);
  }

  public static ExerciseViewModel newInstance(FitTrackRepository repo) {
    return new ExerciseViewModel(repo);
  }
}
