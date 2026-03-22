package com.fittrack.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.app.data.entity.*
import com.fittrack.app.data.repository.FitTrackRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.Calendar
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repo: FitTrackRepository
) : ViewModel() {

    val recentWorkouts: StateFlow<List<Workout>> = repo.getAllWorkouts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val weightEntries: StateFlow<List<BodyWeightEntry>> = repo.getRecentWeightEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayWater: StateFlow<WaterEntry?> = repo.getTodayWater()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val todayCalories: StateFlow<CalorieEntry?> = repo.getTodayCalories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    // ── Water ──────────────────────────────────────────────────────────────
    fun addWaterGlass() {
        viewModelScope.launch {
            val current = todayWater.value
            if (current == null) {
                repo.upsertWater(WaterEntry(glasses = 1))
            } else {
                repo.updateWaterEntry(current.copy(glasses = current.glasses + 1))
            }
        }
    }

    fun removeWaterGlass() {
        viewModelScope.launch {
            val current = todayWater.value ?: return@launch
            if (current.glasses > 0) {
                repo.updateWaterEntry(current.copy(glasses = current.glasses - 1))
            }
        }
    }

    // ── Calories ───────────────────────────────────────────────────────────
    fun setCalories(kcal: Int) {
        viewModelScope.launch {
            val current = todayCalories.value
            if (current == null) {
                repo.upsertCalories(CalorieEntry(kcal = kcal))
            } else {
                repo.updateCalorieEntry(current.copy(kcal = kcal))
            }
        }
    }

    // ── Weight ─────────────────────────────────────────────────────────────
    fun addWeightEntry(kg: Float) {
        viewModelScope.launch {
            repo.insertWeightEntry(BodyWeightEntry(weightKg = kg))
        }
    }

    // ── Training progression ───────────────────────────────────────────────
    val weeklyWorkoutCount: StateFlow<Int> = repo.getAllWorkouts()
        .map { workouts ->
            val startOfWeek = Calendar.getInstance().apply {
                set(Calendar.DAY_OF_WEEK, Calendar.MONDAY)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
            }.timeInMillis
            workouts.count { it.date >= startOfWeek }
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)
}
