package com.fittrack.app.data.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

// ── User ──────────────────────────────────────────────────────────────────────
@Entity(tableName = "users")
data class User(
    @PrimaryKey val id: Int = 1,
    val name: String,
    val gender: String,       // "male" | "female"
    val heightCm: Float,
    val weightKg: Float,
    val photoPath: String? = null,
    val createdAt: Long = System.currentTimeMillis()
)

// ── Exercise ──────────────────────────────────────────────────────────────────
@Entity(tableName = "exercises")
data class Exercise(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val muscleGroup: String,
    val secondaryMuscles: String = "",   // comma-separated
    val description: String = "",
    val isBodyweight: Boolean = false,
    val isCustom: Boolean = false,
    val imagePath: String? = null
)

// ── Workout ───────────────────────────────────────────────────────────────────
@Entity(tableName = "workouts")
data class Workout(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val date: Long = System.currentTimeMillis(),
    val durationSeconds: Int = 0,
    val notes: String = ""
)

// ── WorkoutExercise ───────────────────────────────────────────────────────────
@Entity(
    tableName = "workout_exercises",
    foreignKeys = [
        ForeignKey(entity = Workout::class, parentColumns = ["id"], childColumns = ["workoutId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = Exercise::class, parentColumns = ["id"], childColumns = ["exerciseId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("workoutId"), Index("exerciseId")]
)
data class WorkoutExercise(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workoutId: Long,
    val exerciseId: Long,
    val orderIndex: Int = 0
)

// ── ExerciseSet ───────────────────────────────────────────────────────────────
@Entity(
    tableName = "exercise_sets",
    foreignKeys = [
        ForeignKey(entity = WorkoutExercise::class, parentColumns = ["id"], childColumns = ["workoutExerciseId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index("workoutExerciseId")]
)
data class ExerciseSet(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val workoutExerciseId: Long,
    val setNumber: Int,
    val reps: Int = 0,
    val weightKg: Float = 0f,
    val additionalWeightKg: Float = 0f,   // for bodyweight exercises
    val durationSeconds: Int = 0,          // for timed exercises
    val isCompleted: Boolean = false
)

// ── BodyWeight ────────────────────────────────────────────────────────────────
@Entity(tableName = "body_weight_entries")
data class BodyWeightEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val weightKg: Float,
    val date: Long = System.currentTimeMillis()
)

// ── WaterEntry ────────────────────────────────────────────────────────────────
@Entity(tableName = "water_entries")
data class WaterEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val glasses: Int,
    val date: Long = System.currentTimeMillis()
)

// ── CalorieEntry ──────────────────────────────────────────────────────────────
@Entity(tableName = "calorie_entries")
data class CalorieEntry(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val kcal: Int,
    val date: Long = System.currentTimeMillis()
)
