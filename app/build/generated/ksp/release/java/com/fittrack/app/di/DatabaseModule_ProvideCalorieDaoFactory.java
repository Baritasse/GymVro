package com.fittrack.app.di;

import com.fittrack.app.data.dao.CalorieDao;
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
public final class DatabaseModule_ProvideCalorieDaoFactory implements Factory<CalorieDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideCalorieDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public CalorieDao get() {
    return provideCalorieDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideCalorieDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideCalorieDaoFactory(dbProvider);
  }

  public static CalorieDao provideCalorieDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCalorieDao(db));
  }
}
