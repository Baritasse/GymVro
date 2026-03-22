package com.fittrack.app.ui.workout

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.fittrack.app.data.entity.Exercise
import com.fittrack.app.ui.exercises.ExerciseRow
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.ExerciseViewModel

@Composable
fun ExercisePickerOverlay(
    onExerciseSelected: (Exercise) -> Unit,
    onDismiss: () -> Unit,
    vm: ExerciseViewModel = hiltViewModel()
) {
    val exercises by vm.exercises.collectAsState()
    val muscleGroups by vm.muscleGroups.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()
    val selectedMuscle by vm.selectedMuscleGroup.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(FitTrackTheme.colors.surface)
                .statusBarsPadding()
                .padding(horizontal = 8.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onDismiss) {
                Icon(Icons.Filled.Close, null, tint = FitTrackTheme.colors.textPrimary)
            }
            Text(
                "Choisir un exercice",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = FitTrackTheme.colors.textPrimary
            )
        }

        // Search
        OutlinedTextField(
            value = searchQuery,
            onValueChange = vm::setSearchQuery,
            placeholder = { Text("Rechercher…", color = FitTrackTheme.colors.textTertiary) },
            leadingIcon = { Icon(Icons.Filled.Search, null, tint = FitTrackTheme.colors.textSecondary) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = FitTrackTheme.colors.accent,
                unfocusedBorderColor = FitTrackTheme.colors.divider,
                focusedContainerColor = FitTrackTheme.colors.card,
                unfocusedContainerColor = FitTrackTheme.colors.card,
                focusedTextColor = FitTrackTheme.colors.textPrimary,
                unfocusedTextColor = FitTrackTheme.colors.textPrimary
            )
        )

        // Muscle filter
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(muscleGroups) { group ->
                FilterChip(
                    selected = group == selectedMuscle,
                    onClick = { vm.setMuscleGroup(group) },
                    label = { Text(group, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = FitTrackTheme.colors.accent,
                        selectedLabelColor = androidx.compose.ui.graphics.Color.White,
                        containerColor = FitTrackTheme.colors.card,
                        labelColor = FitTrackTheme.colors.textSecondary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = group == selectedMuscle,
                        selectedBorderColor = FitTrackTheme.colors.accent,
                        borderColor = FitTrackTheme.colors.divider
                    )
                )
            }
        }

        HorizontalDivider(color = FitTrackTheme.colors.divider, thickness = 0.5.dp)

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(exercises, key = { it.id }) { exercise ->
                ExerciseRow(
                    exercise = exercise,
                    onClick = { onExerciseSelected(exercise) }
                )
            }
            item { Spacer(Modifier.height(60.dp)) }
        }
    }
}
