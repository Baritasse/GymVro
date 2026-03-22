package com.fittrack.app.ui.workout

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.fittrack.app.data.entity.ExerciseSet
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.ExerciseViewModel
import com.fittrack.app.viewmodel.WorkoutExerciseUi
import com.fittrack.app.viewmodel.WorkoutViewModel
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun WorkoutScreen(
    navController: NavController,
    workoutVm: WorkoutViewModel = hiltViewModel(),
    exerciseVm: ExerciseViewModel = hiltViewModel()
) {
    val activeWorkoutId by workoutVm.activeWorkoutId.collectAsState()
    val activeExercises by workoutVm.activeExercises.collectAsState()
    val workoutName by workoutVm.workoutName.collectAsState()
    val allWorkouts by workoutVm.allWorkouts.collectAsState()
    var showExercisePicker by remember { mutableStateOf(false) }
    var elapsedSeconds by remember { mutableIntStateOf(0) }

    LaunchedEffect(activeWorkoutId) {
        if (activeWorkoutId != null) {
            elapsedSeconds = 0
            while (true) { delay(1000L); elapsedSeconds++ }
        }
    }

    Box(modifier = Modifier.fillMaxSize().background(FitTrackTheme.colors.background)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // ── Header ────────────────────────────────────────────────────────
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(FitTrackTheme.colors.surface)
                    .statusBarsPadding()
                    .padding(horizontal = 8.dp, vertical = 12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, null, tint = FitTrackTheme.colors.textPrimary)
                    }
                    if (activeWorkoutId != null) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(workoutName, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                                Box(Modifier.size(6.dp).clip(CircleShape).background(FitTrackTheme.colors.positive))
                                Text(formatTime(elapsedSeconds), style = MaterialTheme.typography.bodySmall, color = FitTrackTheme.colors.accent, fontWeight = FontWeight.SemiBold)
                            }
                        }
                        Button(
                            onClick = { workoutVm.finishWorkout(elapsedSeconds); navController.popBackStack() },
                            colors = ButtonDefaults.buttonColors(containerColor = FitTrackTheme.colors.positive),
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp)
                        ) {
                            Icon(Icons.Filled.Check, null, modifier = Modifier.size(18.dp))
                            Spacer(Modifier.width(4.dp))
                            Text("Terminer", fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Text("Nouvelle séance", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary, modifier = Modifier.weight(1f))
                    }
                }
            }

            if (activeWorkoutId == null) {
                // Pre-workout
                Column(modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
                    Spacer(Modifier.height(16.dp))
                    OutlinedTextField(
                        value = workoutName,
                        onValueChange = workoutVm::setWorkoutName,
                        label = { Text("Nom de la séance") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        leadingIcon = { Icon(Icons.Filled.DriveFileRenameOutline, null, tint = FitTrackTheme.colors.accent) },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = FitTrackTheme.colors.accent, unfocusedBorderColor = FitTrackTheme.colors.divider,
                            focusedContainerColor = FitTrackTheme.colors.card, unfocusedContainerColor = FitTrackTheme.colors.card,
                            focusedTextColor = FitTrackTheme.colors.textPrimary, unfocusedTextColor = FitTrackTheme.colors.textPrimary,
                            focusedLabelColor = FitTrackTheme.colors.accent, unfocusedLabelColor = FitTrackTheme.colors.textSecondary
                        )
                    )
                    Spacer(Modifier.height(24.dp))
                    Button(
                        onClick = { workoutVm.startWorkout() },
                        modifier = Modifier.fillMaxWidth().height(56.dp),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = FitTrackTheme.colors.accent)
                    ) {
                        Icon(Icons.Filled.PlayArrow, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Démarrer la séance", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                    }
                    Spacer(Modifier.height(28.dp))
                    Text("Templates rapides", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
                    Spacer(Modifier.height(10.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf("Push", "Pull", "Legs", "Full Body").forEach { t ->
                            Surface(
                                modifier = Modifier.weight(1f).clickable { workoutVm.setWorkoutName(t) },
                                shape = RoundedCornerShape(10.dp), color = FitTrackTheme.colors.card,
                                border = BorderStroke(0.5.dp, FitTrackTheme.colors.divider)
                            ) {
                                Text(t, modifier = Modifier.padding(8.dp), textAlign = TextAlign.Center, fontSize = 12.sp, color = FitTrackTheme.colors.textSecondary, fontWeight = FontWeight.Medium)
                            }
                        }
                    }
                    if (allWorkouts.isNotEmpty()) {
                        Spacer(Modifier.height(28.dp))
                        Text("Séances précédentes", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
                        Spacer(Modifier.height(10.dp))
                        allWorkouts.take(5).forEach { w ->
                            PastWorkoutCard(workout = w, onDelete = { workoutVm.deleteWorkout(w) })
                            Spacer(Modifier.height(8.dp))
                        }
                    }
                    Spacer(Modifier.height(80.dp))
                }
            } else {
                // Active session
                if (activeExercises.isEmpty()) {
                    Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Filled.FitnessCenter, null, tint = FitTrackTheme.colors.textTertiary, modifier = Modifier.size(56.dp))
                            Spacer(Modifier.height(16.dp))
                            Text("Ajoutez votre premier exercice", color = FitTrackTheme.colors.textSecondary, fontWeight = FontWeight.SemiBold)
                            Text("Appuyez sur + ci-dessous", color = FitTrackTheme.colors.textTertiary, fontSize = 13.sp)
                        }
                    }
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        itemsIndexed(activeExercises, key = { _, it -> it.workoutExercise.id }) { idx, exUi ->
                            ActiveExerciseCard(
                                exerciseUi = exUi,
                                onAddSet = { workoutVm.addSet(idx) },
                                onRemoveSet = { setId -> workoutVm.removeSet(idx, setId) },
                                onUpdateSet = { set -> workoutVm.updateSet(idx, set) }
                            )
                        }
                        item { Spacer(Modifier.height(80.dp)) }
                    }
                }
                Surface(modifier = Modifier.fillMaxWidth(), color = FitTrackTheme.colors.surface, shadowElevation = 8.dp) {
                    Button(
                        onClick = { showExercisePicker = true },
                        modifier = Modifier.fillMaxWidth().padding(16.dp).height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = FitTrackTheme.colors.accentDim.copy(0.4f)),
                        border = BorderStroke(1.dp, FitTrackTheme.colors.accent)
                    ) {
                        Icon(Icons.Filled.Add, null, tint = FitTrackTheme.colors.accentLight)
                        Spacer(Modifier.width(8.dp))
                        Text("Ajouter un exercice", color = FitTrackTheme.colors.accentLight, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
        }

        // Picker overlay
        AnimatedVisibility(
            visible = showExercisePicker,
            enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
            exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            ExercisePickerOverlay(
                onExerciseSelected = { exercise ->
                    workoutVm.addExerciseToWorkout(exercise)
                    showExercisePicker = false
                },
                onDismiss = { showExercisePicker = false }
            )
        }
    }
}

@Composable
private fun ActiveExerciseCard(exerciseUi: WorkoutExerciseUi, onAddSet: () -> Unit, onRemoveSet: (Long) -> Unit, onUpdateSet: (ExerciseSet) -> Unit) {
    val c = FitTrackTheme.colors
    Surface(shape = RoundedCornerShape(18.dp), color = c.card) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(36.dp).clip(RoundedCornerShape(10.dp)).background(c.accentDim.copy(0.3f)), contentAlignment = Alignment.Center) {
                    Text(exerciseUi.exercise.name.take(1), fontWeight = FontWeight.Bold, color = c.accentLight, fontSize = 16.sp)
                }
                Spacer(Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(exerciseUi.exercise.name, fontWeight = FontWeight.Bold, color = c.textPrimary, fontSize = 15.sp)
                    Text(exerciseUi.exercise.muscleGroup, fontSize = 12.sp, color = c.accentLight)
                }
            }
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 2.dp)) {
                Text("#", fontSize = 11.sp, color = c.textTertiary, modifier = Modifier.width(32.dp))
                Text(if (exerciseUi.exercise.isBodyweight) "+kg" else "kg", fontSize = 11.sp, color = c.textTertiary, modifier = Modifier.weight(1.3f))
                Text("Reps", fontSize = 11.sp, color = c.textTertiary, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                Spacer(Modifier.width(64.dp))
            }
            Spacer(Modifier.height(4.dp))
            exerciseUi.sets.forEach { set ->
                SetRow(set = set, isBodyweight = exerciseUi.exercise.isBodyweight, onUpdate = onUpdateSet, onDelete = { onRemoveSet(set.id) })
                Spacer(Modifier.height(5.dp))
            }
            TextButton(onClick = onAddSet, modifier = Modifier.fillMaxWidth()) {
                Icon(Icons.Filled.Add, null, tint = c.accent, modifier = Modifier.size(16.dp))
                Spacer(Modifier.width(4.dp))
                Text("Série ${exerciseUi.sets.size + 1}", color = c.accent, fontSize = 13.sp)
            }
        }
    }
}

@Composable
private fun SetRow(set: ExerciseSet, isBodyweight: Boolean, onUpdate: (ExerciseSet) -> Unit, onDelete: () -> Unit) {
    val c = FitTrackTheme.colors
    var weight by remember(set.id) { mutableStateOf(if (set.weightKg > 0f) set.weightKg.toString() else "") }
    var reps by remember(set.id) { mutableIntStateOf(set.reps) }
    var done by remember(set.id) { mutableStateOf(set.isCompleted) }

    Surface(shape = RoundedCornerShape(10.dp), color = if (done) c.positive.copy(0.08f) else c.cardAlt) {
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 6.dp, vertical = 5.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            Box(Modifier.size(28.dp).clip(CircleShape).background(if (done) c.positive.copy(0.2f) else c.divider), contentAlignment = Alignment.Center) {
                Text("${set.setNumber}", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = if (done) c.positive else c.textSecondary)
            }
            OutlinedTextField(
                value = weight,
                onValueChange = { v -> weight = v.filter { it.isDigit() || it == '.' }; onUpdate(set.copy(weightKg = weight.toFloatOrNull() ?: 0f)) },
                singleLine = true,
                placeholder = { Text("0", fontSize = 12.sp, color = c.textTertiary, textAlign = TextAlign.Center) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.weight(1.3f),
                shape = RoundedCornerShape(8.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = c.accent, unfocusedBorderColor = c.divider,
                    focusedContainerColor = c.card, unfocusedContainerColor = c.card,
                    focusedTextColor = c.textPrimary, unfocusedTextColor = c.textPrimary
                )
            )
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                Box(Modifier.size(24.dp).clip(CircleShape).background(c.divider).clickable { if (reps > 0) { reps--; onUpdate(set.copy(reps = reps)) } }, contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.Remove, null, tint = c.textSecondary, modifier = Modifier.size(12.dp))
                }
                Text("$reps", fontWeight = FontWeight.Bold, color = c.textPrimary, fontSize = 14.sp, modifier = Modifier.weight(1f), textAlign = TextAlign.Center)
                Box(Modifier.size(24.dp).clip(CircleShape).background(c.accentDim.copy(0.4f)).clickable { reps++; onUpdate(set.copy(reps = reps)) }, contentAlignment = Alignment.Center) {
                    Icon(Icons.Filled.Add, null, tint = c.accentLight, modifier = Modifier.size(12.dp))
                }
            }
            Box(Modifier.size(28.dp).clip(CircleShape).background(if (done) c.positive.copy(0.2f) else c.divider).clickable { done = !done; onUpdate(set.copy(isCompleted = done)) }, contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Check, null, tint = if (done) c.positive else c.textTertiary, modifier = Modifier.size(16.dp))
            }
            Box(Modifier.size(24.dp).clip(CircleShape).clickable(onClick = onDelete), contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.Close, null, tint = c.textTertiary, modifier = Modifier.size(13.dp))
            }
        }
    }
}

@Composable
private fun PastWorkoutCard(workout: com.fittrack.app.data.entity.Workout, onDelete: () -> Unit) {
    val fmt = remember { SimpleDateFormat("dd MMM · HH:mm", Locale.FRENCH) }
    val c = FitTrackTheme.colors
    Surface(shape = RoundedCornerShape(14.dp), color = c.card, modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(c.accentDim.copy(0.3f)), contentAlignment = Alignment.Center) {
                Icon(Icons.Filled.FitnessCenter, null, tint = c.accentLight, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(workout.name, fontWeight = FontWeight.SemiBold, color = c.textPrimary)
                Text(fmt.format(Date(workout.date)), fontSize = 12.sp, color = c.textSecondary)
            }
            if (workout.durationSeconds > 0) {
                Text("${workout.durationSeconds / 60}m", fontSize = 12.sp, color = c.accentLight, fontWeight = FontWeight.Medium)
                Spacer(Modifier.width(8.dp))
            }
            IconButton(onClick = onDelete, modifier = Modifier.size(32.dp)) {
                Icon(Icons.Filled.Delete, null, tint = c.textTertiary, modifier = Modifier.size(18.dp))
            }
        }
    }
}

private fun formatTime(s: Int): String {
    val h = s / 3600; val m = (s % 3600) / 60; val sec = s % 60
    return if (h > 0) String.format("%02d:%02d:%02d", h, m, sec) else String.format("%02d:%02d", m, sec)
}
