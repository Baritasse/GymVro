package com.fittrack.app.ui.progress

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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.fittrack.app.data.entity.BodyWeightEntry
import com.fittrack.app.data.entity.ExerciseSet
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.ProgressViewModel
import com.fittrack.app.viewmodel.WorkoutViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ProgressScreen(
    navController: NavController,
    vm: ProgressViewModel = hiltViewModel()
) {
    val weightEntries by vm.weightEntries.collectAsState()
    var showAddWeight by remember { mutableStateOf(false) }
    var selectedTab by remember { mutableIntStateOf(0) }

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
                    "Progression",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = FitTrackTheme.colors.textPrimary,
                    modifier = Modifier.weight(1f)
                )
                IconButton(
                    onClick = { showAddWeight = true },
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(FitTrackTheme.colors.accent)
                ) {
                    Icon(Icons.Filled.Add, null, tint = Color.White)
                }
            }

            Spacer(Modifier.height(12.dp))

            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.Transparent,
                contentColor = FitTrackTheme.colors.accent
            ) {
                listOf("Poids corps", "Séances").forEachIndexed { i, label ->
                    Tab(
                        selected = selectedTab == i,
                        onClick = { selectedTab = i },
                        text = {
                            Text(
                                label,
                                color = if (selectedTab == i) FitTrackTheme.colors.accentLight else FitTrackTheme.colors.textSecondary,
                                fontWeight = if (selectedTab == i) FontWeight.Bold else FontWeight.Normal
                            )
                        }
                    )
                }
            }
        }

        when (selectedTab) {
            0 -> WeightProgressTab(entries = weightEntries)
            1 -> WorkoutHistoryTab()
        }
    }

    if (showAddWeight) {
        AddWeightDialog(
            onConfirm = { kg -> vm.addWeightEntry(kg); showAddWeight = false },
            onDismiss = { showAddWeight = false }
        )
    }
}

// ── Weight Progress Tab ───────────────────────────────────────────────────────
@Composable
private fun WeightProgressTab(entries: List<BodyWeightEntry>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        if (entries.size >= 2) {
            val first = entries.lastOrNull()?.weightKg ?: 0f
            val last = entries.firstOrNull()?.weightKg ?: 0f
            val diff = last - first
            val diffText = if (diff >= 0) "+${String.format("%.1f", diff)} kg" else "${String.format("%.1f", diff)} kg"
            val diffColor = if (diff <= 0) FitTrackTheme.colors.positive else FitTrackTheme.colors.muscle

            // Summary card
            Surface(shape = RoundedCornerShape(18.dp), color = FitTrackTheme.colors.card) {
                Row(modifier = Modifier.padding(20.dp), horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    StatItem("${last.toInt()} kg", "Poids actuel", FitTrackTheme.colors.accentLight)
                    StatItem(diffText, "Évolution", diffColor)
                    StatItem("${entries.size}", "Mesures", FitTrackTheme.colors.blue)
                }
            }

            // Chart
            Text("Évolution du poids", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
            WeightChart(entries = entries.take(30).reversed())
        } else {
            Box(Modifier.fillMaxWidth().height(200.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(Icons.Filled.MonitorWeight, null, tint = FitTrackTheme.colors.textTertiary, modifier = Modifier.size(48.dp))
                    Spacer(Modifier.height(12.dp))
                    Text("Ajoutez au moins 2 mesures", color = FitTrackTheme.colors.textSecondary)
                    Text("pour voir le graphique", color = FitTrackTheme.colors.textTertiary, fontSize = 13.sp)
                }
            }
        }

        // Entry list
        Text("Historique", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
        entries.take(20).forEach { entry ->
            WeightEntryRow(entry)
        }

        Spacer(Modifier.height(80.dp))
    }
}

@Composable
private fun WeightChart(entries: List<BodyWeightEntry>) {
    val minV = entries.minOfOrNull { it.weightKg } ?: 0f
    val maxV = entries.maxOfOrNull { it.weightKg } ?: 100f
    val range = if (maxV - minV == 0f) 1f else maxV - minV

    Surface(shape = RoundedCornerShape(18.dp), color = FitTrackTheme.colors.card) {
        Column(modifier = Modifier.padding(16.dp)) {
            Canvas(modifier = Modifier.fillMaxWidth().height(160.dp)) {
                val w = size.width
                val h = size.height
                val padH = 20f

                if (entries.size < 2) return@Canvas

                val pts = entries.mapIndexed { i, e ->
                    val x = i * w / (entries.size - 1).toFloat()
                    val y = padH + ((1 - (e.weightKg - minV) / range) * (h - padH * 2))
                    Offset(x, y)
                }

                // Grid lines
                repeat(4) { row ->
                    val y = padH + row * (h - padH * 2) / 3
                    drawLine(Color(0xFF2A2A2A), Offset(0f, y), Offset(w, y), strokeWidth = 1f)
                }

                // Gradient fill
                val fillPath = Path().apply {
                    moveTo(pts.first().x, h)
                    pts.forEach { lineTo(it.x, it.y) }
                    lineTo(pts.last().x, h)
                    close()
                }
                drawPath(fillPath, brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFF3B82F6).copy(0.4f), Color.Transparent),
                    startY = 0f, endY = h
                ))

                // Line
                val linePath = Path().apply {
                    moveTo(pts[0].x, pts[0].y)
                    pts.drop(1).forEach { lineTo(it.x, it.y) }
                }
                drawPath(linePath, Color(0xFF3B82F6), style = androidx.compose.ui.graphics.drawscope.Stroke(
                    width = 2.5f, cap = StrokeCap.Round, join = StrokeJoin.Round
                ))

                // Dots
                pts.forEachIndexed { i, pt ->
                    if (i == 0 || i == pts.lastIndex) {
                        drawCircle(Color(0xFF3B82F6), 5f, pt)
                        drawCircle(Color.White, 2.5f, pt)
                    }
                }
            }

            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Min: ${String.format("%.1f", minV)} kg", fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
                Text("Max: ${String.format("%.1f", maxV)} kg", fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
            }
        }
    }
}

@Composable
private fun WeightEntryRow(entry: BodyWeightEntry) {
    val fmt = remember { SimpleDateFormat("dd MMM yyyy", Locale.FRENCH) }
    Surface(shape = RoundedCornerShape(12.dp), color = FitTrackTheme.colors.card, modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Filled.MonitorWeight, null, tint = FitTrackTheme.colors.blue, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(12.dp))
            Text(fmt.format(Date(entry.date)), color = FitTrackTheme.colors.textSecondary, modifier = Modifier.weight(1f))
            Text("${entry.weightKg} kg", fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
        }
    }
    Spacer(Modifier.height(6.dp))
}

@Composable
private fun StatItem(value: String, label: String, color: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, fontWeight = FontWeight.Bold, color = color, fontSize = 18.sp)
        Text(label, fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
    }
}

// ── Workout History Tab ───────────────────────────────────────────────────────
@Composable
private fun WorkoutHistoryTab(workoutVm: WorkoutViewModel = hiltViewModel()) {
    val workouts by workoutVm.allWorkouts.collectAsState()
    val fmt = remember { SimpleDateFormat("dd MMM yyyy · HH:mm", Locale.FRENCH) }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (workouts.isEmpty()) {
            item {
                Box(Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.FitnessCenter, null, tint = FitTrackTheme.colors.textTertiary, modifier = Modifier.size(48.dp))
                        Spacer(Modifier.height(12.dp))
                        Text("Aucune séance enregistrée", color = FitTrackTheme.colors.textSecondary)
                    }
                }
            }
        }
        items(workouts, key = { it.id }) { workout ->
            Surface(shape = RoundedCornerShape(14.dp), color = FitTrackTheme.colors.card, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(42.dp).clip(RoundedCornerShape(10.dp)).background(FitTrackTheme.colors.accentDim.copy(0.3f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.FitnessCenter, null, tint = FitTrackTheme.colors.accentLight, modifier = Modifier.size(24.dp))
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(workout.name, fontWeight = FontWeight.SemiBold, color = FitTrackTheme.colors.textPrimary)
                        Text(fmt.format(Date(workout.date)), fontSize = 12.sp, color = FitTrackTheme.colors.textSecondary)
                    }
                    Column(horizontalAlignment = Alignment.End) {
                        if (workout.durationSeconds > 0) {
                            Text(
                                "${workout.durationSeconds / 60} min",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = FitTrackTheme.colors.accentLight
                            )
                        }
                    }
                }
            }
        }
        item { Spacer(Modifier.height(80.dp)) }
    }
}

// ── Add Weight Dialog ─────────────────────────────────────────────────────────
@Composable
private fun AddWeightDialog(onConfirm: (Float) -> Unit, onDismiss: () -> Unit) {
    var value by remember { mutableStateOf("") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitTrackTheme.colors.card,
        title = { Text("Enregistrer le poids", color = FitTrackTheme.colors.textPrimary, fontWeight = FontWeight.Bold) },
        text = {
            OutlinedTextField(
                value = value,
                onValueChange = { value = it.filter { c -> c.isDigit() || c == '.' } },
                label = { Text("Poids (kg)") },
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FitTrackTheme.colors.accent,
                    unfocusedBorderColor = FitTrackTheme.colors.divider,
                    focusedTextColor = FitTrackTheme.colors.textPrimary,
                    unfocusedTextColor = FitTrackTheme.colors.textPrimary
                )
            )
        },
        confirmButton = {
            TextButton(onClick = { value.toFloatOrNull()?.let { onConfirm(it) } }) {
                Text("Enregistrer", color = FitTrackTheme.colors.accent, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler", color = FitTrackTheme.colors.textSecondary) }
        }
    )
}
