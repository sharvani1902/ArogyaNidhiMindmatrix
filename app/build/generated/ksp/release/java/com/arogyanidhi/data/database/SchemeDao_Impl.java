package com.arogyanidhi.data.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Double;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.StringBuilder;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class SchemeDao_Impl implements SchemeDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<SchemeEntity> __insertionAdapterOfSchemeEntity;

  public SchemeDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfSchemeEntity = new EntityInsertionAdapter<SchemeEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `schemes` (`id`,`nameEn`,`nameHi`,`descriptionEn`,`descriptionHi`,`categoryId`,`minIncomeLimit`,`maxIncomeLimit`,`minFamilySize`,`maxFamilySize`,`bplRequired`,`requiredDocuments`,`benefits`,`icon`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final SchemeEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getNameEn());
        statement.bindString(3, entity.getNameHi());
        statement.bindString(4, entity.getDescriptionEn());
        statement.bindString(5, entity.getDescriptionHi());
        statement.bindLong(6, entity.getCategoryId());
        if (entity.getMinIncomeLimit() == null) {
          statement.bindNull(7);
        } else {
          statement.bindDouble(7, entity.getMinIncomeLimit());
        }
        if (entity.getMaxIncomeLimit() == null) {
          statement.bindNull(8);
        } else {
          statement.bindDouble(8, entity.getMaxIncomeLimit());
        }
        if (entity.getMinFamilySize() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getMinFamilySize());
        }
        if (entity.getMaxFamilySize() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getMaxFamilySize());
        }
        final int _tmp = entity.getBplRequired() ? 1 : 0;
        statement.bindLong(11, _tmp);
        statement.bindString(12, entity.getRequiredDocuments());
        statement.bindString(13, entity.getBenefits());
        if (entity.getIcon() == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.getIcon());
        }
      }
    };
  }

  @Override
  public Object upsertAll(final List<SchemeEntity> schemes,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfSchemeEntity.insert(schemes);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getAllSchemes(final Continuation<? super List<SchemeEntity>> $completion) {
    final String _sql = "SELECT * FROM schemes ORDER BY nameEn ASC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SchemeEntity>>() {
      @Override
      @NonNull
      public List<SchemeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameHi = CursorUtil.getColumnIndexOrThrow(_cursor, "nameHi");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionHi = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionHi");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
          final int _cursorIndexOfMinIncomeLimit = CursorUtil.getColumnIndexOrThrow(_cursor, "minIncomeLimit");
          final int _cursorIndexOfMaxIncomeLimit = CursorUtil.getColumnIndexOrThrow(_cursor, "maxIncomeLimit");
          final int _cursorIndexOfMinFamilySize = CursorUtil.getColumnIndexOrThrow(_cursor, "minFamilySize");
          final int _cursorIndexOfMaxFamilySize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxFamilySize");
          final int _cursorIndexOfBplRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bplRequired");
          final int _cursorIndexOfRequiredDocuments = CursorUtil.getColumnIndexOrThrow(_cursor, "requiredDocuments");
          final int _cursorIndexOfBenefits = CursorUtil.getColumnIndexOrThrow(_cursor, "benefits");
          final int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
          final List<SchemeEntity> _result = new ArrayList<SchemeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SchemeEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNameEn;
            _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            final String _tmpNameHi;
            _tmpNameHi = _cursor.getString(_cursorIndexOfNameHi);
            final String _tmpDescriptionEn;
            _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            final String _tmpDescriptionHi;
            _tmpDescriptionHi = _cursor.getString(_cursorIndexOfDescriptionHi);
            final int _tmpCategoryId;
            _tmpCategoryId = _cursor.getInt(_cursorIndexOfCategoryId);
            final Double _tmpMinIncomeLimit;
            if (_cursor.isNull(_cursorIndexOfMinIncomeLimit)) {
              _tmpMinIncomeLimit = null;
            } else {
              _tmpMinIncomeLimit = _cursor.getDouble(_cursorIndexOfMinIncomeLimit);
            }
            final Double _tmpMaxIncomeLimit;
            if (_cursor.isNull(_cursorIndexOfMaxIncomeLimit)) {
              _tmpMaxIncomeLimit = null;
            } else {
              _tmpMaxIncomeLimit = _cursor.getDouble(_cursorIndexOfMaxIncomeLimit);
            }
            final Integer _tmpMinFamilySize;
            if (_cursor.isNull(_cursorIndexOfMinFamilySize)) {
              _tmpMinFamilySize = null;
            } else {
              _tmpMinFamilySize = _cursor.getInt(_cursorIndexOfMinFamilySize);
            }
            final Integer _tmpMaxFamilySize;
            if (_cursor.isNull(_cursorIndexOfMaxFamilySize)) {
              _tmpMaxFamilySize = null;
            } else {
              _tmpMaxFamilySize = _cursor.getInt(_cursorIndexOfMaxFamilySize);
            }
            final boolean _tmpBplRequired;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfBplRequired);
            _tmpBplRequired = _tmp != 0;
            final String _tmpRequiredDocuments;
            _tmpRequiredDocuments = _cursor.getString(_cursorIndexOfRequiredDocuments);
            final String _tmpBenefits;
            _tmpBenefits = _cursor.getString(_cursorIndexOfBenefits);
            final String _tmpIcon;
            if (_cursor.isNull(_cursorIndexOfIcon)) {
              _tmpIcon = null;
            } else {
              _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
            }
            _item = new SchemeEntity(_tmpId,_tmpNameEn,_tmpNameHi,_tmpDescriptionEn,_tmpDescriptionHi,_tmpCategoryId,_tmpMinIncomeLimit,_tmpMaxIncomeLimit,_tmpMinFamilySize,_tmpMaxFamilySize,_tmpBplRequired,_tmpRequiredDocuments,_tmpBenefits,_tmpIcon);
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

  @Override
  public Object getSchemesByIds(final List<Integer> ids,
      final Continuation<? super List<SchemeEntity>> $completion) {
    final StringBuilder _stringBuilder = StringUtil.newStringBuilder();
    _stringBuilder.append("SELECT * FROM schemes WHERE id IN (");
    final int _inputSize = ids.size();
    StringUtil.appendPlaceholders(_stringBuilder, _inputSize);
    _stringBuilder.append(")");
    final String _sql = _stringBuilder.toString();
    final int _argCount = 0 + _inputSize;
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, _argCount);
    int _argIndex = 1;
    for (int _item : ids) {
      _statement.bindLong(_argIndex, _item);
      _argIndex++;
    }
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<SchemeEntity>>() {
      @Override
      @NonNull
      public List<SchemeEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNameEn = CursorUtil.getColumnIndexOrThrow(_cursor, "nameEn");
          final int _cursorIndexOfNameHi = CursorUtil.getColumnIndexOrThrow(_cursor, "nameHi");
          final int _cursorIndexOfDescriptionEn = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionEn");
          final int _cursorIndexOfDescriptionHi = CursorUtil.getColumnIndexOrThrow(_cursor, "descriptionHi");
          final int _cursorIndexOfCategoryId = CursorUtil.getColumnIndexOrThrow(_cursor, "categoryId");
          final int _cursorIndexOfMinIncomeLimit = CursorUtil.getColumnIndexOrThrow(_cursor, "minIncomeLimit");
          final int _cursorIndexOfMaxIncomeLimit = CursorUtil.getColumnIndexOrThrow(_cursor, "maxIncomeLimit");
          final int _cursorIndexOfMinFamilySize = CursorUtil.getColumnIndexOrThrow(_cursor, "minFamilySize");
          final int _cursorIndexOfMaxFamilySize = CursorUtil.getColumnIndexOrThrow(_cursor, "maxFamilySize");
          final int _cursorIndexOfBplRequired = CursorUtil.getColumnIndexOrThrow(_cursor, "bplRequired");
          final int _cursorIndexOfRequiredDocuments = CursorUtil.getColumnIndexOrThrow(_cursor, "requiredDocuments");
          final int _cursorIndexOfBenefits = CursorUtil.getColumnIndexOrThrow(_cursor, "benefits");
          final int _cursorIndexOfIcon = CursorUtil.getColumnIndexOrThrow(_cursor, "icon");
          final List<SchemeEntity> _result = new ArrayList<SchemeEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final SchemeEntity _item_1;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final String _tmpNameEn;
            _tmpNameEn = _cursor.getString(_cursorIndexOfNameEn);
            final String _tmpNameHi;
            _tmpNameHi = _cursor.getString(_cursorIndexOfNameHi);
            final String _tmpDescriptionEn;
            _tmpDescriptionEn = _cursor.getString(_cursorIndexOfDescriptionEn);
            final String _tmpDescriptionHi;
            _tmpDescriptionHi = _cursor.getString(_cursorIndexOfDescriptionHi);
            final int _tmpCategoryId;
            _tmpCategoryId = _cursor.getInt(_cursorIndexOfCategoryId);
            final Double _tmpMinIncomeLimit;
            if (_cursor.isNull(_cursorIndexOfMinIncomeLimit)) {
              _tmpMinIncomeLimit = null;
            } else {
              _tmpMinIncomeLimit = _cursor.getDouble(_cursorIndexOfMinIncomeLimit);
            }
            final Double _tmpMaxIncomeLimit;
            if (_cursor.isNull(_cursorIndexOfMaxIncomeLimit)) {
              _tmpMaxIncomeLimit = null;
            } else {
              _tmpMaxIncomeLimit = _cursor.getDouble(_cursorIndexOfMaxIncomeLimit);
            }
            final Integer _tmpMinFamilySize;
            if (_cursor.isNull(_cursorIndexOfMinFamilySize)) {
              _tmpMinFamilySize = null;
            } else {
              _tmpMinFamilySize = _cursor.getInt(_cursorIndexOfMinFamilySize);
            }
            final Integer _tmpMaxFamilySize;
            if (_cursor.isNull(_cursorIndexOfMaxFamilySize)) {
              _tmpMaxFamilySize = null;
            } else {
              _tmpMaxFamilySize = _cursor.getInt(_cursorIndexOfMaxFamilySize);
            }
            final boolean _tmpBplRequired;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfBplRequired);
            _tmpBplRequired = _tmp != 0;
            final String _tmpRequiredDocuments;
            _tmpRequiredDocuments = _cursor.getString(_cursorIndexOfRequiredDocuments);
            final String _tmpBenefits;
            _tmpBenefits = _cursor.getString(_cursorIndexOfBenefits);
            final String _tmpIcon;
            if (_cursor.isNull(_cursorIndexOfIcon)) {
              _tmpIcon = null;
            } else {
              _tmpIcon = _cursor.getString(_cursorIndexOfIcon);
            }
            _item_1 = new SchemeEntity(_tmpId,_tmpNameEn,_tmpNameHi,_tmpDescriptionEn,_tmpDescriptionHi,_tmpCategoryId,_tmpMinIncomeLimit,_tmpMaxIncomeLimit,_tmpMinFamilySize,_tmpMaxFamilySize,_tmpBplRequired,_tmpRequiredDocuments,_tmpBenefits,_tmpIcon);
            _result.add(_item_1);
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
