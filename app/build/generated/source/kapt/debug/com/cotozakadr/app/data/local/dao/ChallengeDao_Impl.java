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
import com.cotozakadr.app.data.local.entity.ChallengeEntity;
import java.lang.Class;
import java.lang.Exception;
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
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class ChallengeDao_Impl implements ChallengeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ChallengeEntity> __insertionAdapterOfChallengeEntity;

  public ChallengeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfChallengeEntity = new EntityInsertionAdapter<ChallengeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `challenge_cache` (`id`,`imageUrl`,`correctTitle`,`acceptableAnswers`,`year`,`genres`,`type`,`hintsJson`,`categoryCode`,`difficulty`,`frameCredit`,`isDaily`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChallengeEntity entity) {
        if (entity.getId() == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.getId());
        }
        if (entity.getImageUrl() == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.getImageUrl());
        }
        if (entity.getCorrectTitle() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getCorrectTitle());
        }
        if (entity.getAcceptableAnswers() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getAcceptableAnswers());
        }
        statement.bindLong(5, entity.getYear());
        if (entity.getGenres() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getGenres());
        }
        if (entity.getType() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getType());
        }
        if (entity.getHintsJson() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getHintsJson());
        }
        if (entity.getCategoryCode() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getCategoryCode());
        }
        if (entity.getDifficulty() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getDifficulty());
        }
        if (entity.getFrameCredit() == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.getFrameCredit());
        }
        final int _tmp = entity.isDaily() ? 1 : 0;
        statement.bindLong(12, _tmp);
      }
    };
  }

  @Override
  public Object insertAll(final List<ChallengeEntity> challenges,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChallengeEntity.insert(challenges);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<ChallengeEntity> observeDailyChallenge() {
    final String _sql = "SELECT * FROM challenge_cache WHERE isDaily = 1 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"challenge_cache"}, new Callable<ChallengeEntity>() {
      @Override
      @Nullable
      public ChallengeEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCorrectTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "correctTitle");
          final int _cursorIndexOfAcceptableAnswers = CursorUtil.getColumnIndexOrThrow(_cursor, "acceptableAnswers");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfGenres = CursorUtil.getColumnIndexOrThrow(_cursor, "genres");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfHintsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "hintsJson");
          final int _cursorIndexOfCategoryCode = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryCode");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfFrameCredit = CursorUtil.getColumnIndexOrThrow(_cursor, "frameCredit");
          final int _cursorIndexOfIsDaily = CursorUtil.getColumnIndexOrThrow(_cursor, "isDaily");
          final ChallengeEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpCorrectTitle;
            if (_cursor.isNull(_cursorIndexOfCorrectTitle)) {
              _tmpCorrectTitle = null;
            } else {
              _tmpCorrectTitle = _cursor.getString(_cursorIndexOfCorrectTitle);
            }
            final String _tmpAcceptableAnswers;
            if (_cursor.isNull(_cursorIndexOfAcceptableAnswers)) {
              _tmpAcceptableAnswers = null;
            } else {
              _tmpAcceptableAnswers = _cursor.getString(_cursorIndexOfAcceptableAnswers);
            }
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final String _tmpGenres;
            if (_cursor.isNull(_cursorIndexOfGenres)) {
              _tmpGenres = null;
            } else {
              _tmpGenres = _cursor.getString(_cursorIndexOfGenres);
            }
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpHintsJson;
            if (_cursor.isNull(_cursorIndexOfHintsJson)) {
              _tmpHintsJson = null;
            } else {
              _tmpHintsJson = _cursor.getString(_cursorIndexOfHintsJson);
            }
            final String _tmpCategoryCode;
            if (_cursor.isNull(_cursorIndexOfCategoryCode)) {
              _tmpCategoryCode = null;
            } else {
              _tmpCategoryCode = _cursor.getString(_cursorIndexOfCategoryCode);
            }
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            final String _tmpFrameCredit;
            if (_cursor.isNull(_cursorIndexOfFrameCredit)) {
              _tmpFrameCredit = null;
            } else {
              _tmpFrameCredit = _cursor.getString(_cursorIndexOfFrameCredit);
            }
            final boolean _tmpIsDaily;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDaily);
            _tmpIsDaily = _tmp != 0;
            _result = new ChallengeEntity(_tmpId,_tmpImageUrl,_tmpCorrectTitle,_tmpAcceptableAnswers,_tmpYear,_tmpGenres,_tmpType,_tmpHintsJson,_tmpCategoryCode,_tmpDifficulty,_tmpFrameCredit,_tmpIsDaily);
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
  public Object getChallengeById(final String id,
      final Continuation<? super ChallengeEntity> $completion) {
    final String _sql = "SELECT * FROM challenge_cache WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (id == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, id);
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ChallengeEntity>() {
      @Override
      @Nullable
      public ChallengeEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "imageUrl");
          final int _cursorIndexOfCorrectTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "correctTitle");
          final int _cursorIndexOfAcceptableAnswers = CursorUtil.getColumnIndexOrThrow(_cursor, "acceptableAnswers");
          final int _cursorIndexOfYear = CursorUtil.getColumnIndexOrThrow(_cursor, "year");
          final int _cursorIndexOfGenres = CursorUtil.getColumnIndexOrThrow(_cursor, "genres");
          final int _cursorIndexOfType = CursorUtil.getColumnIndexOrThrow(_cursor, "type");
          final int _cursorIndexOfHintsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "hintsJson");
          final int _cursorIndexOfCategoryCode = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryCode");
          final int _cursorIndexOfDifficulty = CursorUtil.getColumnIndexOrThrow(_cursor, "difficulty");
          final int _cursorIndexOfFrameCredit = CursorUtil.getColumnIndexOrThrow(_cursor, "frameCredit");
          final int _cursorIndexOfIsDaily = CursorUtil.getColumnIndexOrThrow(_cursor, "isDaily");
          final ChallengeEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            if (_cursor.isNull(_cursorIndexOfId)) {
              _tmpId = null;
            } else {
              _tmpId = _cursor.getString(_cursorIndexOfId);
            }
            final String _tmpImageUrl;
            if (_cursor.isNull(_cursorIndexOfImageUrl)) {
              _tmpImageUrl = null;
            } else {
              _tmpImageUrl = _cursor.getString(_cursorIndexOfImageUrl);
            }
            final String _tmpCorrectTitle;
            if (_cursor.isNull(_cursorIndexOfCorrectTitle)) {
              _tmpCorrectTitle = null;
            } else {
              _tmpCorrectTitle = _cursor.getString(_cursorIndexOfCorrectTitle);
            }
            final String _tmpAcceptableAnswers;
            if (_cursor.isNull(_cursorIndexOfAcceptableAnswers)) {
              _tmpAcceptableAnswers = null;
            } else {
              _tmpAcceptableAnswers = _cursor.getString(_cursorIndexOfAcceptableAnswers);
            }
            final int _tmpYear;
            _tmpYear = _cursor.getInt(_cursorIndexOfYear);
            final String _tmpGenres;
            if (_cursor.isNull(_cursorIndexOfGenres)) {
              _tmpGenres = null;
            } else {
              _tmpGenres = _cursor.getString(_cursorIndexOfGenres);
            }
            final String _tmpType;
            if (_cursor.isNull(_cursorIndexOfType)) {
              _tmpType = null;
            } else {
              _tmpType = _cursor.getString(_cursorIndexOfType);
            }
            final String _tmpHintsJson;
            if (_cursor.isNull(_cursorIndexOfHintsJson)) {
              _tmpHintsJson = null;
            } else {
              _tmpHintsJson = _cursor.getString(_cursorIndexOfHintsJson);
            }
            final String _tmpCategoryCode;
            if (_cursor.isNull(_cursorIndexOfCategoryCode)) {
              _tmpCategoryCode = null;
            } else {
              _tmpCategoryCode = _cursor.getString(_cursorIndexOfCategoryCode);
            }
            final String _tmpDifficulty;
            if (_cursor.isNull(_cursorIndexOfDifficulty)) {
              _tmpDifficulty = null;
            } else {
              _tmpDifficulty = _cursor.getString(_cursorIndexOfDifficulty);
            }
            final String _tmpFrameCredit;
            if (_cursor.isNull(_cursorIndexOfFrameCredit)) {
              _tmpFrameCredit = null;
            } else {
              _tmpFrameCredit = _cursor.getString(_cursorIndexOfFrameCredit);
            }
            final boolean _tmpIsDaily;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsDaily);
            _tmpIsDaily = _tmp != 0;
            _result = new ChallengeEntity(_tmpId,_tmpImageUrl,_tmpCorrectTitle,_tmpAcceptableAnswers,_tmpYear,_tmpGenres,_tmpType,_tmpHintsJson,_tmpCategoryCode,_tmpDifficulty,_tmpFrameCredit,_tmpIsDaily);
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
