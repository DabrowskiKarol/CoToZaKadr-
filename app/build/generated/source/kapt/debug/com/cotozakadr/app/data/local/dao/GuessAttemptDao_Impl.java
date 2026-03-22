package com.cotozakadr.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.cotozakadr.app.data.local.entity.GuessAttemptEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class GuessAttemptDao_Impl implements GuessAttemptDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<GuessAttemptEntity> __insertionAdapterOfGuessAttemptEntity;

  public GuessAttemptDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfGuessAttemptEntity = new EntityInsertionAdapter<GuessAttemptEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `guess_attempts` (`id`,`challengeId`,`attemptNumber`,`guess`,`isCorrect`,`revealedHints`) VALUES (nullif(?, 0),?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final GuessAttemptEntity entity) {
        statement.bindLong(1, entity.getId());
        if (entity.getChallengeId() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getChallengeId());
        }
        statement.bindLong(3, entity.getAttemptNumber());
        if (entity.getGuess() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getGuess());
        }
        final int _tmp = entity.isCorrect() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindLong(6, entity.getRevealedHints());
      }
    };
  }

  @Override
  public Object insert(final GuessAttemptEntity attempt,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfGuessAttemptEntity.insert(attempt);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object countAttemptsForChallenge(final String challengeId,
      final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM guess_attempts WHERE challengeId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (challengeId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, challengeId);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
