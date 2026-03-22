package com.fittrack.app.di;

import com.fittrack.app.data.dao.WorkoutDao;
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
public final class DatabaseModule_ProvideWorkoutDaoFactory implements Factory<WorkoutDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideWorkoutDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WorkoutDao get() {
    return provideWorkoutDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideWorkoutDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideWorkoutDaoFactory(dbProvider);
  }

  public static WorkoutDao provideWorkoutDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWorkoutDao(db));
  }
}
