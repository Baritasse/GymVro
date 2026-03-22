package com.fittrack.app.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fittrack.app.data.entity.User
import com.fittrack.app.data.repository.FitTrackRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val repo: FitTrackRepository
) : ViewModel() {

    val user: StateFlow<User?> = repo.getUser()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val hasUser: Flow<Boolean> = repo.getUserCount().map { it > 0 }

    fun saveUser(
        name: String,
        gender: String,
        heightCm: Float,
        weightKg: Float,
        photoPath: String? = null
    ) {
        viewModelScope.launch {
            repo.saveUser(
                User(
                    id = 1,
                    name = name,
                    gender = gender,
                    heightCm = heightCm,
                    weightKg = weightKg,
                    photoPath = photoPath
                )
            )
        }
    }

    fun updateUser(user: User) {
        viewModelScope.launch { repo.updateUser(user) }
    }
}
