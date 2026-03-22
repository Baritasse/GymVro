package com.fittrack.app.di;

import com.fittrack.app.data.dao.WaterDao;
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
public final class DatabaseModule_ProvideWaterDaoFactory implements Factory<WaterDao> {
  private final Provider<FitTrackDatabase> dbProvider;

  public DatabaseModule_ProvideWaterDaoFactory(Provider<FitTrackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public WaterDao get() {
    return provideWaterDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideWaterDaoFactory create(
      Provider<FitTrackDatabase> dbProvider) {
    return new DatabaseModule_ProvideWaterDaoFactory(dbProvider);
  }

  public static WaterDao provideWaterDao(FitTrackDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideWaterDao(db));
  }
}
