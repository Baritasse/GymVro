package com.fittrack.app.data.repository

import com.fittrack.app.data.dao.*
import com.fittrack.app.data.entity.*
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FitTrackRepository @Inject constructor(
    private val userDao: UserDao,
    private val exerciseDao: ExerciseDao,
    private val workoutDao: WorkoutDao,
    private val workoutExerciseDao: WorkoutExerciseDao,
    private val exerciseSetDao: ExerciseSetDao,
    private val bodyWeightDao: BodyWeightDao,
    private val waterDao: WaterDao,
    private val calorieDao: CalorieDao
) {
    // ── User ──────────────────────────────────────────────────────────────────
    fun getUser(): Flow<User?> = userDao.getUser()
    fun getUserCount(): Flow<Int> = userDao.getUserCount()
    suspend fun saveUser(user: User) = userDao.insertUser(user)
    suspend fun updateUser(user: User) = userDao.updateUser(user)

    // ── Exercises ─────────────────────────────────────────────────────────────
    fun getAllExercises(): Flow<List<Exercise>> = exerciseDao.getAllExercises()
    fun getExercisesByMuscle(group: String) = exerciseDao.getExercisesByMuscle(group)
    fun searchExercises(q: String) = exerciseDao.searchExercises(q)
    suspend fun getExerciseById(id: Long) = exerciseDao.getExerciseById(id)
    suspend fun insertExercise(e: Exercise) = exerciseDao.insertExercise(e)
    suspend fun updateExercise(e: Exercise) = exerciseDao.updateExercise(e)
    suspend fun deleteExercise(e: Exercise) = exerciseDao.deleteExercise(e)

    // ── Workouts ──────────────────────────────────────────────────────────────
    fun getAllWorkouts(): Flow<List<Workout>> = workoutDao.getAllWorkouts()
    suspend fun insertWorkout(w: Workout): Long = workoutDao.insertWorkout(w)
    suspend fun updateWorkout(w: Workout) = workoutDao.updateWorkout(w)
    suspend fun deleteWorkout(w: Workout) = workoutDao.deleteWorkout(w)

    // ── Workout Exercises ─────────────────────────────────────────────────────
    fun getExercisesForWorkout(workoutId: Long) = workoutExerciseDao.getExercisesForWorkout(workoutId)
    suspend fun insertWorkoutExercise(we: WorkoutExercise): Long = workoutExerciseDao.insert(we)

    // ── Sets ──────────────────────────────────────────────────────────────────
    fun getSetsForWorkoutExercise(weId: Long) = exerciseSetDao.getSetsForWorkoutExercise(weId)
    fun getSetsForExercise(exerciseId: Long) = exerciseSetDao.getSetsForExercise(exerciseId)
    suspend fun insertSet(set: ExerciseSet): Long = exerciseSetDao.insert(set)
    suspend fun updateSet(set: ExerciseSet) = exerciseSetDao.update(set)
    suspend fun deleteSet(set: ExerciseSet) = exerciseSetDao.delete(set)

    // ── Body Weight ───────────────────────────────────────────────────────────
    fun getRecentWeightEntries(): Flow<List<BodyWeightEntry>> = bodyWeightDao.getRecentEntries()
    suspend fun insertWeightEntry(e: BodyWeightEntry) = bodyWeightDao.insert(e)

    // ── Water ─────────────────────────────────────────────────────────────────
    fun getTodayWater(): Flow<WaterEntry?> = waterDao.getTodayEntry(startOfToday())
    suspend fun updateWater(glasses: Int) {
        upsertWater(WaterEntry(date = startOfToday(), glasses = glasses))
    }
    suspend fun upsertWater(entry: WaterEntry) = waterDao.insertOrUpdate(entry)
    suspend fun updateWaterEntry(entry: WaterEntry) = waterDao.update(entry)

    // ── Calories ──────────────────────────────────────────────────────────────
    fun getTodayCalories(): Flow<CalorieEntry?> = calorieDao.getTodayEntry(startOfToday())
    suspend fun upsertCalories(entry: CalorieEntry) = calorieDao.insertOrUpdate(entry)
    suspend fun updateCalorieEntry(entry: CalorieEntry) = calorieDao.update(entry)

    private fun startOfToday(): Long {
        val cal = Calendar.getInstance()
        cal.set(Calendar.HOUR_OF_DAY, 0)
        cal.set(Calendar.MINUTE, 0)
        cal.set(Calendar.SECOND, 0)
        cal.set(Calendar.MILLISECOND, 0)
        return cal.timeInMillis
    }
}
