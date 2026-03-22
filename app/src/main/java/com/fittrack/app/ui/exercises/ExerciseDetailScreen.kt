package com.fittrack.app.ui.exercises

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.fittrack.app.data.entity.ExerciseSet
import com.fittrack.app.ui.body.MuscleMapSvg
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.ExerciseViewModel
import com.fittrack.app.viewmodel.WorkoutViewModel
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun ExerciseDetailScreen(
    exerciseId: Long,
    navController: NavController,
    vm: ExerciseViewModel = hiltViewModel(),
    workoutVm: WorkoutViewModel = hiltViewModel()
) {
    LaunchedEffect(exerciseId) { vm.selectExercise(exerciseId) }
    val exercise by vm.selectedExercise.collectAsState()
    val sets by workoutVm.getSetsForExercise(exerciseId).collectAsState(initial = emptyList())
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("Description", "Historique", "Statistiques")
    val suggestion = remember(sets) { workoutVm.getProgressionSuggestion(sets) }

    if (exercise == null) {
        Box(Modifier.fillMaxSize().background(FitTrackTheme.colors.background), contentAlignment = Alignment.Center) {
            CircularProgressIndicator(color = FitTrackTheme.colors.accent)
        }
        return
    }

    val ex = exercise!!

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
    ) {
        // ── Top bar ───────────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, null, tint = FitTrackTheme.colors.textPrimary)
            }
            Spacer(Modifier.width(8.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(ex.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
                Text(ex.muscleGroup, style = MaterialTheme.typography.bodySmall, color = FitTrackTheme.colors.accentLight)
            }
        }

        // ── Muscle map preview ────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .background(FitTrackTheme.colors.surface)
                .padding(8.dp),
            contentAlignment = Alignment.Center
        ) {
            MuscleMapSvg(
                highlightedMuscles = listOf(ex.muscleGroup) + ex.secondaryMuscles.split(",").filter { it.isNotBlank() },
                gender = "male",
                modifier = Modifier.height(144.dp)
            )
        }

        // ── Tags ─────────────────────────────────────────────────────────────
        Row(modifier = Modifier.padding(16.dp, 8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MuscleTag(ex.muscleGroup, FitTrackTheme.colors.accent)
            if (ex.isBodyweight) MuscleTag("Poids du corps", FitTrackTheme.colors.positive)
            ex.secondaryMuscles.split(",").filter { it.isNotBlank() }.take(2).forEach {
                MuscleTag(it.trim(), FitTrackTheme.colors.textTertiary)
            }
        }

        // ── Tabs ──────────────────────────────────────────────────────────────
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = FitTrackTheme.colors.surface,
            contentColor = FitTrackTheme.colors.accent,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = FitTrackTheme.colors.accent
                )
            }
        ) {
            tabs.forEachIndexed { i, tab ->
                Tab(
                    selected = selectedTab == i,
                    onClick = { selectedTab = i },
                    text = {
                        Text(
                            tab,
                            color = if (selectedTab == i) FitTrackTheme.colors.accentLight else FitTrackTheme.colors.textSecondary,
                            fontWeight = if (selectedTab == i) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        when (selectedTab) {
            0 -> DescriptionTab(ex.description)
            1 -> HistoryTab(sets)
            2 -> StatsTab(sets, suggestion)
        }
    }
}

@Composable
private fun DescriptionTab(description: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Text("Comment réaliser l'exercice", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
        Spacer(Modifier.height(12.dp))
        if (description.isNotBlank()) {
            Text(description, style = MaterialTheme.typography.bodyMedium, color = FitTrackTheme.colors.textSecondary, lineHeight = 22.sp)
        } else {
            Text("Aucune description disponible.", color = FitTrackTheme.colors.textTertiary)
        }
        Spacer(Modifier.height(24.dp))
        Surface(shape = RoundedCornerShape(14.dp), color = FitTrackTheme.colors.accentDim.copy(0.2f)) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                Icon(Icons.Filled.Lightbulb, null, tint = FitTrackTheme.colors.accentLight, modifier = Modifier.size(20.dp))
                Spacer(Modifier.width(12.dp))
                Text(
                    "Concentrez-vous sur la qualité du mouvement plutôt que sur la charge. Une bonne technique prévient les blessures.",
                    color = FitTrackTheme.colors.textSecondary,
                    fontSize = 13.sp,
                    lineHeight = 20.sp
                )
            }
        }
    }
}

@Composable
private fun HistoryTab(sets: List<ExerciseSet>) {
    if (sets.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Icon(Icons.Filled.History, null, tint = FitTrackTheme.colors.textTertiary, modifier = Modifier.size(48.dp))
                Spacer(Modifier.height(12.dp))
                Text("Aucune séance enregistrée", color = FitTrackTheme.colors.textSecondary)
                Text("Faites cet exercice pour voir l'historique.", color = FitTrackTheme.colors.textTertiary, fontSize = 13.sp)
            }
        }
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        items(sets.reversed().take(20)) { set ->
            Surface(shape = RoundedCornerShape(12.dp), color = FitTrackTheme.colors.card, modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        Modifier.size(36.dp).clip(CircleShape).background(FitTrackTheme.colors.accentDim.copy(0.3f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("S${set.setNumber}", fontSize = 12.sp, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.accentLight)
                    }
                    Spacer(Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("${set.reps} reps × ${set.weightKg} kg", fontWeight = FontWeight.SemiBold, color = FitTrackTheme.colors.textPrimary)
                        if (set.durationSeconds > 0) {
                            Text("${set.durationSeconds}s", fontSize = 12.sp, color = FitTrackTheme.colors.textSecondary)
                        }
                    }
                    Text(
                        "${(set.weightKg * set.reps).toInt()} kg vol.",
                        fontSize = 12.sp,
                        color = FitTrackTheme.colors.textTertiary
                    )
                }
            }
        }
    }
}

@Composable
private fun StatsTab(sets: List<ExerciseSet>, suggestion: String) {
    if (sets.isEmpty()) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Aucune donnée disponible.", color = FitTrackTheme.colors.textSecondary)
        }
        return
    }
    val maxWeight = sets.maxOfOrNull { it.weightKg } ?: 0f
    val totalVolume = sets.sumOf { (it.weightKg * it.reps).toDouble() }.toFloat()
    val maxReps = sets.maxOfOrNull { it.reps } ?: 0

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Stats cards
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            StatCard("Poids max", "${maxWeight} kg", Icons.Filled.FitnessCenter, modifier = Modifier.weight(1f))
            StatCard("Volume total", "${totalVolume.toInt()} kg", Icons.Filled.BarChart, modifier = Modifier.weight(1f))
            StatCard("Reps max", "$maxReps", Icons.Filled.Repeat, modifier = Modifier.weight(1f))
        }

        // Weight progression chart
        Text("Progression du poids", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
        val weights = sets.map { it.weightKg }
        if (weights.size >= 2) {
            ProgressChart(values = weights, color = FitTrackTheme.colors.accent, label = "kg")
        }

        // Reps progression
        Text("Progression des répétitions", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
        val reps = sets.map { it.reps.toFloat() }
        if (reps.size >= 2) {
            ProgressChart(values = reps, color = FitTrackTheme.colors.blue, label = "reps")
        }

        // Suggestion
        Surface(shape = RoundedCornerShape(14.dp), color = FitTrackTheme.colors.card) {
            Row(modifier = Modifier.padding(16.dp)) {
                Icon(Icons.Filled.Psychology, null, tint = FitTrackTheme.colors.accentLight, modifier = Modifier.size(22.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Suggestion IA", fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary, fontSize = 13.sp)
                    Spacer(Modifier.height(4.dp))
                    Text(suggestion, color = FitTrackTheme.colors.textSecondary, fontSize = 13.sp, lineHeight = 20.sp)
                }
            }
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier = Modifier) {
    Surface(modifier = modifier, shape = RoundedCornerShape(14.dp), color = FitTrackTheme.colors.card) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(icon, null, tint = FitTrackTheme.colors.accentLight, modifier = Modifier.size(20.dp))
            Spacer(Modifier.height(6.dp))
            Text(value, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary, fontSize = 15.sp)
            Text(label, fontSize = 10.sp, color = FitTrackTheme.colors.textSecondary)
        }
    }
}

@Composable
private fun ProgressChart(values: List<Float>, color: Color, label: String) {
    val minV = values.min()
    val maxV = values.max()
    Surface(shape = RoundedCornerShape(14.dp), color = FitTrackTheme.colors.card) {
        Column(modifier = Modifier.padding(16.dp)) {
            Canvas(modifier = Modifier.fillMaxWidth().height(80.dp)) {
                val w = size.width
                val h = size.height
                val range = if (maxV - minV == 0f) 1f else maxV - minV
                val pts = values.takeLast(12).mapIndexed { i, v ->
                    val x = i * w / (values.size.coerceAtLeast(2) - 1).toFloat()
                    val y = h - ((v - minV) / range) * h * 0.85f - h * 0.075f
                    Offset(x, y)
                }
                // Fill
                if (pts.size >= 2) {
                    val fillPath = Path().apply {
                        moveTo(pts.first().x, h)
                        pts.forEach { lineTo(it.x, it.y) }
                        lineTo(pts.last().x, h)
                        close()
                    }
                    drawPath(fillPath, Brush.verticalGradient(listOf(color.copy(0.3f), Color.Transparent)))
                    val linePath = Path().apply {
                        moveTo(pts[0].x, pts[0].y)
                        pts.drop(1).forEach { lineTo(it.x, it.y) }
                    }
                    drawPath(linePath, color, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 2.5f, cap = StrokeCap.Round))
                    pts.forEach { drawCircle(color, 4f, it) }
                }
            }
            Spacer(Modifier.height(4.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Min: ${minV.toInt()} $label", fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
                Text("Max: ${maxV.toInt()} $label", fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
            }
        }
    }
}

@Composable
private fun MuscleTag(label: String, color: Color) {
    Surface(shape = RoundedCornerShape(8.dp), color = color.copy(alpha = 0.15f)) {
        Text(label, fontSize = 11.sp, color = color, fontWeight = FontWeight.Medium, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
    }
}
