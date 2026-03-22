package com.fittrack.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.app.data.entity.Exercise
import com.fittrack.app.data.repository.FitTrackRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ExerciseViewModel @Inject constructor(
    private val repo: FitTrackRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedMuscleGroup = MutableStateFlow("Tous")
    val selectedMuscleGroup: StateFlow<String> = _selectedMuscleGroup

    val exercises: StateFlow<List<Exercise>> = combine(
        repo.getAllExercises(),
        _searchQuery,
        _selectedMuscleGroup
    ) { all, query, muscle ->
        all.filter { ex ->
            val matchQuery = query.isBlank() || ex.name.contains(query, ignoreCase = true) ||
                    ex.muscleGroup.contains(query, ignoreCase = true)
            val matchMuscle = muscle == "Tous" || ex.muscleGroup == muscle
            matchQuery && matchMuscle
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val muscleGroups: StateFlow<List<String>> = repo.getAllExercises()
        .map { list ->
            listOf("Tous") + list.map { it.muscleGroup }.distinct().sorted()
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), listOf("Tous"))

    private val _selectedExercise = MutableStateFlow<Exercise?>(null)
    val selectedExercise: StateFlow<Exercise?> = _selectedExercise

    fun setSearchQuery(q: String) { _searchQuery.value = q }
    fun setMuscleGroup(g: String) { _selectedMuscleGroup.value = g }

    fun selectExercise(id: Long) {
        viewModelScope.launch {
            _selectedExercise.value = repo.getExerciseById(id)
        }
    }

    fun addCustomExercise(name: String, muscleGroup: String, description: String, isBodyweight: Boolean) {
        viewModelScope.launch {
            repo.insertExercise(
                Exercise(
                    name = name,
                    muscleGroup = muscleGroup,
                    description = description,
                    isBodyweight = isBodyweight,
                    isCustom = true
                )
            )
        }
    }

    fun deleteExercise(exercise: Exercise) {
        viewModelScope.launch { repo.deleteExercise(exercise) }
    }
}
