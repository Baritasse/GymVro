package com.fittrack.app.ui.body

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.fittrack.app.ui.exercises.muscleColor
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.UserViewModel

@Composable
fun BodyMapScreen(
    navController: NavController,
    userVm: UserViewModel = hiltViewModel()
) {
    val user by userVm.user.collectAsState()
    val gender = user?.gender ?: "male"
    var selectedMuscles by remember { mutableStateOf<List<String>>(emptyList()) }

    val allMuscleGroups = listOf(
        "Poitrine", "Dos", "Épaules", "Biceps", "Triceps",
        "Quadriceps", "Ischios", "Fessiers", "Mollets",
        "Abdominaux", "Trapèzes", "Avant-bras", "Full Body"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
    ) {
        // ── Header ────────────────────────────────────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Filled.ArrowBack, null, tint = FitTrackTheme.colors.textPrimary)
            }
            Text(
                "Corps musculaire",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = FitTrackTheme.colors.textPrimary
            )
            Spacer(Modifier.weight(1f))
            if (selectedMuscles.isNotEmpty()) {
                TextButton(onClick = { selectedMuscles = emptyList() }) {
                    Text("Effacer", color = FitTrackTheme.colors.textSecondary, fontSize = 13.sp)
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth()) {
            // ── SVG Map ───────────────────────────────────────────────────────
            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(0.6f),
                contentAlignment = Alignment.Center
            ) {
                MuscleMapSvg(
                    highlightedMuscles = selectedMuscles,
                    gender = gender,
                    modifier = Modifier.fillMaxSize().padding(8.dp)
                )
            }
        }

        // ── Legend ────────────────────────────────────────────────────────────
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            LegendDot(FitTrackTheme.colors.muscle, "Muscle ciblé")
            LegendDot(FitTrackTheme.colors.textTertiary.copy(0.5f), "Repos")
        }

        HorizontalDivider(color = FitTrackTheme.colors.divider, modifier = Modifier.padding(vertical = 8.dp))

        Text(
            "Sélectionner un groupe",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = FitTrackTheme.colors.textPrimary,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)
        )

        // ── Muscle buttons ────────────────────────────────────────────────────
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            items(allMuscleGroups) { muscle ->
                val isSelected = selectedMuscles.contains(muscle)
                val mColor = muscleColor(muscle)
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = if (isSelected) mColor.copy(alpha = 0.25f) else FitTrackTheme.colors.card,
                    border = BorderStroke(
                        if (isSelected) 2.dp else 0.5.dp,
                        if (isSelected) mColor else FitTrackTheme.colors.divider
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable {
                            selectedMuscles = if (isSelected) {
                                selectedMuscles - muscle
                            } else {
                                selectedMuscles + muscle
                            }
                        }
                ) {
                    Column(
                        modifier = Modifier.padding(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            Modifier
                                .size(28.dp)
                                .clip(CircleShape)
                                .background(mColor.copy(0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(muscle.take(1), color = mColor, fontWeight = FontWeight.Bold, fontSize = 13.sp)
                        }
                        Spacer(Modifier.height(4.dp))
                        Text(
                            muscle,
                            fontSize = 11.sp,
                            color = if (isSelected) mColor else FitTrackTheme.colors.textSecondary,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                            maxLines = 1,
                            overflow = androidx.compose.ui.text.style.TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(Modifier.size(12.dp).clip(CircleShape).background(color))
        Text(label, fontSize = 12.sp, color = FitTrackTheme.colors.textSecondary)
    }
}
