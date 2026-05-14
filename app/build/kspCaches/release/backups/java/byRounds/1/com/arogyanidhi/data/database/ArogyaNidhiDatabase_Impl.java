package com.arogyanidhi.data.database;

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
public final class ArogyaNidhiDatabase_Impl extends ArogyaNidhiDatabase {
  private volatile UserDao _userDao;

  private volatile SchemeDao _schemeDao;

  private volatile EligibilityResultDao _eligibilityResultDao;

  private volatile HospitalDao _hospitalDao;

  private volatile DocumentChecklistDao _documentChecklistDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(1) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `users` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL, `phoneNumber` TEXT NOT NULL, `email` TEXT, `createdAt` INTEGER NOT NULL, `lastUpdated` INTEGER NOT NULL, `preferredLanguage` TEXT NOT NULL, `profileCompleted` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `user_profiles` (`userId` INTEGER NOT NULL, `income` REAL NOT NULL, `incomeCategory` TEXT NOT NULL, `occupation` TEXT NOT NULL, `bplStatus` TEXT NOT NULL, `familySize` INTEGER NOT NULL, `genderHeadOfFamily` TEXT NOT NULL, `ageHeadOfFamily` INTEGER NOT NULL, `district` TEXT NOT NULL, `state` TEXT NOT NULL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`userId`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `quiz_responses` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `questionId` TEXT NOT NULL, `answer` TEXT NOT NULL, `answerValue` REAL, `timestamp` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `schemes` (`id` INTEGER NOT NULL, `nameEn` TEXT NOT NULL, `nameHi` TEXT NOT NULL, `descriptionEn` TEXT NOT NULL, `descriptionHi` TEXT NOT NULL, `categoryId` INTEGER NOT NULL, `minIncomeLimit` REAL, `maxIncomeLimit` REAL, `minFamilySize` INTEGER, `maxFamilySize` INTEGER, `bplRequired` INTEGER NOT NULL, `requiredDocuments` TEXT NOT NULL, `benefits` TEXT NOT NULL, `icon` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `eligibility_results` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `userId` INTEGER NOT NULL, `quizResponseId` INTEGER NOT NULL, `schemeId` INTEGER NOT NULL, `isEligible` INTEGER NOT NULL, `eligibilityScore` REAL NOT NULL, `reason` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `isBookmarked` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS `hospitals` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `address` TEXT NOT NULL, `district` TEXT NOT NULL, `state` TEXT NOT NULL, `latitude` REAL NOT NULL, `longitude` REAL NOT NULL, `phoneNumber` TEXT NOT NULL, `acceptedSchemes` TEXT NOT NULL, `rating` REAL, `lastUpdated` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `document_checklists` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `resultId` INTEGER NOT NULL, `documentName` TEXT NOT NULL, `documentNameHi` TEXT NOT NULL, `isCompleted` INTEGER NOT NULL, `importance` TEXT NOT NULL, `notes` TEXT, `lastUpdated` INTEGER NOT NULL)");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f68c6ec70ecad418fe2d52ba4d1fbe7b')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `users`");
        db.execSQL("DROP TABLE IF EXISTS `user_profiles`");
        db.execSQL("DROP TABLE IF EXISTS `quiz_responses`");
        db.execSQL("DROP TABLE IF EXISTS `schemes`");
        db.execSQL("DROP TABLE IF EXISTS `eligibility_results`");
        db.execSQL("DROP TABLE IF EXISTS `hospitals`");
        db.execSQL("DROP TABLE IF EXISTS `document_checklists`");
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
        final HashMap<String, TableInfo.Column> _columnsUsers = new HashMap<String, TableInfo.Column>(8);
        _columnsUsers.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("email", new TableInfo.Column("email", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("preferredLanguage", new TableInfo.Column("preferredLanguage", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUsers.put("profileCompleted", new TableInfo.Column("profileCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUsers = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUsers = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUsers = new TableInfo("users", _columnsUsers, _foreignKeysUsers, _indicesUsers);
        final TableInfo _existingUsers = TableInfo.read(db, "users");
        if (!_infoUsers.equals(_existingUsers)) {
          return new RoomOpenHelper.ValidationResult(false, "users(com.arogyanidhi.data.database.UserEntity).\n"
                  + " Expected:\n" + _infoUsers + "\n"
                  + " Found:\n" + _existingUsers);
        }
        final HashMap<String, TableInfo.Column> _columnsUserProfiles = new HashMap<String, TableInfo.Column>(11);
        _columnsUserProfiles.put("userId", new TableInfo.Column("userId", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("income", new TableInfo.Column("income", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("incomeCategory", new TableInfo.Column("incomeCategory", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("occupation", new TableInfo.Column("occupation", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("bplStatus", new TableInfo.Column("bplStatus", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("familySize", new TableInfo.Column("familySize", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("genderHeadOfFamily", new TableInfo.Column("genderHeadOfFamily", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("ageHeadOfFamily", new TableInfo.Column("ageHeadOfFamily", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("district", new TableInfo.Column("district", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUserProfiles.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUserProfiles = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesUserProfiles = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUserProfiles = new TableInfo("user_profiles", _columnsUserProfiles, _foreignKeysUserProfiles, _indicesUserProfiles);
        final TableInfo _existingUserProfiles = TableInfo.read(db, "user_profiles");
        if (!_infoUserProfiles.equals(_existingUserProfiles)) {
          return new RoomOpenHelper.ValidationResult(false, "user_profiles(com.arogyanidhi.data.database.UserProfileEntity).\n"
                  + " Expected:\n" + _infoUserProfiles + "\n"
                  + " Found:\n" + _existingUserProfiles);
        }
        final HashMap<String, TableInfo.Column> _columnsQuizResponses = new HashMap<String, TableInfo.Column>(6);
        _columnsQuizResponses.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuizResponses.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuizResponses.put("questionId", new TableInfo.Column("questionId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuizResponses.put("answer", new TableInfo.Column("answer", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuizResponses.put("answerValue", new TableInfo.Column("answerValue", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsQuizResponses.put("timestamp", new TableInfo.Column("timestamp", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysQuizResponses = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesQuizResponses = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoQuizResponses = new TableInfo("quiz_responses", _columnsQuizResponses, _foreignKeysQuizResponses, _indicesQuizResponses);
        final TableInfo _existingQuizResponses = TableInfo.read(db, "quiz_responses");
        if (!_infoQuizResponses.equals(_existingQuizResponses)) {
          return new RoomOpenHelper.ValidationResult(false, "quiz_responses(com.arogyanidhi.data.database.QuizResponseEntity).\n"
                  + " Expected:\n" + _infoQuizResponses + "\n"
                  + " Found:\n" + _existingQuizResponses);
        }
        final HashMap<String, TableInfo.Column> _columnsSchemes = new HashMap<String, TableInfo.Column>(14);
        _columnsSchemes.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("nameEn", new TableInfo.Column("nameEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("nameHi", new TableInfo.Column("nameHi", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("descriptionEn", new TableInfo.Column("descriptionEn", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("descriptionHi", new TableInfo.Column("descriptionHi", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("categoryId", new TableInfo.Column("categoryId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("minIncomeLimit", new TableInfo.Column("minIncomeLimit", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("maxIncomeLimit", new TableInfo.Column("maxIncomeLimit", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("minFamilySize", new TableInfo.Column("minFamilySize", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("maxFamilySize", new TableInfo.Column("maxFamilySize", "INTEGER", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("bplRequired", new TableInfo.Column("bplRequired", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("requiredDocuments", new TableInfo.Column("requiredDocuments", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("benefits", new TableInfo.Column("benefits", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsSchemes.put("icon", new TableInfo.Column("icon", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysSchemes = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesSchemes = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoSchemes = new TableInfo("schemes", _columnsSchemes, _foreignKeysSchemes, _indicesSchemes);
        final TableInfo _existingSchemes = TableInfo.read(db, "schemes");
        if (!_infoSchemes.equals(_existingSchemes)) {
          return new RoomOpenHelper.ValidationResult(false, "schemes(com.arogyanidhi.data.database.SchemeEntity).\n"
                  + " Expected:\n" + _infoSchemes + "\n"
                  + " Found:\n" + _existingSchemes);
        }
        final HashMap<String, TableInfo.Column> _columnsEligibilityResults = new HashMap<String, TableInfo.Column>(9);
        _columnsEligibilityResults.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("userId", new TableInfo.Column("userId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("quizResponseId", new TableInfo.Column("quizResponseId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("schemeId", new TableInfo.Column("schemeId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("isEligible", new TableInfo.Column("isEligible", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("eligibilityScore", new TableInfo.Column("eligibilityScore", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("reason", new TableInfo.Column("reason", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsEligibilityResults.put("isBookmarked", new TableInfo.Column("isBookmarked", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysEligibilityResults = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesEligibilityResults = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoEligibilityResults = new TableInfo("eligibility_results", _columnsEligibilityResults, _foreignKeysEligibilityResults, _indicesEligibilityResults);
        final TableInfo _existingEligibilityResults = TableInfo.read(db, "eligibility_results");
        if (!_infoEligibilityResults.equals(_existingEligibilityResults)) {
          return new RoomOpenHelper.ValidationResult(false, "eligibility_results(com.arogyanidhi.data.database.EligibilityResultEntity).\n"
                  + " Expected:\n" + _infoEligibilityResults + "\n"
                  + " Found:\n" + _existingEligibilityResults);
        }
        final HashMap<String, TableInfo.Column> _columnsHospitals = new HashMap<String, TableInfo.Column>(11);
        _columnsHospitals.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("address", new TableInfo.Column("address", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("district", new TableInfo.Column("district", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("state", new TableInfo.Column("state", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("latitude", new TableInfo.Column("latitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("longitude", new TableInfo.Column("longitude", "REAL", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("phoneNumber", new TableInfo.Column("phoneNumber", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("acceptedSchemes", new TableInfo.Column("acceptedSchemes", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("rating", new TableInfo.Column("rating", "REAL", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsHospitals.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysHospitals = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesHospitals = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoHospitals = new TableInfo("hospitals", _columnsHospitals, _foreignKeysHospitals, _indicesHospitals);
        final TableInfo _existingHospitals = TableInfo.read(db, "hospitals");
        if (!_infoHospitals.equals(_existingHospitals)) {
          return new RoomOpenHelper.ValidationResult(false, "hospitals(com.arogyanidhi.data.database.HospitalEntity).\n"
                  + " Expected:\n" + _infoHospitals + "\n"
                  + " Found:\n" + _existingHospitals);
        }
        final HashMap<String, TableInfo.Column> _columnsDocumentChecklists = new HashMap<String, TableInfo.Column>(8);
        _columnsDocumentChecklists.put("id", new TableInfo.Column("id", "INTEGER", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("resultId", new TableInfo.Column("resultId", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("documentName", new TableInfo.Column("documentName", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("documentNameHi", new TableInfo.Column("documentNameHi", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("isCompleted", new TableInfo.Column("isCompleted", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("importance", new TableInfo.Column("importance", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("notes", new TableInfo.Column("notes", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsDocumentChecklists.put("lastUpdated", new TableInfo.Column("lastUpdated", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysDocumentChecklists = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesDocumentChecklists = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoDocumentChecklists = new TableInfo("document_checklists", _columnsDocumentChecklists, _foreignKeysDocumentChecklists, _indicesDocumentChecklists);
        final TableInfo _existingDocumentChecklists = TableInfo.read(db, "document_checklists");
        if (!_infoDocumentChecklists.equals(_existingDocumentChecklists)) {
          return new RoomOpenHelper.ValidationResult(false, "document_checklists(com.arogyanidhi.data.database.DocumentChecklistEntity).\n"
                  + " Expected:\n" + _infoDocumentChecklists + "\n"
                  + " Found:\n" + _existingDocumentChecklists);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "f68c6ec70ecad418fe2d52ba4d1fbe7b", "9062aab23f3e5b8df38e6acc6c661c2d");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "users","user_profiles","quiz_responses","schemes","eligibility_results","hospitals","document_checklists");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    try {
      super.beginTransaction();
      _db.execSQL("DELETE FROM `users`");
      _db.execSQL("DELETE FROM `user_profiles`");
      _db.execSQL("DELETE FROM `quiz_responses`");
      _db.execSQL("DELETE FROM `schemes`");
      _db.execSQL("DELETE FROM `eligibility_results`");
      _db.execSQL("DELETE FROM `hospitals`");
      _db.execSQL("DELETE FROM `document_checklists`");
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
    _typeConvertersMap.put(UserDao.class, UserDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(SchemeDao.class, SchemeDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(EligibilityResultDao.class, EligibilityResultDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(HospitalDao.class, HospitalDao_Impl.getRequiredConverters());
    _typeConvertersMap.put(DocumentChecklistDao.class, DocumentChecklistDao_Impl.getRequiredConverters());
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
  public SchemeDao schemeDao() {
    if (_schemeDao != null) {
      return _schemeDao;
    } else {
      synchronized(this) {
        if(_schemeDao == null) {
          _schemeDao = new SchemeDao_Impl(this);
        }
        return _schemeDao;
      }
    }
  }

  @Override
  public EligibilityResultDao eligibilityResultDao() {
    if (_eligibilityResultDao != null) {
      return _eligibilityResultDao;
    } else {
      synchronized(this) {
        if(_eligibilityResultDao == null) {
          _eligibilityResultDao = new EligibilityResultDao_Impl(this);
        }
        return _eligibilityResultDao;
      }
    }
  }

  @Override
  public HospitalDao hospitalDao() {
    if (_hospitalDao != null) {
      return _hospitalDao;
    } else {
      synchronized(this) {
        if(_hospitalDao == null) {
          _hospitalDao = new HospitalDao_Impl(this);
        }
        return _hospitalDao;
      }
    }
  }

  @Override
  public DocumentChecklistDao documentChecklistDao() {
    if (_documentChecklistDao != null) {
      return _documentChecklistDao;
    } else {
      synchronized(this) {
        if(_documentChecklistDao == null) {
          _documentChecklistDao = new DocumentChecklistDao_Impl(this);
        }
        return _documentChecklistDao;
      }
    }
  }
}
