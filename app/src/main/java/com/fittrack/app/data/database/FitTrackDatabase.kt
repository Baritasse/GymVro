package com.fittrack.app.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.fittrack.app.data.dao.*
import com.fittrack.app.data.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Exercise::class,
        Workout::class,
        WorkoutExercise::class,
        ExerciseSet::class,
        BodyWeightEntry::class,
        WaterEntry::class,
        CalorieEntry::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FitTrackDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun workoutExerciseDao(): WorkoutExerciseDao
    abstract fun exerciseSetDao(): ExerciseSetDao
    abstract fun bodyWeightDao(): BodyWeightDao
    abstract fun waterDao(): WaterDao
    abstract fun calorieDao(): CalorieDao

    companion object {
        @Volatile private var INSTANCE: FitTrackDatabase? = null

        fun getInstance(context: Context): FitTrackDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(context, FitTrackDatabase::class.java, "fittrack.db")
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            INSTANCE?.let { database ->
                                CoroutineScope(Dispatchers.IO).launch {
                                    database.exerciseDao().insertExercises(defaultExercises())
                                }
                            }
                        }
                    })
                    .build()
                    .also { INSTANCE = it }
            }
        }

        private fun defaultExercises(): List<Exercise> = listOf(
            // ── Poitrine / Chest ──────────────────────────────────────────────
            Exercise(name = "Développé couché", muscleGroup = "Poitrine", secondaryMuscles = "Triceps,Épaules", description = "Allongé sur un banc, saisir la barre en prise large. Descendre la barre vers le milieu de la poitrine puis repousser explosvement."),
            Exercise(name = "Développé incliné haltères", muscleGroup = "Poitrine", secondaryMuscles = "Triceps,Épaules", description = "Sur banc incliné à 30-45°, presser les haltères vers le haut en arc de cercle."),
            Exercise(name = "Pompes", muscleGroup = "Poitrine", secondaryMuscles = "Triceps,Épaules", isBodyweight = true, description = "En position de planche, descendre la poitrine jusqu'au sol et repousser. Garder le corps aligné."),
            Exercise(name = "Dips", muscleGroup = "Poitrine", secondaryMuscles = "Triceps,Épaules", isBodyweight = true, description = "Sur des barres parallèles, se pencher légèrement en avant pour cibler la poitrine. Descendre jusqu'à ce que les coudes soient à 90°."),
            Exercise(name = "Écarté haltères", muscleGroup = "Poitrine", secondaryMuscles = "", description = "Allongé sur banc, bras tendus. Descendre les haltères en arc de cercle en gardant un léger angle au coude."),
            Exercise(name = "Développé couché prise serrée", muscleGroup = "Triceps", secondaryMuscles = "Poitrine", description = "Comme le développé couché mais avec une prise plus serrée pour cibler les triceps."),

            // ── Dos / Back ────────────────────────────────────────────────────
            Exercise(name = "Tractions", muscleGroup = "Dos", secondaryMuscles = "Biceps,Épaules", isBodyweight = true, description = "Suspendu à une barre, tirer le corps vers le haut jusqu'à ce que le menton dépasse la barre. Descendre lentement."),
            Exercise(name = "Tractions prise neutre", muscleGroup = "Dos", secondaryMuscles = "Biceps", isBodyweight = true, description = "Prise parallèle, mains face à face. Mouvement plus naturel pour les coudes."),
            Exercise(name = "Rowing barre", muscleGroup = "Dos", secondaryMuscles = "Biceps,Épaules arrière", description = "Penché à 45°, barre en mains. Tirer la barre vers le nombril en serrant les omoplates."),
            Exercise(name = "Rowing haltère unilatéral", muscleGroup = "Dos", secondaryMuscles = "Biceps", description = "Un genou et une main sur le banc, tirer l'haltère vers la hanche. Garder le dos droit."),
            Exercise(name = "Tirage poulie haute", muscleGroup = "Dos", secondaryMuscles = "Biceps", description = "Assis face à la machine, tirer la barre vers la poitrine en descendant les coudes."),
            Exercise(name = "Tirage horizontal", muscleGroup = "Dos", secondaryMuscles = "Biceps,Épaules arrière", description = "Assis, tirer la poignée vers le bas ventre en serrant les omoplates ensemble."),
            Exercise(name = "Soulevé de terre", muscleGroup = "Dos", secondaryMuscles = "Fessiers,Ischios,Trapèzes", description = "Pieds écartés largeur hanches, saisir la barre. Pousser dans le sol et tirer la barre le long des jambes."),

            // ── Épaules / Shoulders ───────────────────────────────────────────
            Exercise(name = "Développé militaire", muscleGroup = "Épaules", secondaryMuscles = "Triceps", description = "Debout ou assis, presser la barre au-dessus de la tête. Rentrer les côtes pour protéger le bas du dos."),
            Exercise(name = "Développé haltères épaules", muscleGroup = "Épaules", secondaryMuscles = "Triceps", description = "Presser les haltères au-dessus de la tête en rotation neutre ou pronation."),
            Exercise(name = "Élévations latérales", muscleGroup = "Épaules", secondaryMuscles = "", description = "Debout, lever les haltères sur les côtés jusqu'à hauteur d'épaules. Légère flexion du coude."),
            Exercise(name = "Oiseau / Écarté arrière", muscleGroup = "Épaules", secondaryMuscles = "Dos", description = "Penché en avant, lever les haltères sur les côtés pour cibler les deltoïdes postérieurs."),
            Exercise(name = "Face pull", muscleGroup = "Épaules", secondaryMuscles = "Dos", description = "À la poulie haute, tirer la corde vers le visage en écartant les mains. Protège la coiffe des rotateurs."),

            // ── Biceps ────────────────────────────────────────────────────────
            Exercise(name = "Curl haltères", muscleGroup = "Biceps", secondaryMuscles = "", description = "Debout, fléchir les avant-bras en supination pour amener les haltères vers les épaules."),
            Exercise(name = "Curl barre", muscleGroup = "Biceps", secondaryMuscles = "", description = "Prise supination sur barre droite ou EZ. Fléchir en gardant les coudes fixes."),
            Exercise(name = "Curl marteau", muscleGroup = "Biceps", secondaryMuscles = "Brachial", description = "Prise neutre (pouces vers le haut), fléchir les avant-bras. Cible le brachial et le long supinateur."),
            Exercise(name = "Curl incliné", muscleGroup = "Biceps", secondaryMuscles = "", description = "Sur banc incliné, bras pendants. L'étirement est maximisé en bas du mouvement."),

            // ── Triceps ───────────────────────────────────────────────────────
            Exercise(name = "Extension triceps poulie", muscleGroup = "Triceps", secondaryMuscles = "", description = "À la poulie haute avec corde ou barre, étendre les bras vers le bas en gardant les coudes fixes."),
            Exercise(name = "Skull crusher", muscleGroup = "Triceps", secondaryMuscles = "", description = "Allongé, amener la barre EZ vers le front puis étendre les bras. Contrôler la descente."),
            Exercise(name = "Dips banc", muscleGroup = "Triceps", secondaryMuscles = "Poitrine,Épaules", isBodyweight = true, description = "Mains sur banc derrière soi, plier les coudes pour descendre puis repousser."),
            Exercise(name = "Extension haltère unilatérale", muscleGroup = "Triceps", secondaryMuscles = "", description = "Bras tendu au-dessus de la tête, descendre l'haltère derrière la nuque et étendre."),

            // ── Jambes / Legs ─────────────────────────────────────────────────
            Exercise(name = "Squats", muscleGroup = "Quadriceps", secondaryMuscles = "Fessiers,Ischios,Mollets", description = "Barre sur les trapèzes, s'asseoir en gardant le dos droit et les genoux dans l'axe des pieds."),
            Exercise(name = "Presse à cuisses", muscleGroup = "Quadriceps", secondaryMuscles = "Fessiers,Ischios", description = "Sur la machine, pousser la plateforme avec les pieds. Position haute des pieds = fessiers/ischios."),
            Exercise(name = "Fentes avant", muscleGroup = "Quadriceps", secondaryMuscles = "Fessiers,Ischios", description = "Pas en avant, descendre le genou arrière vers le sol. Garder le torse droit."),
            Exercise(name = "Leg extension", muscleGroup = "Quadriceps", secondaryMuscles = "", description = "Sur la machine, étendre les jambes. Excellent isolateur des quadriceps."),
            Exercise(name = "Leg curl couché", muscleGroup = "Ischios", secondaryMuscles = "", description = "Allongé sur la machine, fléchir les jambes vers les fessiers. Contrôler la descente."),
            Exercise(name = "Romanian deadlift", muscleGroup = "Ischios", secondaryMuscles = "Fessiers,Dos", description = "Barre en main, descendre en gardant les jambes quasi-tendues. Sentir l'étirement dans les ischios."),
            Exercise(name = "Hip thrust", muscleGroup = "Fessiers", secondaryMuscles = "Ischios", description = "Dos sur banc, barre sur les hanches. Pousser les hanches vers le haut en serrant les fessiers."),
            Exercise(name = "Mollets machine", muscleGroup = "Mollets", secondaryMuscles = "", description = "Sur la machine à mollets debout ou assis, monter sur la pointe des pieds."),

            // ── Abdominaux / Core ─────────────────────────────────────────────
            Exercise(name = "Gainage planche", muscleGroup = "Abdominaux", secondaryMuscles = "Épaules,Dos", isBodyweight = true, description = "En position de planche sur les avant-bras, maintenir le corps aligné. Ne pas laisser les hanches tomber."),
            Exercise(name = "Crunch", muscleGroup = "Abdominaux", secondaryMuscles = "", isBodyweight = true, description = "Allongé sur le dos, genoux fléchis. Soulever les épaules du sol en contractant les abdos."),
            Exercise(name = "Relevé de jambes", muscleGroup = "Abdominaux", secondaryMuscles = "", isBodyweight = true, description = "Allongé, lever les jambes tendues à 90° puis redescendre sans toucher le sol."),
            Exercise(name = "Russian twist", muscleGroup = "Abdominaux", secondaryMuscles = "", isBodyweight = true, description = "Assis à 45°, tourner le torse de gauche à droite. Ajouter un poids pour plus de résistance."),
            Exercise(name = "Mountain climbers", muscleGroup = "Abdominaux", secondaryMuscles = "Épaules,Cardio", isBodyweight = true, description = "En position de planche, ramener alternativement les genoux vers la poitrine rapidement."),
            Exercise(name = "Ab wheel rollout", muscleGroup = "Abdominaux", secondaryMuscles = "Dos,Épaules", description = "À genoux, faire rouler la roue vers l'avant en gardant les abdos contractés, puis revenir."),

            // ── Full Body / Composés ──────────────────────────────────────────
            Exercise(name = "Burpees", muscleGroup = "Full Body", secondaryMuscles = "Cardio", isBodyweight = true, description = "Enchaîner une pompe, un saut, puis recommencer. Exercice complet cardio-musculaire."),
            Exercise(name = "Kettlebell swing", muscleGroup = "Full Body", secondaryMuscles = "Fessiers,Ischios,Dos", description = "Balancer le kettlebell entre les jambes puis propulser avec les hanches jusqu'à hauteur d'épaules."),
            Exercise(name = "Thrusters", muscleGroup = "Full Body", secondaryMuscles = "Quadriceps,Épaules", description = "Front squat enchaîné avec un développé militaire. Mouvement fluide et explosif."),
            Exercise(name = "Clean & Press", muscleGroup = "Full Body", secondaryMuscles = "Épaules,Jambes", description = "Arracher la barre du sol jusqu'aux épaules puis pousser au-dessus de la tête."),

            // ── Cardio / Fonctionnel ──────────────────────────────────────────
            Exercise(name = "Jumping jacks", muscleGroup = "Cardio", secondaryMuscles = "", isBodyweight = true, description = "Sauter en écartant les bras et les jambes simultanément, puis les rapprocher."),
            Exercise(name = "Corde à sauter", muscleGroup = "Cardio", secondaryMuscles = "Mollets", description = "Faire tourner la corde et sauter à chaque rotation. Atterrir sur la pointe des pieds."),
            Exercise(name = "Box jump", muscleGroup = "Cardio", secondaryMuscles = "Quadriceps,Fessiers", isBodyweight = true, description = "Sauter explosiment sur une boîte ou plateforme, puis descendre en contrôle."),

            // ── Forearms / Avant-bras ─────────────────────────────────────────
            Exercise(name = "Curl poignets", muscleGroup = "Avant-bras", secondaryMuscles = "", description = "Avant-bras posés sur les cuisses, fléchir les poignets vers le haut avec haltères."),
            Exercise(name = "Farmer's walk", muscleGroup = "Avant-bras", secondaryMuscles = "Full Body", description = "Porter des haltères lourds en marchant. Renforce la prise et le gainage."),

            // ── Trapèzes ──────────────────────────────────────────────────────
            Exercise(name = "Shrugs barre", muscleGroup = "Trapèzes", secondaryMuscles = "", description = "Barre devant ou derrière, lever les épaules vers les oreilles en contractant les trapèzes."),
            Exercise(name = "Tirage menton", muscleGroup = "Trapèzes", secondaryMuscles = "Épaules,Biceps", description = "Barre en prise serrée, tirer jusqu'au menton en levant les coudes. Attention aux épaules.")
        )
    }
}
