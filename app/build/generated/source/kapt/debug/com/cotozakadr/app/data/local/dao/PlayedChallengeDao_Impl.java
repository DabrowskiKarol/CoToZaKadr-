package com.cotozakadr.app.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.cotozakadr.app.data.local.entity.PlayedChallengeEntity;
import java.lang.Class;
import java.lang.Exception;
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
public final class PlayedChallengeDao_Impl implements PlayedChallengeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<PlayedChallengeEntity> __insertionAdapterOfPlayedChallengeEntity;

  public PlayedChallengeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfPlayedChallengeEntity = new EntityInsertionAdapter<PlayedChallengeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `played_challenges` (`challengeId`,`isSuccess`,`attemptsUsed`,`score`,`hintsUsed`,`playedAt`) VALUES (?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final PlayedChallengeEntity entity) {
        if (entity.getChallengeId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getChallengeId());
        }
        final int _tmp = entity.isSuccess() ? 1 : 0;
        statement.bindLong(2, _tmp);
        statement.bindLong(3, entity.getAttemptsUsed());
        statement.bindLong(4, entity.getScore());
        statement.bindLong(5, entity.getHintsUsed());
        statement.bindLong(6, entity.getPlayedAt());
      }
    };
  }

  @Override
  public Object insert(final PlayedChallengeEntity result,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfPlayedChallengeEntity.insert(result);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<PlayedChallengeEntity> observeLatestResult() {
    final String _sql = "SELECT * FROM played_challenges ORDER BY playedAt DESC LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"played_challenges"}, new Callable<PlayedChallengeEntity>() {
      @Override
      @Nullable
      public PlayedChallengeEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfChallengeId = CursorUtil.getColumnIndexOrThrow(_cursor, "challengeId");
          final int _cursorIndexOfIsSuccess = CursorUtil.getColumnIndexOrThrow(_cursor, "isSuccess");
          final int _cursorIndexOfAttemptsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "attemptsUsed");
          final int _cursorIndexOfScore = CursorUtil.getColumnIndexOrThrow(_cursor, "score");
          final int _cursorIndexOfHintsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "hintsUsed");
          final int _cursorIndexOfPlayedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "playedAt");
          final PlayedChallengeEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpChallengeId;
            if (_cursor.isNull(_cursorIndexOfChallengeId)) {
              _tmpChallengeId = null;
            } else {
              _tmpChallengeId = _cursor.getString(_cursorIndexOfChallengeId);
            }
            final boolean _tmpIsSuccess;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsSuccess);
            _tmpIsSuccess = _tmp != 0;
            final int _tmpAttemptsUsed;
            _tmpAttemptsUsed = _cursor.getInt(_cursorIndexOfAttemptsUsed);
            final int _tmpScore;
            _tmpScore = _cursor.getInt(_cursorIndexOfScore);
            final int _tmpHintsUsed;
            _tmpHintsUsed = _cursor.getInt(_cursorIndexOfHintsUsed);
            final long _tmpPlayedAt;
            _tmpPlayedAt = _cursor.getLong(_cursorIndexOfPlayedAt);
            _result = new PlayedChallengeEntity(_tmpChallengeId,_tmpIsSuccess,_tmpAttemptsUsed,_tmpScore,_tmpHintsUsed,_tmpPlayedAt);
          } else {
            _result = null;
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
  public Object getPlayedChallengeIds(final Continuation<? super List<String>> $completion) {
    final String _sql = "SELECT challengeId FROM played_challenges";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<String>>() {
      @Override
      @NonNull
      public List<String> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final List<String> _result = new ArrayList<String>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final String _item;
            if (_cursor.isNull(0)) {
              _item = null;
            } else {
              _item = _cursor.getString(0);
            }
            _result.add(_item);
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
