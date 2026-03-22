package com.fittrack.app.di;

import com.fittrack.app.data.dao.BodyWeightDao;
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
public final class DatabaseModule_ProvideBodyWeightDaoFactory implements Factory<BodyWeightDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideBodyWeightDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public BodyWeightDao get() {
    return provideBodyWeightDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideBodyWeightDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideBodyWeightDaoFactory(dbProvider);
  }

  public static BodyWeightDao provideBodyWeightDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideBodyWeightDao(db));
  }
}
