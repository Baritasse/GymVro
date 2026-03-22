package com.fittrack.app.di

import android.content.Context
import com.fittrack.app.data.dao.*
import com.fittrack.app.data.database.FitTrackDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): FitTrackDatabase =
        FitTrackDatabase.getInstance(ctx)

    @Provides fun provideUserDao(db: FitTrackDatabase): UserDao = db.userDao()
    @Provides fun provideExerciseDao(db: FitTrackDatabase): ExerciseDao = db.exerciseDao()
    @Provides fun provideWorkoutDao(db: FitTrackDatabase): WorkoutDao = db.workoutDao()
    @Provides fun provideWorkoutExerciseDao(db: FitTrackDatabase): WorkoutExerciseDao = db.workoutExerciseDao()
    @Provides fun provideExerciseSetDao(db: FitTrackDatabase): ExerciseSetDao = db.exerciseSetDao()
    @Provides fun provideBodyWeightDao(db: FitTrackDatabase): BodyWeightDao = db.bodyWeightDao()
    @Provides fun provideWaterDao(db: FitTrackDatabase): WaterDao = db.waterDao()
    @Provides fun provideCalorieDao(db: FitTrackDatabase): CalorieDao = db.calorieDao()
}
