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
public final class DocumentChecklistDao_Impl implements DocumentChecklistDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DocumentChecklistEntity> __insertionAdapterOfDocumentChecklistEntity;

  private final EntityDeletionOrUpdateAdapter<DocumentChecklistEntity> __updateAdapterOfDocumentChecklistEntity;

  public DocumentChecklistDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDocumentChecklistEntity = new EntityInsertionAdapter<DocumentChecklistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `document_checklists` (`id`,`resultId`,`documentName`,`documentNameHi`,`isCompleted`,`importance`,`notes`,`lastUpdated`) VALUES (nullif(?, 0),?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DocumentChecklistEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getResultId());
        statement.bindString(3, entity.getDocumentName());
        statement.bindString(4, entity.getDocumentNameHi());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindString(6, entity.getImportance());
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
        statement.bindLong(8, entity.getLastUpdated());
      }
    };
    this.__updateAdapterOfDocumentChecklistEntity = new EntityDeletionOrUpdateAdapter<DocumentChecklistEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `document_checklists` SET `id` = ?,`resultId` = ?,`documentName` = ?,`documentNameHi` = ?,`isCompleted` = ?,`importance` = ?,`notes` = ?,`lastUpdated` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DocumentChecklistEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindLong(2, entity.getResultId());
        statement.bindString(3, entity.getDocumentName());
        statement.bindString(4, entity.getDocumentNameHi());
        final int _tmp = entity.isCompleted() ? 1 : 0;
        statement.bindLong(5, _tmp);
        statement.bindString(6, entity.getImportance());
        if (entity.getNotes() == null) {
          statement.bindNull(7);
        } else {
          statement.bindString(7, entity.getNotes());
        }
        statement.bindLong(8, entity.getLastUpdated());
        statement.bindLong(9, entity.getId());
      }
    };
  }

  @Override
  public Object upsertAll(final List<DocumentChecklistEntity> items,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfDocumentChecklistEntity.insert(items);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateChecklist(final DocumentChecklistEntity checklist,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDocumentChecklistEntity.handle(checklist);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object getChecklistByResult(final int resultId,
      final Continuation<? super List<DocumentChecklistEntity>> $completion) {
    final String _sql = "SELECT * FROM document_checklists WHERE resultId = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, resultId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<DocumentChecklistEntity>>() {
      @Override
      @NonNull
      public List<DocumentChecklistEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfResultId = CursorUtil.getColumnIndexOrThrow(_cursor, "resultId");
          final int _cursorIndexOfDocumentName = CursorUtil.getColumnIndexOrThrow(_cursor, "documentName");
          final int _cursorIndexOfDocumentNameHi = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNameHi");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "isCompleted");
          final int _cursorIndexOfImportance = CursorUtil.getColumnIndexOrThrow(_cursor, "importance");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfLastUpdated = CursorUtil.getColumnIndexOrThrow(_cursor, "lastUpdated");
          final List<DocumentChecklistEntity> _result = new ArrayList<DocumentChecklistEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DocumentChecklistEntity _item;
            final int _tmpId;
            _tmpId = _cursor.getInt(_cursorIndexOfId);
            final int _tmpResultId;
            _tmpResultId = _cursor.getInt(_cursorIndexOfResultId);
            final String _tmpDocumentName;
            _tmpDocumentName = _cursor.getString(_cursorIndexOfDocumentName);
            final String _tmpDocumentNameHi;
            _tmpDocumentNameHi = _cursor.getString(_cursorIndexOfDocumentNameHi);
            final boolean _tmpIsCompleted;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsCompleted);
            _tmpIsCompleted = _tmp != 0;
            final String _tmpImportance;
            _tmpImportance = _cursor.getString(_cursorIndexOfImportance);
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final long _tmpLastUpdated;
            _tmpLastUpdated = _cursor.getLong(_cursorIndexOfLastUpdated);
            _item = new DocumentChecklistEntity(_tmpId,_tmpResultId,_tmpDocumentName,_tmpDocumentNameHi,_tmpIsCompleted,_tmpImportance,_tmpNotes,_tmpLastUpdated);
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
