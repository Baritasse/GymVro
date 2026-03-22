package com.fittrack.app.ui.dashboard

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import com.fittrack.app.data.entity.BodyWeightEntry
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.DashboardViewModel
import com.fittrack.app.viewmodel.UserViewModel
import java.text.SimpleDateFormat
import java.util.*
import kotlin.math.max

@Composable
fun DashboardScreen(
    onNavigateToProgress: () -> Unit,
    onNavigateToBodyMap: () -> Unit,
    dashVm: DashboardViewModel = hiltViewModel(),
    userVm: UserViewModel = hiltViewModel()
) {
    val user by userVm.user.collectAsState()
    val recentWorkouts by dashVm.recentWorkouts.collectAsState()
    val weightEntries by dashVm.weightEntries.collectAsState()
    val todayWater by dashVm.todayWater.collectAsState()
    val todayCalories by dashVm.todayCalories.collectAsState()
    val weeklyCount by dashVm.weeklyWorkoutCount.collectAsState()

    val dateStr = remember {
        SimpleDateFormat("EEEE d MMMM", Locale.FRENCH).format(Date()).replaceFirstChar { it.uppercase() }
    }

    var showCaloriesDialog by remember { mutableStateOf(false) }
    var showWeightDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // ── Header ────────────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            listOf(Color(0xFF0D0D1A), FitTrackTheme.colors.background)
                        )
                    )
                    .padding(horizontal = 24.dp, vertical = 32.dp)
                    .statusBarsPadding()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            "Bonjour ${user?.name ?: "Athlète"} 👋",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = FitTrackTheme.colors.textPrimary
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            dateStr,
                            style = MaterialTheme.typography.bodyMedium,
                            color = FitTrackTheme.colors.textSecondary
                        )
                    }
                    // Corps humain mini
                    Surface(
                        shape = CircleShape,
                        color = FitTrackTheme.colors.accentDim.copy(alpha = 0.3f),
                        modifier = Modifier
                            .size(48.dp)
                            .clickable { onNavigateToBodyMap() }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                Icons.Filled.AccessibilityNew,
                                null,
                                tint = FitTrackTheme.colors.accentLight,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }
            }

            // ── Weekly summary pill ───────────────────────────────────────────
            Row(
                modifier = Modifier.padding(horizontal = 24.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SummaryPill("$weeklyCount séances", "cette semaine", Icons.Filled.CalendarToday, FitTrackTheme.colors.accent)
                SummaryPill("${recentWorkouts.size}", "total séances", Icons.Filled.EmojiEvents, FitTrackTheme.colors.blue)
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Aperçu",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = FitTrackTheme.colors.textPrimary,
                modifier = Modifier.padding(horizontal = 24.dp)
            )

            Spacer(Modifier.height(16.dp))

            // ── Cards Grid ────────────────────────────────────────────────────
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Training card
                    TrainingCard(
                        workoutCount = recentWorkouts.size,
                        weeklyCount = weeklyCount,
                        modifier = Modifier.weight(1f),
                        onClick = onNavigateToProgress
                    )
                    // Nutrition (visual only)
                    NutritionCard(modifier = Modifier.weight(1f))
                }

                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    // Weight card
                    WeightCard(
                        entries = weightEntries,
                        currentWeight = user?.weightKg ?: 0f,
                        modifier = Modifier.weight(1f),
                        onClick = { showWeightDialog = true }
                    )
                    // Calories card
                    CaloriesCard(
                        kcal = todayCalories?.kcal ?: 0,
                        modifier = Modifier.weight(1f),
                        onClick = { showCaloriesDialog = true }
                    )
                }

                // Water - full width
                WaterCard(
                    glasses = todayWater?.glasses ?: 0,
                    onAdd = { dashVm.addWaterGlass() },
                    onRemove = { dashVm.removeWaterGlass() }
                )
            }

            Spacer(Modifier.height(24.dp))

            // ── Recent workouts ───────────────────────────────────────────────
            if (recentWorkouts.isNotEmpty()) {
                Text(
                    "Dernières séances",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = FitTrackTheme.colors.textPrimary,
                    modifier = Modifier.padding(horizontal = 24.dp)
                )
                Spacer(Modifier.height(12.dp))
                recentWorkouts.take(3).forEach { workout ->
                    RecentWorkoutRow(workout)
                }
            }

            Spacer(Modifier.height(100.dp))
        }
    }

    // ── Dialogs ───────────────────────────────────────────────────────────────
    if (showCaloriesDialog) {
        CaloriesInputDialog(
            current = todayCalories?.kcal ?: 0,
            onConfirm = { dashVm.setCalories(it); showCaloriesDialog = false },
            onDismiss = { showCaloriesDialog = false }
        )
    }
    if (showWeightDialog) {
        WeightInputDialog(
            current = user?.weightKg ?: 75f,
            onConfirm = { dashVm.addWeightEntry(it); showWeightDialog = false },
            onDismiss = { showWeightDialog = false }
        )
    }
}

// ── Summary pill ──────────────────────────────────────────────────────────────
@Composable
private fun SummaryPill(value: String, label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color) {
    Surface(
        shape = RoundedCornerShape(50.dp),
        color = color.copy(alpha = 0.12f),
        modifier = Modifier
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
            Text(value, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary, fontSize = 14.sp)
            Text(label, color = FitTrackTheme.colors.textSecondary, fontSize = 12.sp)
        }
    }
}

// ── Training Card ─────────────────────────────────────────────────────────────
@Composable
private fun TrainingCard(workoutCount: Int, weeklyCount: Int, modifier: Modifier, onClick: () -> Unit) {
    val colors = FitTrackTheme.colors
    DashCard(modifier = modifier, onClick = onClick) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(colors.accentDim.copy(0.5f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.FitnessCenter, null, tint = colors.accentLight, modifier = Modifier.size(20.dp))
                }
                Spacer(Modifier.weight(1f))
                Text("+${weeklyCount}", color = colors.positive, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.height(12.dp))
            Text("Training", style = MaterialTheme.typography.labelMedium, color = colors.textSecondary)
            Spacer(Modifier.height(4.dp))
            Text("$workoutCount séances", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = colors.textPrimary)
            Spacer(Modifier.height(12.dp))
            // Mini bar chart
            MiniBarChart(weeklyCount = weeklyCount, color = colors.accent)
        }
    }
}

// ── Mini Bar Chart ────────────────────────────────────────────────────────────
@Composable
private fun MiniBarChart(weeklyCount: Int, color: Color) {
    val bars = listOf(2, 3, 1, 4, weeklyCount.coerceAtMost(7), 3, 5)
    val maxVal = bars.max().toFloat()
    Canvas(modifier = Modifier.fillMaxWidth().height(48.dp)) {
        val barWidth = size.width / (bars.size * 2f)
        bars.forEachIndexed { i, v ->
            val barH = (v / maxVal) * size.height * 0.9f
            val x = i * barWidth * 2f + barWidth * 0.5f
            drawRoundRect(
                color = if (i == bars.lastIndex) color else color.copy(alpha = 0.4f),
                topLeft = Offset(x, size.height - barH),
                size = androidx.compose.ui.geometry.Size(barWidth, barH),
                cornerRadius = androidx.compose.ui.geometry.CornerRadius(4f, 4f)
            )
        }
    }
}

// ── Nutrition Card (visual only) ──────────────────────────────────────────────
@Composable
private fun NutritionCard(modifier: Modifier) {
    val colors = FitTrackTheme.colors
    DashCard(modifier = modifier, onClick = {}) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFF16A34A).copy(0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.Restaurant, null, tint = Color(0xFF4ADE80), modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("Nutrition", style = MaterialTheme.typography.labelMedium, color = colors.textSecondary)
            Spacer(Modifier.height(4.dp))
            Text("Bientôt", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = colors.textPrimary)
            Spacer(Modifier.height(12.dp))
            // Donut chart placeholder
            Canvas(modifier = Modifier.size(56.dp).align(Alignment.CenterHorizontally)) {
                val stroke = androidx.compose.ui.graphics.drawscope.Stroke(width = 8f)
                drawArc(Color(0xFF4ADE80), -90f, 216f, false, style = stroke)
                drawArc(Color(0xFFFBBF24), 126f, 90f, false, style = stroke)
                drawArc(Color(0xFFF87171), 216f, 54f, false, style = stroke)
            }
        }
    }
}

// ── Weight Card ───────────────────────────────────────────────────────────────
@Composable
private fun WeightCard(entries: List<BodyWeightEntry>, currentWeight: Float, modifier: Modifier, onClick: () -> Unit) {
    val colors = FitTrackTheme.colors
    DashCard(modifier = modifier, onClick = onClick) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(colors.blue.copy(0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Filled.MonitorWeight, null, tint = colors.blue, modifier = Modifier.size(20.dp))
                }
            }
            Spacer(Modifier.height(12.dp))
            Text("Poids", style = MaterialTheme.typography.labelMedium, color = colors.textSecondary)
            Spacer(Modifier.height(4.dp))
            Text("${currentWeight.toInt()} kg", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = colors.textPrimary)
            Spacer(Modifier.height(12.dp))
            // Line chart
            if (entries.isNotEmpty()) {
                MiniLineChart(values = entries.map { it.weightKg }, color = colors.blue)
            } else {
                Text("Appuyez pour ajouter", fontSize = 11.sp, color = colors.textTertiary)
            }
        }
    }
}

@Composable
private fun MiniLineChart(values: List<Float>, color: Color) {
    if (values.size < 2) return
    val minV = values.min()
    val maxV = values.max()
    Canvas(modifier = Modifier.fillMaxWidth().height(40.dp)) {
        val w = size.width
        val h = size.height
        val range = if (maxV - minV == 0f) 1f else maxV - minV
        val pts = values.mapIndexed { i, v ->
            val x = i * w / (values.size - 1)
            val y = h - ((v - minV) / range) * h * 0.85f - h * 0.075f
            Offset(x, y)
        }
        val path = Path().apply {
            moveTo(pts[0].x, pts[0].y)
            pts.drop(1).forEach { lineTo(it.x, it.y) }
        }
        drawPath(path, color = color, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.5f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        pts.lastOrNull()?.let {
            drawCircle(color, radius = 4f, center = it)
        }
    }
}

// ── Calories Card ─────────────────────────────────────────────────────────────
@Composable
private fun CaloriesCard(kcal: Int, modifier: Modifier, onClick: () -> Unit) {
    val colors = FitTrackTheme.colors
    DashCard(modifier = modifier, onClick = onClick) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(colors.warning.copy(0.2f))
                    .align(Alignment.Start),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.LocalFireDepartment, null, tint = colors.warning, modifier = Modifier.size(20.dp))
            }
            Spacer(Modifier.height(8.dp))
            Text("Calories", style = MaterialTheme.typography.labelMedium, color = colors.textSecondary, modifier = Modifier.align(Alignment.Start))
            Spacer(Modifier.height(8.dp))
            Box(contentAlignment = Alignment.Center, modifier = Modifier.size(72.dp)) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val sweep = (kcal.toFloat() / 2500f * 360f).coerceAtMost(360f)
                    drawArc(colors.divider, 0f, 360f, false, style = androidx.compose.ui.graphics.drawscope.Stroke(8f))
                    if (sweep > 0) drawArc(colors.warning, -90f, sweep, false, style = androidx.compose.ui.graphics.drawscope.Stroke(8f, cap = StrokeCap.Round))
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("$kcal", fontWeight = FontWeight.Bold, fontSize = 14.sp, color = colors.textPrimary)
                    Text("kcal", fontSize = 9.sp, color = colors.textTertiary)
                }
            }
        }
    }
}

// ── Water Card ────────────────────────────────────────────────────────────────
@Composable
private fun WaterCard(glasses: Int, onAdd: () -> Unit, onRemove: () -> Unit) {
    val colors = FitTrackTheme.colors
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = colors.card
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                Modifier
                    .size(44.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0EA5E9).copy(0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.WaterDrop, null, tint = Color(0xFF38BDF8), modifier = Modifier.size(26.dp))
            }
            Spacer(Modifier.width(16.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Eau", style = MaterialTheme.typography.labelMedium, color = colors.textSecondary)
                Text(
                    "$glasses / 8 verres",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = colors.textPrimary
                )
                Spacer(Modifier.height(6.dp))
                LinearProgressIndicator(
                    progress = { (glasses / 8f).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = Color(0xFF38BDF8),
                    trackColor = colors.divider
                )
            }
            Spacer(Modifier.width(12.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(colors.cardAlt)
                ) {
                    Icon(Icons.Filled.Remove, null, tint = colors.textSecondary, modifier = Modifier.size(18.dp))
                }
                IconButton(
                    onClick = onAdd,
                    modifier = Modifier
                        .size(36.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF0EA5E9).copy(0.25f))
                ) {
                    Icon(Icons.Filled.Add, null, tint = Color(0xFF38BDF8), modifier = Modifier.size(18.dp))
                }
            }
        }
    }
}

// ── Generic dash card ─────────────────────────────────────────────────────────
@Composable
private fun DashCard(modifier: Modifier = Modifier, onClick: () -> Unit, content: @Composable ColumnScope.() -> Unit) {
    Surface(
        modifier = modifier.clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = FitTrackTheme.colors.card
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

// ── Recent Workout Row ────────────────────────────────────────────────────────
@Composable
private fun RecentWorkoutRow(workout: com.fittrack.app.data.entity.Workout) {
    val colors = FitTrackTheme.colors
    val dateStr = remember(workout.date) {
        SimpleDateFormat("dd MMM", Locale.FRENCH).format(Date(workout.date))
    }
    Surface(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 4.dp),
        shape = RoundedCornerShape(14.dp),
        color = colors.card
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier.size(40.dp).clip(RoundedCornerShape(10.dp)).background(colors.accentDim.copy(0.3f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Filled.FitnessCenter, null, tint = colors.accentLight, modifier = Modifier.size(22.dp))
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(workout.name, fontWeight = FontWeight.SemiBold, color = colors.textPrimary)
                Text(dateStr, fontSize = 12.sp, color = colors.textSecondary)
            }
            if (workout.durationSeconds > 0) {
                Text(
                    "${workout.durationSeconds / 60} min",
                    fontSize = 12.sp,
                    color = colors.textTertiary
                )
            }
        }
    }
}

// ── Dialogs ───────────────────────────────────────────────────────────────────
@Composable
private fun CaloriesInputDialog(current: Int, onConfirm: (Int) -> Unit, onDismiss: () -> Unit) {
    var value by remember { mutableStateOf(if (current > 0) "$current" else "") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitTrackTheme.colors.card,
        title = { Text("Calories du jour", color = FitTrackTheme.colors.textPrimary) },
        text = {
            OutlinedTextField(
                value = value,
                onValueChange = { value = it.filter { c -> c.isDigit() } },
                label = { Text("kcal") },
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Number),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FitTrackTheme.colors.accent,
                    unfocusedBorderColor = FitTrackTheme.colors.divider,
                    focusedTextColor = FitTrackTheme.colors.textPrimary,
                    unfocusedTextColor = FitTrackTheme.colors.textPrimary
                )
            )
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(value.toIntOrNull() ?: current) }) {
                Text("Confirmer", color = FitTrackTheme.colors.accent)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler", color = FitTrackTheme.colors.textSecondary) }
        }
    )
}

@Composable
private fun WeightInputDialog(current: Float, onConfirm: (Float) -> Unit, onDismiss: () -> Unit) {
    var value by remember { mutableStateOf("$current") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = FitTrackTheme.colors.card,
        title = { Text("Ajouter une mesure", color = FitTrackTheme.colors.textPrimary) },
        text = {
            OutlinedTextField(
                value = value,
                onValueChange = { value = it.filter { c -> c.isDigit() || c == '.' } },
                label = { Text("Poids (kg)") },
                singleLine = true,
                keyboardOptions = androidx.compose.foundation.text.KeyboardOptions(keyboardType = androidx.compose.ui.text.input.KeyboardType.Decimal),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = FitTrackTheme.colors.accent,
                    unfocusedBorderColor = FitTrackTheme.colors.divider,
                    focusedTextColor = FitTrackTheme.colors.textPrimary,
                    unfocusedTextColor = FitTrackTheme.colors.textPrimary
                )
            )
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(value.toFloatOrNull() ?: current) }) {
                Text("Confirmer", color = FitTrackTheme.colors.accent)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Annuler", color = FitTrackTheme.colors.textSecondary) }
        }
    )
}
