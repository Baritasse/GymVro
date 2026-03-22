package com.fittrack.app.ui.settings

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.*
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.fittrack.app.ui.theme.FitTrackTheme
import com.fittrack.app.viewmodel.UserViewModel

@Composable
fun SettingsScreen(
    navController: NavController,
    vm: UserViewModel = hiltViewModel()
) {
    val user by vm.user.collectAsState()
    var name by remember(user) { mutableStateOf(user?.name ?: "") }
    var gender by remember(user) { mutableStateOf(user?.gender ?: "male") }
    var height by remember(user) { mutableStateOf(user?.heightCm?.toInt()?.toString() ?: "175") }
    var weight by remember(user) { mutableStateOf(user?.weightKg?.toString() ?: "75") }
    var photoUri by remember(user) { mutableStateOf<Uri?>(user?.photoPath?.let { Uri.parse(it) }) }
    var saved by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        photoUri = uri
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FitTrackTheme.colors.background)
            .verticalScroll(rememberScrollState())
    ) {
        // ── Header ────────────────────────────────────────────────────────────
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(listOf(Color(0xFF0D0D1A), FitTrackTheme.colors.background))
                )
                .statusBarsPadding()
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                // Avatar
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        modifier = Modifier
                            .size(90.dp)
                            .clip(CircleShape)
                            .background(FitTrackTheme.colors.card)
                            .border(2.dp, FitTrackTheme.colors.accent, CircleShape)
                            .clickable { launcher.launch("image/*") },
                        contentAlignment = Alignment.Center
                    ) {
                        if (photoUri != null) {
                            AsyncImage(model = photoUri, contentDescription = null, contentScale = ContentScale.Crop, modifier = Modifier.fillMaxSize())
                        } else {
                            Icon(Icons.Filled.Person, null, tint = FitTrackTheme.colors.textSecondary, modifier = Modifier.size(40.dp))
                        }
                    }
                    Surface(
                        shape = CircleShape,
                        color = FitTrackTheme.colors.accent,
                        modifier = Modifier.size(26.dp).clickable { launcher.launch("image/*") }
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(Icons.Filled.CameraAlt, null, tint = Color.White, modifier = Modifier.size(14.dp))
                        }
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(user?.name ?: "Profil", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = FitTrackTheme.colors.textPrimary)
            }
        }

        // ── Form ──────────────────────────────────────────────────────────────
        Column(modifier = Modifier.padding(horizontal = 20.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            SectionLabel("Informations personnelles")

            // Name
            SettingsField(
                value = name,
                onValueChange = { name = it },
                label = "Prénom",
                icon = Icons.Filled.Person
            )

            // Gender
            Column {
                Text("Sexe", style = MaterialTheme.typography.labelMedium, color = FitTrackTheme.colors.textSecondary)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    GenderOption("Homme", Icons.Filled.Man, gender == "male", { gender = "male" }, Modifier.weight(1f))
                    GenderOption("Femme", Icons.Filled.Woman, gender == "female", { gender = "female" }, Modifier.weight(1f))
                }
            }

            // Height & Weight
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Column(modifier = Modifier.weight(1f)) {
                    SettingsField(
                        value = height,
                        onValueChange = { height = it.filter { c -> c.isDigit() } },
                        label = "Taille (cm)",
                        icon = Icons.Filled.Height,
                        keyboardType = KeyboardType.Number
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    SettingsField(
                        value = weight,
                        onValueChange = { weight = it.filter { c -> c.isDigit() || c == '.' } },
                        label = "Poids (kg)",
                        icon = Icons.Filled.MonitorWeight,
                        keyboardType = KeyboardType.Decimal
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // Save button
            Button(
                onClick = {
                    if (name.isNotBlank()) {
                        vm.saveUser(
                            name = name.trim(),
                            gender = gender,
                            heightCm = height.toFloatOrNull() ?: 175f,
                            weightKg = weight.toFloatOrNull() ?: 75f,
                            photoPath = photoUri?.toString()
                        )
                        saved = true
                    }
                },
                modifier = Modifier.fillMaxWidth().height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = FitTrackTheme.colors.accent)
            ) {
                Icon(if (saved) Icons.Filled.Check else Icons.Filled.Save, null)
                Spacer(Modifier.width(8.dp))
                Text(if (saved) "Sauvegardé !" else "Enregistrer", fontWeight = FontWeight.Bold, fontSize = 15.sp)
            }

            Spacer(Modifier.height(24.dp))

            // App info section
            SectionLabel("À propos")
            Surface(shape = RoundedCornerShape(16.dp), color = FitTrackTheme.colors.card) {
                Column(modifier = Modifier.fillMaxWidth()) {
                    InfoRow("Version", "1.0.0", Icons.Filled.Info)
                    HorizontalDivider(color = FitTrackTheme.colors.divider, thickness = 0.5.dp)
                    InfoRow("Mode", "100% Hors-ligne", Icons.Filled.WifiOff)
                    HorizontalDivider(color = FitTrackTheme.colors.divider, thickness = 0.5.dp)
                    InfoRow("Exercices", "50+ prédéfinis", Icons.Filled.FitnessCenter)
                }
            }

            Spacer(Modifier.height(80.dp))
        }
    }
}

@Composable
private fun SectionLabel(text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, color = FitTrackTheme.colors.accentLight, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp))
}

@Composable
private fun SettingsField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        leadingIcon = { Icon(icon, null, tint = FitTrackTheme.colors.accent) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = FitTrackTheme.colors.accent,
            unfocusedBorderColor = FitTrackTheme.colors.divider,
            focusedContainerColor = FitTrackTheme.colors.card,
            unfocusedContainerColor = FitTrackTheme.colors.card,
            focusedTextColor = FitTrackTheme.colors.textPrimary,
            unfocusedTextColor = FitTrackTheme.colors.textPrimary,
            focusedLabelColor = FitTrackTheme.colors.accent,
            unfocusedLabelColor = FitTrackTheme.colors.textSecondary
        )
    )
}

@Composable
private fun GenderOption(label: String, icon: androidx.compose.ui.graphics.vector.ImageVector, selected: Boolean, onClick: () -> Unit, modifier: Modifier) {
    Surface(
        modifier = modifier.height(56.dp).clickable(onClick = onClick),
        shape = RoundedCornerShape(12.dp),
        color = if (selected) FitTrackTheme.colors.accentDim.copy(0.4f) else FitTrackTheme.colors.card,
        border = BorderStroke(if (selected) 2.dp else 0.5.dp, if (selected) FitTrackTheme.colors.accent else FitTrackTheme.colors.divider)
    ) {
        Row(Modifier.fillMaxSize().padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Icon(icon, null, tint = if (selected) FitTrackTheme.colors.accentLight else FitTrackTheme.colors.textSecondary, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(6.dp))
            Text(label, color = if (selected) FitTrackTheme.colors.accentLight else FitTrackTheme.colors.textSecondary, fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal)
        }
    }
}

@Composable
private fun InfoRow(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 14.dp), verticalAlignment = Alignment.CenterVertically) {
        Icon(icon, null, tint = FitTrackTheme.colors.accentLight, modifier = Modifier.size(20.dp))
        Spacer(Modifier.width(12.dp))
        Text(label, color = FitTrackTheme.colors.textPrimary, modifier = Modifier.weight(1f))
        Text(value, color = FitTrackTheme.colors.textSecondary, fontSize = 13.sp)
    }
}
