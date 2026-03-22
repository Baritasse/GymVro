package com.fittrack.app.di;

import com.fittrack.app.data.dao.ExerciseSetDao;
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
public final class DatabaseModule_ProvideExerciseSetDaoFactory implements Factory<ExerciseSetDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideExerciseSetDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ExerciseSetDao get() {
    return provideExerciseSetDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideExerciseSetDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideExerciseSetDaoFactory(dbProvider);
  }

  public static ExerciseSetDao provideExerciseSetDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideExerciseSetDao(db));
  }
}
