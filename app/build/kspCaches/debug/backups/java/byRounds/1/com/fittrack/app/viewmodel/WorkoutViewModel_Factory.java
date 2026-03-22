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
public final class WorkoutViewModel_Factory implements Factory<WorkoutViewModel> {
  private final Provider<FitTrackRepository> repoProvider;

  public WorkoutViewModel_Factory(Provider<FitTrackRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public WorkoutViewModel get() {
    return newInstance(repoProvider.get());
  }

  public static WorkoutViewModel_Factory create(Provider<FitTrackRepository> repoProvider) {
    return new WorkoutViewModel_Factory(repoProvider);
  }

  public static WorkoutViewModel newInstance(FitTrackRepository repo) {
    return new WorkoutViewModel(repo);
  }
}
