package com.fittrack.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.app.data.entity.*
import com.fittrack.app.data.repository.FitTrackRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class WorkoutExerciseUi(
    val workoutExercise: WorkoutExercise,
    val exercise: Exercise,
    val sets: List<ExerciseSet>
)

data class ActiveSet(
    val setNumber: Int,
    val reps: Int = 10,
    val weightKg: Float = 0f,
    val additionalWeightKg: Float = 0f,
    val durationSeconds: Int = 0,
    val isCompleted: Boolean = false
)

@HiltViewModel
class WorkoutViewModel @Inject constructor(
    private val repo: FitTrackRepository
) : ViewModel() {

    val allWorkouts: StateFlow<List<Workout>> = repo.getAllWorkouts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // ── Active workout session ────────────────────────────────────────────────
    private val _activeWorkoutId = MutableStateFlow<Long?>(null)
    val activeWorkoutId: StateFlow<Long?> = _activeWorkoutId

    private val _activeExercises = MutableStateFlow<List<WorkoutExerciseUi>>(emptyList())
    val activeExercises: StateFlow<List<WorkoutExerciseUi>> = _activeExercises

    private val _workoutName = MutableStateFlow("Nouvelle séance")
    val workoutName: StateFlow<String> = _workoutName

    private val _elapsedSeconds = MutableStateFlow(0)
    val elapsedSeconds: StateFlow<Int> = _elapsedSeconds

    fun setWorkoutName(name: String) { _workoutName.value = name }

    fun startWorkout() {
        viewModelScope.launch {
            val id = repo.insertWorkout(Workout(name = _workoutName.value))
            _activeWorkoutId.value = id
            _activeExercises.value = emptyList()
        }
    }

    fun addExerciseToWorkout(exercise: Exercise) {
        viewModelScope.launch {
            val wid = _activeWorkoutId.value ?: return@launch
            val orderIndex = _activeExercises.value.size
            val weId = repo.insertWorkoutExercise(
                WorkoutExercise(workoutId = wid, exerciseId = exercise.id, orderIndex = orderIndex)
            )
            val defaultSet = ActiveSet(setNumber = 1)
            val sets = listOf(
                ExerciseSet(
                    workoutExerciseId = weId,
                    setNumber = 1,
                    reps = 10,
                    weightKg = 0f
                )
            )
            sets.forEach { repo.insertSet(it) }

            val we = WorkoutExercise(id = weId, workoutId = wid, exerciseId = exercise.id, orderIndex = orderIndex)
            val updatedSets = repo.getSetsForWorkoutExercise(weId).first()
            _activeExercises.value = _activeExercises.value + WorkoutExerciseUi(we, exercise, updatedSets)
        }
    }

    fun addSet(weIndex: Int) {
        viewModelScope.launch {
            val item = _activeExercises.value.getOrNull(weIndex) ?: return@launch
            val nextNum = (item.sets.maxOfOrNull { it.setNumber } ?: 0) + 1
            val lastSet = item.sets.lastOrNull()
            val newSet = ExerciseSet(
                workoutExerciseId = item.workoutExercise.id,
                setNumber = nextNum,
                reps = lastSet?.reps ?: 10,
                weightKg = lastSet?.weightKg ?: 0f
            )
            repo.insertSet(newSet)
            refreshExercise(weIndex)
        }
    }

    fun removeSet(weIndex: Int, setId: Long) {
        viewModelScope.launch {
            val item = _activeExercises.value.getOrNull(weIndex) ?: return@launch
            val set = item.sets.find { it.id == setId } ?: return@launch
            repo.deleteSet(set)
            refreshExercise(weIndex)
        }
    }

    fun updateSet(weIndex: Int, updatedSet: ExerciseSet) {
        viewModelScope.launch {
            repo.updateSet(updatedSet)
            refreshExercise(weIndex)
        }
    }

    private suspend fun refreshExercise(weIndex: Int) {
        val item = _activeExercises.value.getOrNull(weIndex) ?: return
        val updatedSets = repo.getSetsForWorkoutExercise(item.workoutExercise.id).first()
        val updated = _activeExercises.value.toMutableList()
        updated[weIndex] = item.copy(sets = updatedSets)
        _activeExercises.value = updated
    }

    fun finishWorkout(durationSeconds: Int) {
        viewModelScope.launch {
            val wid = _activeWorkoutId.value ?: return@launch
            val workout = Workout(id = wid, name = _workoutName.value, durationSeconds = durationSeconds)
            repo.updateWorkout(workout)
            _activeWorkoutId.value = null
            _activeExercises.value = emptyList()
        }
    }

    fun deleteWorkout(workout: Workout) {
        viewModelScope.launch { repo.deleteWorkout(workout) }
    }

    // ── Exercise history & progression ────────────────────────────────────────
    fun getSetsForExercise(exerciseId: Long): Flow<List<ExerciseSet>> =
        repo.getSetsForExercise(exerciseId)

    fun getProgressionSuggestion(sets: List<ExerciseSet>): String {
        if (sets.size < 6) return "Continuez à vous entraîner pour obtenir des suggestions."
        val recent = sets.takeLast(6)
        val weights = recent.map { it.weightKg }
        val avgRecent = weights.takeLast(3).average()
        val avgPrev = weights.take(3).average()
        return when {
            avgRecent > avgPrev + 1 -> "🔥 Bonne progression ! Envisagez d'augmenter le poids de 2,5 kg."
            avgRecent < avgPrev - 1 -> "⚠️ Légère régression. Maintenez le poids actuel et focalisez sur la technique."
            else -> "💪 Stagnation détectée. Essayez d'augmenter les répétitions ou réduisez le temps de repos."
        }
    }
}
