package com.fittrack.app.ui.exercises

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.fittrack.app.data.entity.Exercise
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.ExerciseViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExercisesScreen(
    onExerciseClick: (Long) -> Unit,
    vm: ExerciseViewModel = hiltViewModel()
) {
    val exercises by vm.exercises.collectAsState()
    val muscleGroups by vm.muscleGroups.collectAsState()
    val searchQuery by vm.searchQuery.collectAsState()
    val selectedMuscle by vm.selectedMuscleGroup.collectAsState()
    var showAddDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
    ) {
        // ── Header ────────────────────────────────────────────────────────────
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(FitTrackTheme.colors.surface)
                .statusBarsPadding()
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    "Exercices",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = FitTrackTheme.colors.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = { showAddDialog = true },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(FitTrackTheme.colors.accent)
                ) {
                    Icon(Icons.Filled.Add, null, tint = androidx.compose.ui.graphics.Color.White)
                }
            }
            Spacer(Modifier.height(12.dp))
            // Search
            OutlinedTextField(
                value = searchQuery,
                onValueChange = vm::setSearchQuery,
                placeholder = { Text("Rechercher un exercice…", color = FitTrackTheme.colors.textTertiary) },
                leadingIcon = { Icon(Icons.Filled.Search, null, tint = FitTrackTheme.colors.textSecondary) },
                trailingIcon = {
                    if (searchQuery.isNotBlank()) {
                        IconButton(onClick = { vm.setSearchQuery("") }) {
                            Icon(Icons.Filled.Close, null, tint = FitTrackTheme.colors.textSecondary)
                        }
                    }
                },
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FitTrackTheme.colors.accent,
                    unfocusedBorderColor = FitTrackTheme.colors.divider,
                    focusedContainerColor = FitTrackTheme.colors.card,
                    unfocusedContainerColor = FitTrackTheme.colors.card,
                    focusedTextColor = FitTrackTheme.colors.textPrimary,
                    unfocusedTextColor = FitTrackTheme.colors.textPrimary
                )
            )
        }

        // ── Muscle group filter chips ─────────────────────────────────────────
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(muscleGroups) { group ->
                FilterChip(
                    selected = group == selectedMuscle,
                    onClick = { vm.setMuscleGroup(group) },
                    label = { Text(group, fontSize = 13.sp) },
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

        // ── Exercise list ─────────────────────────────────────────────────────
        if (exercises.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.SearchOff, null, tint = FitTrackTheme.colors.textTertiary, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("Aucun exercice trouvé", color = FitTrackTheme.colors.textSecondary)
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(vertical = 8.dp, horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Group by muscle
                val grouped = exercises.groupBy { it.muscleGroup }
                grouped.forEach { (muscle, list) ->
                    item {
                        Text(
                            muscle,
                            style = MaterialTheme.typography.labelLarge,
                            color = FitTrackTheme.colors.accentLight,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(top = 12.dp, bottom = 4.dp)
                        )
                    }
                    items(list, key = { it.id }) { exercise ->
                        ExerciseRow(
                            exercise = exercise,
                            onClick = { onExerciseClick(exercise.id) },
                            onDelete = if (exercise.isCustom) ({ vm.deleteExercise(exercise) }) else null
                        )
                    }
                }
                item { Spacer(Modifier.height(80.dp)) }
            }
        }
    }

    if (showAddDialog) {
        AddExerciseDialog(
            onConfirm = { name, muscle, desc, bw ->
                vm.addCustomExercise(name, muscle, desc, bw)
                showAddDialog = false
            },
            onDismiss = { showAddDialog = false }
        )
    }
}

// ── Exercise Row ──────────────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseRow(exercise: Exercise, onClick: () -> Unit, onDelete: (() -> Unit)? = null) {
    val colors = FitTrackTheme.colors
    Surface(
        modifier = Modifier.fillMaxWidth().clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = colors.card
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Muscle icon colored box
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(muscleColor(exercise.muscleGroup).copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    exercise.name.take(1).uppercase(),
                    fontWeight = FontWeight.Bold,
                    color = muscleColor(exercise.muscleGroup),
                    fontSize = 18.sp
                )
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(exercise.name, fontWeight = FontWeight.SemiBold, color = colors.textPrimary)
                    if (exercise.isBodyweight) {
                        Surface(shape = RoundedCornerShape(4.dp), color = colors.accentDim.copy(0.4f)) {
                            Text("BW", fontSize = 9.sp, color = colors.accentLight, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                        }
                    }
                    if (exercise.isCustom) {
                        Surface(shape = RoundedCornerShape(4.dp), color = colors.warning.copy(0.2f)) {
                            Text("Perso", fontSize = 9.sp, color = colors.warning, modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp))
                        }
                    }
                }
                Text(exercise.muscleGroup, fontSize = 12.sp, color = colors.textSecondary)
            }
            if (onDelete != null) {
                IconButton(onClick = onDelete) {
                    Icon(Icons.Filled.DeleteOutline, null, tint = colors.textTertiary)
                }
            } else {
                Icon(Icons.Filled.ChevronRight, null, tint = colors.textTertiary)
            }
        }
    }
}

fun muscleColor(muscle: String): androidx.compose.ui.graphics.Color {
    return when (muscle) {
        "Poitrine" -> androidx.compose.ui.graphics.Color(0xFFEF4444)
        "Dos" -> androidx.compose.ui.graphics.Color(0xFF3B82F6)
        "Épaules" -> androidx.compose.ui.graphics.Color(0xFF8B5CF6)
        "Biceps" -> androidx.compose.ui.graphics.Color(0xFFF59E0B)
        "Triceps" -> androidx.compose.ui.graphics.Color(0xFF10B981)
        "Quadriceps", "Ischios", "Fessiers", "Mollets" -> androidx.compose.ui.graphics.Color(0xFFEC4899)
        "Abdominaux" -> androidx.compose.ui.graphics.Color(0xFF06B6D4)
        "Cardio" -> androidx.compose.ui.graphics.Color(0xFFF97316)
        else -> androidx.compose.ui.graphics.Color(0xFF9CA3AF)
    }
}

// ── Add Exercise Dialog ───────────────────────────────────────────────────────
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AddExerciseDialog(
    onConfirm: (String, String, String, Boolean) -> Unit,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf("") }
    var muscle by remember { mutableStateOf("Poitrine") }
    var desc by remember { mutableStateOf("") }
    var isBodyweight by remember { mutableStateOf(false) }

    val muscles = listOf("Poitrine", "Dos", "Épaules", "Biceps", "Triceps", "Quadriceps", "Ischios", "Fessiers", "Mollets", "Abdominaux", "Avant-bras", "Trapèzes", "Full Body", "Cardio")
    var expanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitTrackTheme.colors.card,
        title = { Text("Nouvel exercice", color = FitTrackTheme.colors.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nom *") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    colors = dialogFieldColors()
                )
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                    OutlinedTextField(
                        value = muscle,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Groupe musculaire") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded) },
                        modifier = Modifier.fillMaxWidth().menuAnchor(),
                        colors = dialogFieldColors()
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false },
                        modifier = Modifier.background(FitTrackTheme.colors.cardAlt)
                    ) {
                        muscles.forEach { m ->
                            DropdownMenuItem(
                                text = { Text(m, color = FitTrackTheme.colors.textPrimary) },
                                onClick = { muscle = m; expanded = false }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Description") },
                    maxLines = 3,
                    modifier = Modifier.fillMaxWidth(),
                    colors = dialogFieldColors()
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(
                        checked = isBodyweight,
                        onCheckedChange = { isBodyweight = it },
                        colors = CheckboxDefaults.colors(checkedColor = FitTrackTheme.colors.accent)
                    )
                    Text("Poids du corps", color = FitTrackTheme.colors.textSecondary)
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isNotBlank()) onConfirm(name.trim(), muscle, desc, isBodyweight)
                }
            ) { Text("Ajouter", color = FitTrackTheme.colors.accent) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler", color = FitTrackTheme.colors.textSecondary) }
        }
    )
}

@Composable
private fun dialogFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = FitTrackTheme.colors.accent,
    unfocusedBorderColor = FitTrackTheme.colors.divider,
    focusedTextColor = FitTrackTheme.colors.textPrimary,
    unfocusedTextColor = FitTrackTheme.colors.textPrimary,
    focusedLabelColor = FitTrackTheme.colors.accent,
    unfocusedLabelColor = FitTrackTheme.colors.textSecondary,
    cursorColor = FitTrackTheme.colors.accent
)
