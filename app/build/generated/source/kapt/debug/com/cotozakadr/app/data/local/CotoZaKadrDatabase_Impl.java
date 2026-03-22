package com.cotozakadr.app.data.local;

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
import com.cotozakadr.app.data.local.dao.ChallengeDao;
import com.cotozakadr.app.data.local.dao.ChallengeDao_Impl;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao;
import com.cotozakadr.app.data.local.dao.GuessAttemptDao_Impl;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao;
import com.cotozakadr.app.data.local.dao.PlayedChallengeDao_Impl;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class CotoZaKadrDatabase_Impl extends CotoZaKadrDatabase {
  private volatile ChallengeDao _challengeDao;

  private volatile PlayedChallengeDao _playedChallengeDao;

  private volatile GuessAttemptDao _guessAttemptDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `challenge_cache` (`id` TEXT NOT NULL, `imageUrl` TEXT NOT NULL, `correctTitle` TEXT NOT NULL, `acceptableAnswers` TEXT NOT NULL, `year` INTEGER NOT NULL, `genres` TEXT NOT NULL, `type` TEXT NOT NULL, `hintsJson` TEXT NOT NULL, `categoryCode` TEXT NOT NULL, `difficulty` TEXT NOT NULL, `frameCredit` TEXT NOT NULL, `isDaily` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `played_challenges` (`challengeId` TEXT NOT NULL, `isSuccess` INTEGER NOT NULL, `attemptsUsed` INTEGER NOT NULL, `score` INTEGER NOT NULL, `hintsUsed` INTEGER NOT NULL, `playedAt` INTEGER NOT NULL, PRIMARY KEY(`challengeId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `guess_attempts` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `challengeId` TEXT NOT NULL, `attemptNumber` INTEGER NOT NULL, `guess` TEXT NOT NULL, `isCorrect` INTEGER NOT NULL, `revealedHints` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '246bc07503806eab2bf6411a4627de95')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `challenge_cache`");
        db.execSQL("DROP TABLE IF EXISTS `played_challenges`");
        db.execSQL("DROP TABLE IF EXISTS `guess_attempts`");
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
        final HashMap<String, TableInfo.Column> _columnsChallengeCache = new HashMap<String, TableInfo.Column>(12);
        _columnsChallengeCache.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("imageUrl", new TableInfo.Column("imageUrl", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("correctTitle", new TableInfo.Column("correctTitle", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("acceptableAnswers", new TableInfo.Column("acceptableAnswers", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("year", new TableInfo.Column("year", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("genres", new TableInfo.Column("genres", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("hintsJson", new TableInfo.Column("hintsJson", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("categoryCode", new TableInfo.Column("categoryCode", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("difficulty", new TableInfo.Column("difficulty", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("frameCredit", new TableInfo.Column("frameCredit", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsChallengeCache.put("isDaily", new TableInfo.Column("isDaily", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysChallengeCache = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesChallengeCache = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoChallengeCache = new TableInfo("challenge_cache", _columnsChallengeCache, _foreignKeysChallengeCache, _indicesChallengeCache);
        final TableInfo _existingChallengeCache = TableInfo.read(db, "challenge_cache");
        if (!_infoChallengeCache.equals(_existingChallengeCache)) {
          return new RoomOpenHelper.ValidationResult(false, "challenge_cache(com.cotozakadr.app.data.local.entity.ChallengeEntity).\n"
                  + " Expected:\n" + _infoChallengeCache + "\n"
                  + " Found:\n" + _existingChallengeCache);
        }
        final HashMap<String, TableInfo.Column> _columnsPlayedChallenges = new HashMap<String, TableInfo.Column>(6);
        _columnsPlayedChallenges.put("challengeId", new TableInfo.Column("challengeId", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayedChallenges.put("isSuccess", new TableInfo.Column("isSuccess", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayedChallenges.put("attemptsUsed", new TableInfo.Column("attemptsUsed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayedChallenges.put("score", new TableInfo.Column("score", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayedChallenges.put("hintsUsed", new TableInfo.Column("hintsUsed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsPlayedChallenges.put("playedAt", new TableInfo.Column("playedAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysPlayedChallenges = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesPlayedChallenges = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoPlayedChallenges = new TableInfo("played_challenges", _columnsPlayedChallenges, _foreignKeysPlayedChallenges, _indicesPlayedChallenges);
        final TableInfo _existingPlayedChallenges = TableInfo.read(db, "played_challenges");
        if (!_infoPlayedChallenges.equals(_existingPlayedChallenges)) {
          return new RoomOpenHelper.ValidationResult(false, "played_challenges(com.cotozakadr.app.data.local.entity.PlayedChallengeEntity).\n"
                  + " Expected:\n" + _infoPlayedChallenges + "\n"
                  + " Found:\n" + _existingPlayedChallenges);
        }
        final HashMap<String, TableInfo.Column> _columnsGuessAttempts = new HashMap<String, TableInfo.Column>(6);
        _columnsGuessAttempts.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGuessAttempts.put("challengeId", new TableInfo.Column("challengeId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGuessAttempts.put("attemptNumber", new TableInfo.Column("attemptNumber", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGuessAttempts.put("guess", new TableInfo.Column("guess", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGuessAttempts.put("isCorrect", new TableInfo.Column("isCorrect", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsGuessAttempts.put("revealedHints", new TableInfo.Column("revealedHints", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysGuessAttempts = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesGuessAttempts = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoGuessAttempts = new TableInfo("guess_attempts", _columnsGuessAttempts, _foreignKeysGuessAttempts, _indicesGuessAttempts);
        final TableInfo _existingGuessAttempts = TableInfo.read(db, "guess_attempts");
        if (!_infoGuessAttempts.equals(_existingGuessAttempts)) {
          return new RoomOpenHelper.ValidationResult(false, "guess_attempts(com.cotozakadr.app.data.local.entity.GuessAttemptEntity).\n"
                  + " Expected:\n" + _infoGuessAttempts + "\n"
                  + " Found:\n" + _existingGuessAttempts);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "246bc07503806eab2bf6411a4627de95", "7eaafd62eecc68a3d8e0fa1cc9e2d8aa");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "challenge_cache","played_challenges","guess_attempts");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `challenge_cache`");
      _db.execSQL("DELETE FROM `played_challenges`");
      _db.execSQL("DELETE FROM `guess_attempts`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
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
    _typeConvertersMap.put(ChallengeDao.class, ChallengeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(PlayedChallengeDao.class, PlayedChallengeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(GuessAttemptDao.class, GuessAttemptDao_Impl.getRequiredConverters());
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
  public ChallengeDao challengeDao() {
    if (_challengeDao != null) {
      return _challengeDao;
    } else {
      synchronized(this) {
        if(_challengeDao == null) {
          _challengeDao = new ChallengeDao_Impl(this);
        }
        return _challengeDao;
      }
    }
  }

  @Override
  public PlayedChallengeDao playedChallengeDao() {
    if (_playedChallengeDao != null) {
      return _playedChallengeDao;
    } else {
      synchronized(this) {
        if(_playedChallengeDao == null) {
          _playedChallengeDao = new PlayedChallengeDao_Impl(this);
        }
        return _playedChallengeDao;
      }
    }
  }

  @Override
  public GuessAttemptDao guessAttemptDao() {
    if (_guessAttemptDao != null) {
      return _guessAttemptDao;
    } else {
      synchronized(this) {
        if(_guessAttemptDao == null) {
          _guessAttemptDao = new GuessAttemptDao_Impl(this);
        }
        return _guessAttemptDao;
      }
    }
  }
}
