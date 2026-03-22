package com.fittrack.app.ui.onboarding

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.UserViewModel

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    vm: UserViewModel = hiltViewModel()
) {
    var name by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("male") }
    var height by remember { mutableStateOf("175") }
    var weight by remember { mutableStateOf("75") }
    var photoUri by remember { mutableStateOf<Uri?>(null) }
    var nameError by remember { mutableStateOf(false) }
    var page by remember { mutableIntStateOf(0) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        photoUri = uri
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(FitTrackTheme.colors.background, Color(0xFF0D0D1A))
                )
            )
    ) {
        // Décorations
        Box(
            modifier = Modifier
                .size(300.dp)
                .offset((-80).dp, (-80).dp)
                .background(
                    FitTrackTheme.colors.accentDim.copy(alpha = 0.15f),
                    CircleShape
                )
        )
        Box(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.BottomEnd)
                .offset(60.dp, 60.dp)
                .background(
                    FitTrackTheme.colors.blue.copy(alpha = 0.08f),
                    CircleShape
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(60.dp))

            // Logo / Icon
            Surface(
                shape = CircleShape,
                color = FitTrackTheme.colors.accentDim.copy(alpha = 0.3f),
                modifier = Modifier.size(80.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        Icons.Filled.FitnessCenter,
                        contentDescription = null,
                        tint = FitTrackTheme.colors.accentLight,
                        modifier = Modifier.size(44.dp)
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            Text(
                "Bienvenue sur FitTrack",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = FitTrackTheme.colors.textPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(8.dp))
            Text(
                "Configurez votre profil pour commencer",
                style = MaterialTheme.typography.bodyMedium,
                color = FitTrackTheme.colors.textSecondary,
                textAlign = TextAlign.Center
            )

            Spacer(Modifier.height(40.dp))

            // Photo de profil
            Box(contentAlignment = Alignment.BottomEnd) {
                Box(
                    modifier = Modifier
                        .size(100.dp)
                        .clip(CircleShape)
                        .background(FitTrackTheme.colors.card)
                        .border(2.dp, FitTrackTheme.colors.accent, CircleShape)
                        .clickable { launcher.launch("image/*") },
                    contentAlignment = Alignment.Center
                ) {
                    if (photoUri != null) {
                        AsyncImage(
                            model = photoUri,
                            contentDescription = "Photo de profil",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    } else {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(Icons.Filled.Person, null, tint = FitTrackTheme.colors.textSecondary, modifier = Modifier.size(36.dp))
                            Text("Photo", fontSize = 11.sp, color = FitTrackTheme.colors.textTertiary)
                        }
                    }
                }
                Surface(
                    shape = CircleShape,
                    color = FitTrackTheme.colors.accent,
                    modifier = Modifier
                        .size(28.dp)
                        .clickable { launcher.launch("image/*") }
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.Add, null, tint = Color.White, modifier = Modifier.size(16.dp))
                    }
                }
            }

            Spacer(Modifier.height(8.dp))
            Text("Photo optionnelle", fontSize = 12.sp, color = FitTrackTheme.colors.textTertiary)

            Spacer(Modifier.height(32.dp))

            // Nom
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Prénom *", style = MaterialTheme.typography.labelMedium, color = FitTrackTheme.colors.textSecondary)
                Spacer(Modifier.height(6.dp))
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it; nameError = false },
                    placeholder = { Text("Votre prénom") },
                    isError = nameError,
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    colors = onboardingFieldColors(),
                    leadingIcon = { Icon(Icons.Filled.Person, null, tint = FitTrackTheme.colors.accent) }
                )
                if (nameError) {
                    Text("Le prénom est obligatoire", color = MaterialTheme.colorScheme.error, fontSize = 12.sp)
                }
            }

            Spacer(Modifier.height(20.dp))

            // Sexe
            Column(modifier = Modifier.fillMaxWidth()) {
                Text("Sexe", style = MaterialTheme.typography.labelMedium, color = FitTrackTheme.colors.textSecondary)
                Spacer(Modifier.height(8.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GenderCard(
                        label = "Homme",
                        icon = Icons.Filled.Man,
                        selected = gender == "male",
                        onClick = { gender = "male" },
                        modifier = Modifier.weight(1f)
                    )
                    GenderCard(
                        label = "Femme",
                        icon = Icons.Filled.Woman,
                        selected = gender == "female",
                        onClick = { gender = "female" },
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            Spacer(Modifier.height(20.dp))

            // Taille & Poids
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("Taille (cm)", style = MaterialTheme.typography.labelMedium, color = FitTrackTheme.colors.textSecondary)
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(
                        value = height,
                        onValueChange = { height = it.filter { c -> c.isDigit() || c == '.' } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = onboardingFieldColors(),
                        leadingIcon = { Icon(Icons.Filled.Height, null, tint = FitTrackTheme.colors.accent) }
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text("Poids (kg)", style = MaterialTheme.typography.labelMedium, color = FitTrackTheme.colors.textSecondary)
                    Spacer(Modifier.height(6.dp))
                    OutlinedTextField(
                        value = weight,
                        onValueChange = { weight = it.filter { c -> c.isDigit() || c == '.' } },
                        singleLine = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = onboardingFieldColors(),
                        leadingIcon = { Icon(Icons.Filled.MonitorWeight, null, tint = FitTrackTheme.colors.accent) }
                    )
                }
            }

            Spacer(Modifier.height(40.dp))

            // Bouton
            Button(
                onClick = {
                    if (name.isBlank()) { nameError = true; return@Button }
                    vm.saveUser(
                        name = name.trim(),
                        gender = gender,
                        heightCm = height.toFloatOrNull() ?: 175f,
                        weightKg = weight.toFloatOrNull() ?: 75f,
                        photoPath = photoUri?.toString()
                    )
                    onComplete()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FitTrackTheme.colors.accent)
            ) {
                Text("Commencer", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Filled.ArrowForward, null)
            }

            Spacer(Modifier.height(40.dp))
        }
    }
}

@Composable
private fun GenderCard(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier) {
    val colors = FitTrackTheme.colors
    Surface(
        modifier = modifier
            .height(72.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(14.dp),
        color = if (selected) colors.accentDim.copy(alpha = 0.5f) else colors.card,
        border = BorderStroke(if (selected) 2.dp else 1.dp, if (selected) colors.accent else colors.divider)
    ) {
        Row(
            modifier = Modifier.fillMaxSize().padding(horizontal = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Icon(icon, null, tint = if (selected) colors.accentLight else colors.textSecondary, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(8.dp))
            Text(label, color = if (selected) colors.accentLight else colors.textSecondary, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
        }
    }
}

@Composable
private fun onboardingFieldColors() = OutlinedTextFieldDefaults.colors(
    focusedBorderColor = FitTrackTheme.colors.accent,
    unfocusedBorderColor = FitTrackTheme.colors.divider,
    focusedTextColor = FitTrackTheme.colors.textPrimary,
    unfocusedTextColor = FitTrackTheme.colors.textPrimary,
    cursorColor = FitTrackTheme.colors.accent,
    focusedContainerColor = FitTrackTheme.colors.card,
    unfocusedContainerColor = FitTrackTheme.colors.card,
    focusedPlaceholderColor = FitTrackTheme.colors.textTertiary,
    unfocusedPlaceholderColor = FitTrackTheme.colors.textTertiary
)
