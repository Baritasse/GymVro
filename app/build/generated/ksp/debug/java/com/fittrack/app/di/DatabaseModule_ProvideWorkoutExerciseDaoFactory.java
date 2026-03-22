package com.fittrack.app.di;

import com.fittrack.app.data.dao.WorkoutExerciseDao;
import com.fittrack.app.data.database.FitTrackDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideWorkoutExerciseDaoFactory implements Factory<WorkoutExerciseDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideWorkoutExerciseDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WorkoutExerciseDao get() {
    return provideWorkoutExerciseDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideWorkoutExerciseDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideWorkoutExerciseDaoFactory(dbProvider);
  }

  public static WorkoutExerciseDao provideWorkoutExerciseDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWorkoutExerciseDao(db));
  }
}
