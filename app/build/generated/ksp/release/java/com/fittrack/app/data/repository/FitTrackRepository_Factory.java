package com.fittrack.app.data.repository;

import com.fittrack.app.data.dao.BodyWeightDao;
import com.fittrack.app.data.dao.CalorieDao;
import com.fittrack.app.data.dao.ExerciseDao;
import com.fittrack.app.data.dao.ExerciseSetDao;
import com.fittrack.app.data.dao.UserDao;
import com.fittrack.app.data.dao.WaterDao;
import com.fittrack.app.data.dao.WorkoutDao;
import com.fittrack.app.data.dao.WorkoutExerciseDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class FitTrackRepository_Factory implements Factory<FitTrackRepository> {
  private final Provider<UserDao> userDaoProvider;

  private final Provider<ExerciseDao> exerciseDaoProvider;

  private final Provider<WorkoutDao> workoutDaoProvider;

  private final Provider<WorkoutExerciseDao> workoutExerciseDaoProvider;

  private final Provider<ExerciseSetDao> exerciseSetDaoProvider;

  private final Provider<BodyWeightDao> bodyWeightDaoProvider;

  private final Provider<WaterDao> waterDaoProvider;

  private final Provider<CalorieDao> calorieDaoProvider;

  public FitTrackRepository_Factory(Provider<UserDao> userDaoProvider,
      Provider<ExerciseDao> exerciseDaoProvider, Provider<WorkoutDao> workoutDaoProvider,
      Provider<WorkoutExerciseDao> workoutExerciseDaoProvider,
      Provider<ExerciseSetDao> exerciseSetDaoProvider,
      Provider<BodyWeightDao> bodyWeightDaoProvider, Provider<WaterDao> waterDaoProvider,
      Provider<CalorieDao> calorieDaoProvider) {
    this.userDaoProvider = userDaoProvider;
    this.exerciseDaoProvider = exerciseDaoProvider;
    this.workoutDaoProvider = workoutDaoProvider;
    this.workoutExerciseDaoProvider = workoutExerciseDaoProvider;
    this.exerciseSetDaoProvider = exerciseSetDaoProvider;
    this.bodyWeightDaoProvider = bodyWeightDaoProvider;
    this.waterDaoProvider = waterDaoProvider;
    this.calorieDaoProvider = calorieDaoProvider;
  }

  @Override
  public FitTrackRepository get() {
    return newInstance(userDaoProvider.get(), exerciseDaoProvider.get(), workoutDaoProvider.get(), workoutExerciseDaoProvider.get(), exerciseSetDaoProvider.get(), bodyWeightDaoProvider.get(), waterDaoProvider.get(), calorieDaoProvider.get());
  }

  public static FitTrackRepository_Factory create(Provider<UserDao> userDaoProvider,
      Provider<ExerciseDao> exerciseDaoProvider, Provider<WorkoutDao> workoutDaoProvider,
      Provider<WorkoutExerciseDao> workoutExerciseDaoProvider,
      Provider<ExerciseSetDao> exerciseSetDaoProvider,
      Provider<BodyWeightDao> bodyWeightDaoProvider, Provider<WaterDao> waterDaoProvider,
      Provider<CalorieDao> calorieDaoProvider) {
    return new FitTrackRepository_Factory(userDaoProvider, exerciseDaoProvider, workoutDaoProvider, workoutExerciseDaoProvider, exerciseSetDaoProvider, bodyWeightDaoProvider, waterDaoProvider, calorieDaoProvider);
  }

  public static FitTrackRepository newInstance(UserDao userDao, ExerciseDao exerciseDao,
      WorkoutDao workoutDao, WorkoutExerciseDao workoutExerciseDao, ExerciseSetDao exerciseSetDao,
      BodyWeightDao bodyWeightDao, WaterDao waterDao, CalorieDao calorieDao) {
    return new FitTrackRepository(userDao, exerciseDao, workoutDao, workoutExerciseDao, exerciseSetDao, bodyWeightDao, waterDao, calorieDao);
  }
}
