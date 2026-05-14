package com.arogyanidhi.data.database;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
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

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class EligibilityResultDao_Impl implements EligibilityResultDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<EligibilityResultEntity> __insertionAdapterOfEligibilityResultEntity;

  private final EntityDeletionOrUpdateAdapter<EligibilityResultEntity> __updateAdapterOfEligibilityResultEntity;

  public EligibilityResultDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfEligibilityResultEntity = new EntityInsertionAdapter<EligibilityResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `eligibility_results` (`id`,`userId`,`quizResponseId`,`schemeId`,`isEligible`,`eligibilityScore`,`reason`,`createdAt`,`isBookmarked`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EligibilityResultEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getQuizResponseId());
        statement.bindLong(4, entity.getSchemeId());
        final int _tmp = entity.isEligible() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindDouble(6, entity.getEligibilityScore());
        statement.bindString(7, entity.getReason());
        statement.bindLong(8, entity.getCreatedAt());
        final int _tmp_1 = entity.isBookmarked() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
      }
    };
    this.__updateAdapterOfEligibilityResultEntity = new EntityDeletionOrUpdateAdapter<EligibilityResultEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `eligibility_results` SET `id` = ?,`userId` = ?,`quizResponseId` = ?,`schemeId` = ?,`isEligible` = ?,`eligibilityScore` = ?,`reason` = ?,`createdAt` = ?,`isBookmarked` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final EligibilityResultEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getUserId());
        statement.bindLong(3, entity.getQuizResponseId());
        statement.bindLong(4, entity.getSchemeId());
        final int _tmp = entity.isEligible() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindDouble(6, entity.getEligibilityScore());
        statement.bindString(7, entity.getReason());
        statement.bindLong(8, entity.getCreatedAt());
        final int _tmp_1 = entity.isBookmarked() ? 1 : 0;
        statement.bindLong(9, _tmp_1);
        statement.bindLong(10, entity.getId());
      }
    };
  }

  @Override
  public Object insertResult(final EligibilityResultEntity result,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfEligibilityResultEntity.insertAndReturnId(result);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateResult(final EligibilityResultEntity result,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfEligibilityResultEntity.handle(result);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getUserResults(final int userId,
      final Continuation<? super List<EligibilityResultEntity>> $completion) {
    final String _sql = "SELECT * FROM eligibility_results WHERE userId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, userId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<EligibilityResultEntity>>() {
      @Override
      @NonNull
      public List<EligibilityResultEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfQuizResponseId = CursorUtil.getColumnIndexOrThrow(_cursor, "quizResponseId");
          final int _cursorIndexOfSchemeId = CursorUtil.getColumnIndexOrThrow(_cursor, "schemeId");
          final int _cursorIndexOfIsEligible = CursorUtil.getColumnIndexOrThrow(_cursor, "isEligible");
          final int _cursorIndexOfEligibilityScore = CursorUtil.getColumnIndexOrThrow(_cursor, "eligibilityScore");
          final int _cursorIndexOfReason = CursorUtil.getColumnIndexOrThrow(_cursor, "reason");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfIsBookmarked = CursorUtil.getColumnIndexOrThrow(_cursor, "isBookmarked");
          final List<EligibilityResultEntity> _result = new ArrayList<EligibilityResultEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final EligibilityResultEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpUserId;
            _tmpUserId = _cursor.getInt(_cursorIndexOfUserId);
            final int _tmpQuizResponseId;
            _tmpQuizResponseId = _cursor.getInt(_cursorIndexOfQuizResponseId);
            final int _tmpSchemeId;
            _tmpSchemeId = _cursor.getInt(_cursorIndexOfSchemeId);
            final boolean _tmpIsEligible;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsEligible);
            _tmpIsEligible = _tmp != 0;
            final float _tmpEligibilityScore;
            _tmpEligibilityScore = _cursor.getFloat(_cursorIndexOfEligibilityScore);
            final String _tmpReason;
            _tmpReason = _cursor.getString(_cursorIndexOfReason);
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final boolean _tmpIsBookmarked;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsBookmarked);
            _tmpIsBookmarked = _tmp_1 != 0;
            _item = new EligibilityResultEntity(_tmpId,_tmpUserId,_tmpQuizResponseId,_tmpSchemeId,_tmpIsEligible,_tmpEligibilityScore,_tmpReason,_tmpCreatedAt,_tmpIsBookmarked);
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
