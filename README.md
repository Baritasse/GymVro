# 💪 FitTrack — Application Android de Musculation

> Application mobile Android complète pour le suivi de musculation.  
> **100% offline · Kotlin · Jetpack Compose · MVVM · Room · Hilt**

---

## 📱 Fonctionnalités

| Écran | Contenu |
|-------|---------|
| **Onboarding** | Nom, photo de profil, sexe, taille, poids |
| **Dashboard** | Cartes : Training, Nutrition (visuelle), Poids, Calories, Eau |
| **Exercices** | 50+ exercices pré-remplis + création personnalisée, recherche, filtres |
| **Séance** | Chronomètre, séries/reps/poids avec +/−, complétion de série |
| **Détail exercice** | Description · Historique · Statistiques + suggestion IA offline |
| **Corps humain** | SVG interactif homme/femme, muscles colorés en rouge |
| **Progression** | Graphiques poids corporel + historique séances |
| **Paramètres** | Modifier profil complet |

---

## 🚀 Installation — Étape par étape

### Prérequis

#### 1. Java 17
```bash
# Ubuntu/Debian
sudo apt update && sudo apt install openjdk-17-jdk -y
java -version   # → openjdk 17...

# macOS (Homebrew)
brew install openjdk@17

# Windows : télécharger sur https://adoptium.net/
```

#### 2. Android Studio (recommandé)
Télécharger **Android Studio Hedgehog 2023.1.1** ou supérieur :  
👉 https://developer.android.com/studio

Lors de la première ouverture :
- Installer le **Android SDK** (API 35 = Android 15)
- Installer **Build-Tools 35.0.0**
- Installer un émulateur ou connecter un vrai téléphone

#### 3. SDK seul (sans Android Studio — optionnel)
```bash
# Linux
wget https://dl.google.com/android/repository/commandlinetools-linux-latest.zip
unzip commandlinetools-linux-latest.zip -d ~/android-sdk
export ANDROID_HOME=~/android-sdk
~/android-sdk/cmdline-tools/bin/sdkmanager "platforms;android-35" "build-tools;35.0.0"
```

---

## 📂 Ouvrir le projet

### Option A — Android Studio (recommandé)

1. Lancer Android Studio
2. **File → Open** → sélectionner le dossier `FitTrack`
3. Attendre la synchronisation Gradle (~2 min la première fois)
4. Si erreur SDK : **File → Project Structure → SDK Location** → pointer vers votre SDK

### Option B — VS Code + Extension Android

1. Installer l'extension **Android iOS Emulator** dans VS Code
2. Installer l'extension **Kotlin** (fournisseur : JetBrains)
3. Ouvrir le dossier `FitTrack` dans VS Code
4. Terminal intégré :
```bash
./gradlew assembleDebug
```

---

## 🔨 Compiler et lancer

### Sur émulateur (Android Studio)
```
▶ Cliquer sur le bouton Run (triangle vert)
   ou Shift+F10
```

### Via ligne de commande
```bash
cd FitTrack

# Compiler en mode debug
./gradlew assembleDebug

# L'APK se trouve ici :
# app/build/outputs/apk/debug/app-debug.apk

# Installer sur un device connecté (USB debug activé)
./gradlew installDebug

# Compiler en release (nécessite une keystore)
./gradlew assembleRelease
```

### Activer le débogage USB sur Android
```
Paramètres → À propos du téléphone
→ Appuyer 7 fois sur "Numéro de version"
→ Paramètres → Options développeur → Débogage USB : ON
```

---

## 🏗️ Architecture du projet

```
FitTrack/
├── app/
│   ├── build.gradle.kts              # Dépendances de l'app
│   └── src/main/
│       ├── AndroidManifest.xml
│       └── java/com/fittrack/app/
│           ├── FitTrackApp.kt         # Application Hilt
│           ├── MainActivity.kt        # Point d'entrée
│           │
│           ├── data/
│           │   ├── entity/            # Entités Room (User, Exercise, Workout...)
│           │   ├── dao/               # Data Access Objects
│           │   ├── database/          # FitTrackDatabase + 50 exercices
│           │   └── repository/        # Repository pattern
│           │
│           ├── di/
│           │   └── DatabaseModule.kt  # Injection Hilt
│           │
│           ├── viewmodel/
│           │   ├── UserViewModel.kt
│           │   ├── DashboardViewModel.kt
│           │   ├── ExerciseViewModel.kt
│           │   ├── WorkoutViewModel.kt
│           │   └── ProgressViewModel.kt
│           │
│           └── ui/
│               ├── theme/             # Thème sombre (violet/bleu/rouge)
│               ├── navigation/        # NavGraph
│               ├── main/              # Barre navigation
│               ├── onboarding/        # Écran profil initial
│               ├── dashboard/         # Dashboard avec cartes
│               ├── exercises/         # Liste + détail exercice
│               ├── workout/           # Création de séance
│               ├── body/              # Schéma corps SVG
│               ├── progress/          # Graphiques progression
│               └── settings/          # Paramètres profil
│
├── gradle/
│   ├── libs.versions.toml            # Versions centralisées
│   └── wrapper/
├── build.gradle.kts                  # Build root
└── settings.gradle.kts
```

---

## 🗄️ Base de données Room

### Entités

| Table | Champs principaux |
|-------|-------------------|
| `users` | id, name, gender, heightCm, weightKg, photoPath |
| `exercises` | id, name, muscleGroup, secondaryMuscles, description, isBodyweight, isCustom |
| `workouts` | id, name, date, durationSeconds |
| `workout_exercises` | workoutId, exerciseId, orderIndex |
| `exercise_sets` | workoutExerciseId, setNumber, reps, weightKg, additionalWeightKg, durationSeconds, isCompleted |
| `body_weight_entries` | weightKg, date |
| `water_entries` | glasses, date |
| `calorie_entries` | kcal, date |

---

## 🎨 Thème & Couleurs

| Rôle | Couleur |
|------|---------|
| Fond | `#0A0A0A` (noir) |
| Surface | `#141414` |
| Carte | `#1C1C1C` |
| Accent principal | `#7C3AED` (violet) |
| Accent secondaire | `#3B82F6` (bleu) |
| Muscles ciblés | `#EF4444` (rouge) |
| Texte principal | `#FFFFFF` |
| Texte secondaire | `#9CA3AF` |
| Positif | `#22C55E` (vert) |

---

## 📦 Dépendances principales

```toml
# Compose BOM 2024.08.00
# Room 2.6.1
# Hilt 2.51.1
# Navigation Compose 2.7.7
# Coil 2.7.0 (images)
# DataStore 1.1.1
# Kotlin 2.0.0
# minSdk 26 (Android 8)
# targetSdk 35 (Android 15)
```

---

## 🧠 Logique de progression (offline)

Dans `WorkoutViewModel.getProgressionSuggestion()` :

```kotlin
// Compare les 3 dernières séries vs les 3 précédentes
when {
    avgRecent > avgPrev + 1kg → "Augmenter le poids de 2,5 kg"
    avgRecent < avgPrev - 1kg → "Maintenir et corriger la technique"
    else                      → "Augmenter les reps ou réduire le repos"
}
```

---

## 🐛 Résolution des problèmes courants

### Erreur "SDK location not found"
```bash
# Créer le fichier local.properties à la racine
echo "sdk.dir=/home/VOTRE_USER/Android/Sdk" > local.properties
# ou sur macOS :
echo "sdk.dir=/Users/VOTRE_USER/Library/Android/sdk" > local.properties
```

### Erreur "Gradle sync failed"
```bash
./gradlew --stop          # Arrêter le daemon
./gradlew clean build     # Nettoyer et recompiler
```

### Erreur KSP / Hilt
```bash
./gradlew clean
./gradlew assembleDebug --stacktrace
```

### L'APK ne s'installe pas (vrai téléphone)
- Vérifier que le débogage USB est activé
- Accepter la connexion sur le téléphone
- `adb devices` doit lister votre appareil

---

## 📲 Installer directement l'APK

Après compilation :
```bash
# Copier l'APK sur le téléphone via ADB
adb install app/build/outputs/apk/debug/app-debug.apk

# ou transférer le fichier .apk via USB et l'ouvrir sur le téléphone
# (activer "Sources inconnues" dans les paramètres Android)
```

---

## 🔒 Permissions requises

```xml
<!-- Accès galerie pour photo de profil -->
<uses-permission android:name="android.permission.READ_MEDIA_IMAGES" />
<!-- Android ≤ 12 -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" maxSdkVersion="32"/>
```

> ⚠️ Aucune permission réseau requise — 100% offline

---

## ✅ Checklist avant build

- [ ] Java 17 installé (`java -version`)
- [ ] Android SDK installé (API 35)
- [ ] `local.properties` configuré avec le chemin SDK
- [ ] Gradle sync réussi dans Android Studio
- [ ] Émulateur ou device Android 8+ connecté

---

*FitTrack — Suivi de musculation 100% offline · Kotlin · Jetpack Compose*
