package com.fittrack.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.app.data.entity.BodyWeightEntry
import com.fittrack.app.data.entity.ExerciseSet
import com.fittrack.app.data.repository.FitTrackRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExerciseProgress(
    val date: Long,
    val maxWeight: Float,
    val totalReps: Int,
    val totalVolume: Float   // weight * reps
)

@HiltViewModel
class ProgressViewModel @Inject constructor(
    private val repo: FitTrackRepository
) : ViewModel() {

    val weightEntries: StateFlow<List<BodyWeightEntry>> = repo.getRecentWeightEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addWeightEntry(kg: Float) {
        viewModelScope.launch { repo.insertWeightEntry(BodyWeightEntry(weightKg = kg)) }
    }

    fun getExerciseSets(exerciseId: Long): Flow<List<ExerciseSet>> =
        repo.getSetsForExercise(exerciseId)

    fun computeProgress(sets: List<ExerciseSet>): List<ExerciseProgress> {
        return sets
            .groupBy { it.id / 100 }  // rough session grouping
            .map { (_, sessionSets) ->
                ExerciseProgress(
                    date = System.currentTimeMillis(),
                    maxWeight = sessionSets.maxOfOrNull { it.weightKg } ?: 0f,
                    totalReps = sessionSets.sumOf { it.reps },
                    totalVolume = sessionSets.sumOf { (it.weightKg * it.reps).toDouble() }.toFloat()
                )
            }
    }
}
