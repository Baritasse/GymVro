package com.fittrack.app.data.dao

import androidx.room.*
import com.fittrack.app.data.entity.*
import kotlinx.coroutines.flow.Flow

// ── UserDao ───────────────────────────────────────────────────────────────────
@Dao
interface UserDao {
    @Query("SELECT * FROM users WHERE id = 1")
    fun getUser(): Flow<User?>

    @Query("SELECT COUNT(*) FROM users")
    fun getUserCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: User)

    @Update
    suspend fun updateUser(user: User)
}

// ── ExerciseDao ───────────────────────────────────────────────────────────────
@Dao
interface ExerciseDao {
    @Query("SELECT * FROM exercises ORDER BY name ASC")
    fun getAllExercises(): Flow<List<Exercise>>

    @Query("SELECT * FROM exercises WHERE muscleGroup = :group ORDER BY name ASC")
    fun getExercisesByMuscle(group: String): Flow<List<Exercise>>

    @Query("SELECT * FROM exercises WHERE id = :id")
    suspend fun getExerciseById(id: Long): Exercise?

    @Query("SELECT * FROM exercises WHERE name LIKE '%' || :query || '%' ORDER BY name ASC")
    fun searchExercises(query: String): Flow<List<Exercise>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertExercise(exercise: Exercise): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertExercises(exercises: List<Exercise>)

    @Update
    suspend fun updateExercise(exercise: Exercise)

    @Delete
    suspend fun deleteExercise(exercise: Exercise)
}

// ── WorkoutDao ────────────────────────────────────────────────────────────────
@Dao
interface WorkoutDao {
    @Query("SELECT * FROM workouts ORDER BY date DESC")
    fun getAllWorkouts(): Flow<List<Workout>>

    @Query("SELECT * FROM workouts WHERE id = :id")
    suspend fun getWorkoutById(id: Long): Workout?

    @Query("SELECT * FROM workouts WHERE date >= :from AND date <= :to ORDER BY date DESC")
    fun getWorkoutsInRange(from: Long, to: Long): Flow<List<Workout>>

    @Insert
    suspend fun insertWorkout(workout: Workout): Long

    @Update
    suspend fun updateWorkout(workout: Workout)

    @Delete
    suspend fun deleteWorkout(workout: Workout)
}

// ── WorkoutExerciseDao ────────────────────────────────────────────────────────
@Dao
interface WorkoutExerciseDao {
    @Query("SELECT * FROM workout_exercises WHERE workoutId = :workoutId ORDER BY orderIndex ASC")
    fun getExercisesForWorkout(workoutId: Long): Flow<List<WorkoutExercise>>

    @Insert
    suspend fun insert(workoutExercise: WorkoutExercise): Long

    @Delete
    suspend fun delete(workoutExercise: WorkoutExercise)
}

// ── ExerciseSetDao ────────────────────────────────────────────────────────────
@Dao
interface ExerciseSetDao {
    @Query("SELECT * FROM exercise_sets WHERE workoutExerciseId = :weId ORDER BY setNumber ASC")
    fun getSetsForWorkoutExercise(weId: Long): Flow<List<ExerciseSet>>

    @Query("""
        SELECT es.* FROM exercise_sets es
        INNER JOIN workout_exercises we ON es.workoutExerciseId = we.id
        WHERE we.exerciseId = :exerciseId
        ORDER BY we.workoutId DESC
    """)
    fun getSetsForExercise(exerciseId: Long): Flow<List<ExerciseSet>>

    @Insert
    suspend fun insert(set: ExerciseSet): Long

    @Insert
    suspend fun insertAll(sets: List<ExerciseSet>)

    @Update
    suspend fun update(set: ExerciseSet)

    @Delete
    suspend fun delete(set: ExerciseSet)

    @Query("DELETE FROM exercise_sets WHERE workoutExerciseId = :weId")
    suspend fun deleteAllForWorkoutExercise(weId: Long)
}

// ── BodyWeightDao ─────────────────────────────────────────────────────────────
@Dao
interface BodyWeightDao {
    @Query("SELECT * FROM body_weight_entries ORDER BY date DESC LIMIT 30")
    fun getRecentEntries(): Flow<List<BodyWeightEntry>>

    @Insert
    suspend fun insert(entry: BodyWeightEntry): Long

    @Delete
    suspend fun delete(entry: BodyWeightEntry)
}

// ── WaterDao ──────────────────────────────────────────────────────────────────
@Dao
interface WaterDao {
    @Query("SELECT * FROM water_entries WHERE date >= :startOfDay ORDER BY date DESC LIMIT 1")
    fun getTodayEntry(startOfDay: Long): Flow<WaterEntry?>

    @Query("SELECT * FROM water_entries ORDER BY date DESC LIMIT 7")
    fun getRecentEntries(): Flow<List<WaterEntry>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(entry: WaterEntry): Long

    @Update
    suspend fun update(entry: WaterEntry)
}

// ── CalorieDao ────────────────────────────────────────────────────────────────
@Dao
interface CalorieDao {
    @Query("SELECT * FROM calorie_entries WHERE date >= :startOfDay ORDER BY date DESC LIMIT 1")
    fun getTodayEntry(startOfDay: Long): Flow<CalorieEntry?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(entry: CalorieEntry): Long

    @Update
    suspend fun update(entry: CalorieEntry)
}
