package com.fittrack.app.di;

import com.fittrack.app.data.dao.ExerciseDao;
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
public final class DatabaseModule_ProvideExerciseDaoFactory implements Factory<ExerciseDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideExerciseDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ExerciseDao get() {
    return provideExerciseDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideExerciseDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideExerciseDaoFactory(dbProvider);
  }

  public static ExerciseDao provideExerciseDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideExerciseDao(db));
  }
}
