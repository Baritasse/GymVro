package com.fittrack.app.data.database;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.fittrack.app.data.dao.BodyWeightDao;
import com.fittrack.app.data.dao.BodyWeightDao_Impl;
import com.fittrack.app.data.dao.CalorieDao;
import com.fittrack.app.data.dao.CalorieDao_Impl;
import com.fittrack.app.data.dao.ExerciseDao;
import com.fittrack.app.data.dao.ExerciseDao_Impl;
import com.fittrack.app.data.dao.ExerciseSetDao;
import com.fittrack.app.data.dao.ExerciseSetDao_Impl;
import com.fittrack.app.data.dao.UserDao;
import com.fittrack.app.data.dao.UserDao_Impl;
import com.fittrack.app.data.dao.WaterDao;
import com.fittrack.app.data.dao.WaterDao_Impl;
import com.fittrack.app.data.dao.WorkoutDao;
import com.fittrack.app.data.dao.WorkoutDao_Impl;
import com.fittrack.app.data.dao.WorkoutExerciseDao;
import com.fittrack.app.data.dao.WorkoutExerciseDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class FitTrackDatabase_Impl extends FitTrackDatabase {
  private volatile UserDao _userDao;

  private volatile ExerciseDao _exerciseDao;

  private volatile WorkoutDao _workoutDao;

  private volatile WorkoutExerciseDao _workoutExerciseDao;

  private volatile ExerciseSetDao _exerciseSetDao;

  private volatile BodyWeightDao _bodyWeightDao;

  private volatile WaterDao _waterDao;

  private volatile CalorieDao _calorieDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `gender` TEXT NOT NULL, `heightCm` REAL NOT NULL, `weightKg` REAL NOT NULL, `photoPath` TEXT, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `exercises` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `muscleGroup` TEXT NOT NULL, `secondaryMuscles` TEXT NOT NULL, `description` TEXT NOT NULL, `isBodyweight` INTEGER NOT NULL, `isCustom` INTEGER NOT NULL, `imagePath` TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `workouts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `date` INTEGER NOT NULL, `durationSeconds` INTEGER NOT NULL, `notes` TEXT NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `workout_exercises` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workoutId` INTEGER NOT NULL, `exerciseId` INTEGER NOT NULL, `orderIndex` INTEGER NOT NULL, FOREIGN KEY(`workoutId`) REFERENCES `workouts`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE , FOREIGN KEY(`exerciseId`) REFERENCES `exercises`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_workout_exercises_workoutId` ON `workout_exercises` (`workoutId`)");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_workout_exercises_exerciseId` ON `workout_exercises` (`exerciseId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `exercise_sets` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `workoutExerciseId` INTEGER NOT NULL, `setNumber` INTEGER NOT NULL, `reps` INTEGER NOT NULL, `weightKg` REAL NOT NULL, `additionalWeightKg` REAL NOT NULL, `durationSeconds` INTEGER NOT NULL, `isCompleted` INTEGER NOT NULL, FOREIGN KEY(`workoutExerciseId`) REFERENCES `workout_exercises`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE INDEX IF NOT EXISTS `index_exercise_sets_workoutExerciseId` ON `exercise_sets` (`workoutExerciseId`)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `body_weight_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `weightKg` REAL NOT NULL, `date` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `water_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `glasses` INTEGER NOT NULL, `date` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `calorie_entries` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `kcal` INTEGER NOT NULL, `date` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cdde670799d4c9b233c587c6ef8cbcd9')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `exercises`");
        db.execSQL("DROP TABLE IF EXISTS `workouts`");
        db.execSQL("DROP TABLE IF EXISTS `workout_exercises`");
        db.execSQL("DROP TABLE IF EXISTS `exercise_sets`");
        db.execSQL("DROP TABLE IF EXISTS `body_weight_entries`");
        db.execSQL("DROP TABLE IF EXISTS `water_entries`");
        db.execSQL("DROP TABLE IF EXISTS `calorie_entries`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(7);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("gender", new TableInfo.Column("gender", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("heightCm", new TableInfo.Column("heightCm", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("photoPath", new TableInfo.Column("photoPath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.fittrack.app.data.entity.User).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsExercises = new HashMap<String, TableInfo.Column>(8);
        _columnsExercises.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("muscleGroup", new TableInfo.Column("muscleGroup", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("secondaryMuscles", new TableInfo.Column("secondaryMuscles", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("isBodyweight", new TableInfo.Column("isBodyweight", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("isCustom", new TableInfo.Column("isCustom", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExercises.put("imagePath", new TableInfo.Column("imagePath", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExercises = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesExercises = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoExercises = new TableInfo("exercises", _columnsExercises, _foreignKeysExercises, _indicesExercises);
        final TableInfo _existingExercises = TableInfo.read(db, "exercises");
        if (!_infoExercises.equals(_existingExercises)) {
          return new RoomOpenHelper.ValidationResult(false, "exercises(com.fittrack.app.data.entity.Exercise).\n"
                  + " Expected:\n" + _infoExercises + "\n"
                  + " Found:\n" + _existingExercises);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkouts = new HashMap<String, TableInfo.Column>(5);
        _columnsWorkouts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkouts.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkouts.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkouts.put("durationSeconds", new TableInfo.Column("durationSeconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkouts.put("notes", new TableInfo.Column("notes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkouts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWorkouts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWorkouts = new TableInfo("workouts", _columnsWorkouts, _foreignKeysWorkouts, _indicesWorkouts);
        final TableInfo _existingWorkouts = TableInfo.read(db, "workouts");
        if (!_infoWorkouts.equals(_existingWorkouts)) {
          return new RoomOpenHelper.ValidationResult(false, "workouts(com.fittrack.app.data.entity.Workout).\n"
                  + " Expected:\n" + _infoWorkouts + "\n"
                  + " Found:\n" + _existingWorkouts);
        }
        final HashMap<String, TableInfo.Column> _columnsWorkoutExercises = new HashMap<String, TableInfo.Column>(4);
        _columnsWorkoutExercises.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkoutExercises.put("workoutId", new TableInfo.Column("workoutId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkoutExercises.put("exerciseId", new TableInfo.Column("exerciseId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWorkoutExercises.put("orderIndex", new TableInfo.Column("orderIndex", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWorkoutExercises = new HashSet<TableInfo.ForeignKey>(2);
        _foreignKeysWorkoutExercises.add(new TableInfo.ForeignKey("workouts", "CASCADE", "NO ACTION", Arrays.asList("workoutId"), Arrays.asList("id")));
        _foreignKeysWorkoutExercises.add(new TableInfo.ForeignKey("exercises", "CASCADE", "NO ACTION", Arrays.asList("exerciseId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesWorkoutExercises = new HashSet<TableInfo.Index>(2);
        _indicesWorkoutExercises.add(new TableInfo.Index("index_workout_exercises_workoutId", false, Arrays.asList("workoutId"), Arrays.asList("ASC")));
        _indicesWorkoutExercises.add(new TableInfo.Index("index_workout_exercises_exerciseId", false, Arrays.asList("exerciseId"), Arrays.asList("ASC")));
        final TableInfo _infoWorkoutExercises = new TableInfo("workout_exercises", _columnsWorkoutExercises, _foreignKeysWorkoutExercises, _indicesWorkoutExercises);
        final TableInfo _existingWorkoutExercises = TableInfo.read(db, "workout_exercises");
        if (!_infoWorkoutExercises.equals(_existingWorkoutExercises)) {
          return new RoomOpenHelper.ValidationResult(false, "workout_exercises(com.fittrack.app.data.entity.WorkoutExercise).\n"
                  + " Expected:\n" + _infoWorkoutExercises + "\n"
                  + " Found:\n" + _existingWorkoutExercises);
        }
        final HashMap<String, TableInfo.Column> _columnsExerciseSets = new HashMap<String, TableInfo.Column>(8);
        _columnsExerciseSets.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("workoutExerciseId", new TableInfo.Column("workoutExerciseId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("setNumber", new TableInfo.Column("setNumber", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("reps", new TableInfo.Column("reps", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("additionalWeightKg", new TableInfo.Column("additionalWeightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("durationSeconds", new TableInfo.Column("durationSeconds", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsExerciseSets.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysExerciseSets = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysExerciseSets.add(new TableInfo.ForeignKey("workout_exercises", "CASCADE", "NO ACTION", Arrays.asList("workoutExerciseId"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesExerciseSets = new HashSet<TableInfo.Index>(1);
        _indicesExerciseSets.add(new TableInfo.Index("index_exercise_sets_workoutExerciseId", false, Arrays.asList("workoutExerciseId"), Arrays.asList("ASC")));
        final TableInfo _infoExerciseSets = new TableInfo("exercise_sets", _columnsExerciseSets, _foreignKeysExerciseSets, _indicesExerciseSets);
        final TableInfo _existingExerciseSets = TableInfo.read(db, "exercise_sets");
        if (!_infoExerciseSets.equals(_existingExerciseSets)) {
          return new RoomOpenHelper.ValidationResult(false, "exercise_sets(com.fittrack.app.data.entity.ExerciseSet).\n"
                  + " Expected:\n" + _infoExerciseSets + "\n"
                  + " Found:\n" + _existingExerciseSets);
        }
        final HashMap<String, TableInfo.Column> _columnsBodyWeightEntries = new HashMap<String, TableInfo.Column>(3);
        _columnsBodyWeightEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyWeightEntries.put("weightKg", new TableInfo.Column("weightKg", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsBodyWeightEntries.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysBodyWeightEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesBodyWeightEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoBodyWeightEntries = new TableInfo("body_weight_entries", _columnsBodyWeightEntries, _foreignKeysBodyWeightEntries, _indicesBodyWeightEntries);
        final TableInfo _existingBodyWeightEntries = TableInfo.read(db, "body_weight_entries");
        if (!_infoBodyWeightEntries.equals(_existingBodyWeightEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "body_weight_entries(com.fittrack.app.data.entity.BodyWeightEntry).\n"
                  + " Expected:\n" + _infoBodyWeightEntries + "\n"
                  + " Found:\n" + _existingBodyWeightEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsWaterEntries = new HashMap<String, TableInfo.Column>(3);
        _columnsWaterEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWaterEntries.put("glasses", new TableInfo.Column("glasses", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsWaterEntries.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysWaterEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesWaterEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoWaterEntries = new TableInfo("water_entries", _columnsWaterEntries, _foreignKeysWaterEntries, _indicesWaterEntries);
        final TableInfo _existingWaterEntries = TableInfo.read(db, "water_entries");
        if (!_infoWaterEntries.equals(_existingWaterEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "water_entries(com.fittrack.app.data.entity.WaterEntry).\n"
                  + " Expected:\n" + _infoWaterEntries + "\n"
                  + " Found:\n" + _existingWaterEntries);
        }
        final HashMap<String, TableInfo.Column> _columnsCalorieEntries = new HashMap<String, TableInfo.Column>(3);
        _columnsCalorieEntries.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalorieEntries.put("kcal", new TableInfo.Column("kcal", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsCalorieEntries.put("date", new TableInfo.Column("date", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysCalorieEntries = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesCalorieEntries = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoCalorieEntries = new TableInfo("calorie_entries", _columnsCalorieEntries, _foreignKeysCalorieEntries, _indicesCalorieEntries);
        final TableInfo _existingCalorieEntries = TableInfo.read(db, "calorie_entries");
        if (!_infoCalorieEntries.equals(_existingCalorieEntries)) {
          return new RoomOpenHelper.ValidationResult(false, "calorie_entries(com.fittrack.app.data.entity.CalorieEntry).\n"
                  + " Expected:\n" + _infoCalorieEntries + "\n"
                  + " Found:\n" + _existingCalorieEntries);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "cdde670799d4c9b233c587c6ef8cbcd9", "0cb86b56dd6e3819bd813a33b3583c89");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","exercises","workouts","workout_exercises","exercise_sets","body_weight_entries","water_entries","calorie_entries");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `exercises`");
      _db.execSQL("DELETE FROM `workouts`");
      _db.execSQL("DELETE FROM `workout_exercises`");
      _db.execSQL("DELETE FROM `exercise_sets`");
      _db.execSQL("DELETE FROM `body_weight_entries`");
      _db.execSQL("DELETE FROM `water_entries`");
      _db.execSQL("DELETE FROM `calorie_entries`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExerciseDao.class, ExerciseDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WorkoutDao.class, WorkoutDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WorkoutExerciseDao.class, WorkoutExerciseDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(ExerciseSetDao.class, ExerciseSetDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(BodyWeightDao.class, BodyWeightDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(WaterDao.class, WaterDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(CalorieDao.class, CalorieDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public UserDao userDao() {
    if (_userDao != null) {
      return _userDao;
    } else {
      synchronized(this) {
        if(_userDao == null) {
          _userDao = new UserDao_Impl(this);
        }
        return _userDao;
      }
    }
  }

  @Override
  public ExerciseDao exerciseDao() {
    if (_exerciseDao != null) {
      return _exerciseDao;
    } else {
      synchronized(this) {
        if(_exerciseDao == null) {
          _exerciseDao = new ExerciseDao_Impl(this);
        }
        return _exerciseDao;
      }
    }
  }

  @Override
  public WorkoutDao workoutDao() {
    if (_workoutDao != null) {
      return _workoutDao;
    } else {
      synchronized(this) {
        if(_workoutDao == null) {
          _workoutDao = new WorkoutDao_Impl(this);
        }
        return _workoutDao;
      }
    }
  }

  @Override
  public WorkoutExerciseDao workoutExerciseDao() {
    if (_workoutExerciseDao != null) {
      return _workoutExerciseDao;
    } else {
      synchronized(this) {
        if(_workoutExerciseDao == null) {
          _workoutExerciseDao = new WorkoutExerciseDao_Impl(this);
        }
        return _workoutExerciseDao;
      }
    }
  }

  @Override
  public ExerciseSetDao exerciseSetDao() {
    if (_exerciseSetDao != null) {
      return _exerciseSetDao;
    } else {
      synchronized(this) {
        if(_exerciseSetDao == null) {
          _exerciseSetDao = new ExerciseSetDao_Impl(this);
        }
        return _exerciseSetDao;
      }
    }
  }

  @Override
  public BodyWeightDao bodyWeightDao() {
    if (_bodyWeightDao != null) {
      return _bodyWeightDao;
    } else {
      synchronized(this) {
        if(_bodyWeightDao == null) {
          _bodyWeightDao = new BodyWeightDao_Impl(this);
        }
        return _bodyWeightDao;
      }
    }
  }

  @Override
  public WaterDao waterDao() {
    if (_waterDao != null) {
      return _waterDao;
    } else {
      synchronized(this) {
        if(_waterDao == null) {
          _waterDao = new WaterDao_Impl(this);
        }
        return _waterDao;
      }
    }
  }

  @Override
  public CalorieDao calorieDao() {
    if (_calorieDao != null) {
      return _calorieDao;
    } else {
      synchronized(this) {
        if(_calorieDao == null) {
          _calorieDao = new CalorieDao_Impl(this);
        }
        return _calorieDao;
      }
    }
  }
}
