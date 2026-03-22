package com.fittrack.app.data.dao;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.fittrack.app.data.entity.ExerciseSet;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ExerciseSetDao_Impl implements ExerciseSetDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ExerciseSet> __insertionAdapterOfExerciseSet;

  private final EntityDeletionOrUpdateAdapter<ExerciseSet> __deletionAdapterOfExerciseSet;

  private final EntityDeletionOrUpdateAdapter<ExerciseSet> __updateAdapterOfExerciseSet;

  private final SharedSQLiteStatement __preparedStmtOfDeleteAllForWorkoutExercise;

  public ExerciseSetDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfExerciseSet = new EntityInsertionAdapter<ExerciseSet>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `exercise_sets` (`id`,`workoutExerciseId`,`setNumber`,`reps`,`weightKg`,`additionalWeightKg`,`durationSeconds`,`isCompleted`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSet entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getWorkoutExerciseId());
        statement.bindLong(3, entity.getSetNumber());
        statement.bindLong(4, entity.getReps());
        statement.bindDouble(5, entity.getWeightKg());
        statement.bindDouble(6, entity.getAdditionalWeightKg());
        statement.bindLong(7, entity.getDurationSeconds());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
      }
    };
    this.__deletionAdapterOfExerciseSet = new EntityDeletionOrUpdateAdapter<ExerciseSet>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `exercise_sets` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSet entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfExerciseSet = new EntityDeletionOrUpdateAdapter<ExerciseSet>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `exercise_sets` SET `id` = ?,`workoutExerciseId` = ?,`setNumber` = ?,`reps` = ?,`weightKg` = ?,`additionalWeightKg` = ?,`durationSeconds` = ?,`isCompleted` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ExerciseSet entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getWorkoutExerciseId());
        statement.bindLong(3, entity.getSetNumber());
        statement.bindLong(4, entity.getReps());
        statement.bindDouble(5, entity.getWeightKg());
        statement.bindDouble(6, entity.getAdditionalWeightKg());
        statement.bindLong(7, entity.getDurationSeconds());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(8, _tmp);
        statement.bindLong(9, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteAllForWorkoutExercise = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM exercise_sets WHERE workoutExerciseId = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insert(final ExerciseSet set, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfExerciseSet.insertAndReturnId(set);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertAll(final List<ExerciseSet> sets,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfExerciseSet.insert(sets);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object delete(final ExerciseSet set, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfExerciseSet.handle(set);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object update(final ExerciseSet set, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfExerciseSet.handle(set);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteAllForWorkoutExercise(final long weId,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteAllForWorkoutExercise.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, weId);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteAllForWorkoutExercise.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ExerciseSet>> getSetsForWorkoutExercise(final long weId) {
    final String _sql = "SELECT * FROM exercise_sets WHERE workoutExerciseId = ? ORDER BY setNumber ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, weId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercise_sets"}, new Callable<List<ExerciseSet>>() {
      @Override
      @NonNull
      public List<ExerciseSet> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfWorkoutExerciseId = CursorUtil.getColumnIndexOrThrow(_cursor, "workoutExerciseId");
          final int _cursorIndexOfSetNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "setNumber");
          final int _cursorIndexOfReps = CursorUtil.getColumnIndexOrThrow(_cursor, "reps");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfAdditionalWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "additionalWeightKg");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final List<ExerciseSet> _result = new ArrayList<ExerciseSet>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSet _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpWorkoutExerciseId;
            _tmpWorkoutExerciseId = _cursor.getLong(_cursorIndexOfWorkoutExerciseId);
            final int _tmpSetNumber;
            _tmpSetNumber = _cursor.getInt(_cursorIndexOfSetNumber);
            final int _tmpReps;
            _tmpReps = _cursor.getInt(_cursorIndexOfReps);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final float _tmpAdditionalWeightKg;
            _tmpAdditionalWeightKg = _cursor.getFloat(_cursorIndexOfAdditionalWeightKg);
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            _item = new ExerciseSet(_tmpId,_tmpWorkoutExerciseId,_tmpSetNumber,_tmpReps,_tmpWeightKg,_tmpAdditionalWeightKg,_tmpDurationSeconds,_tmpIsCompleted);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<ExerciseSet>> getSetsForExercise(final long exerciseId) {
    final String _sql = "\n"
            + "        SELECT es.* FROM exercise_sets es\n"
            + "        INNER JOIN workout_exercises we ON es.workoutExerciseId = we.id\n"
            + "        WHERE we.exerciseId = ?\n"
            + "        ORDER BY we.workoutId DESC\n"
            + "    ";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, exerciseId);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"exercise_sets",
        "workout_exercises"}, new Callable<List<ExerciseSet>>() {
      @Override
      @NonNull
      public List<ExerciseSet> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfWorkoutExerciseId = CursorUtil.getColumnIndexOrThrow(_cursor, "workoutExerciseId");
          final int _cursorIndexOfSetNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "setNumber");
          final int _cursorIndexOfReps = CursorUtil.getColumnIndexOrThrow(_cursor, "reps");
          final int _cursorIndexOfWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "weightKg");
          final int _cursorIndexOfAdditionalWeightKg = CursorUtil.getColumnIndexOrThrow(_cursor, "additionalWeightKg");
          final int _cursorIndexOfDurationSeconds = CursorUtil.getColumnIndexOrThrow(_cursor, "durationSeconds");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final List<ExerciseSet> _result = new ArrayList<ExerciseSet>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ExerciseSet _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final long _tmpWorkoutExerciseId;
            _tmpWorkoutExerciseId = _cursor.getLong(_cursorIndexOfWorkoutExerciseId);
            final int _tmpSetNumber;
            _tmpSetNumber = _cursor.getInt(_cursorIndexOfSetNumber);
            final int _tmpReps;
            _tmpReps = _cursor.getInt(_cursorIndexOfReps);
            final float _tmpWeightKg;
            _tmpWeightKg = _cursor.getFloat(_cursorIndexOfWeightKg);
            final float _tmpAdditionalWeightKg;
            _tmpAdditionalWeightKg = _cursor.getFloat(_cursorIndexOfAdditionalWeightKg);
            final int _tmpDurationSeconds;
            _tmpDurationSeconds = _cursor.getInt(_cursorIndexOfDurationSeconds);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            _item = new ExerciseSet(_tmpId,_tmpWorkoutExerciseId,_tmpSetNumber,_tmpReps,_tmpWeightKg,_tmpAdditionalWeightKg,_tmpDurationSeconds,_tmpIsCompleted);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
