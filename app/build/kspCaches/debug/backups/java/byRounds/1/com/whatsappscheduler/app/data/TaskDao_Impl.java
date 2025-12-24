package com.whatsappscheduler.app.data;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class TaskDao_Impl implements TaskDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ScheduledTask> __insertionAdapterOfScheduledTask;

  private final Converters __converters = new Converters();

  private final EntityDeletionOrUpdateAdapter<ScheduledTask> __deletionAdapterOfScheduledTask;

  private final EntityDeletionOrUpdateAdapter<ScheduledTask> __updateAdapterOfScheduledTask;

  private final SharedSQLiteStatement __preparedStmtOfDeleteTaskById;

  private final SharedSQLiteStatement __preparedStmtOfSetTaskEnabled;

  private final SharedSQLiteStatement __preparedStmtOfUpdateRemainingSends;

  private final SharedSQLiteStatement __preparedStmtOfUpdateCurrentSendIndex;

  public TaskDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfScheduledTask = new EntityInsertionAdapter<ScheduledTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `scheduled_tasks` (`id`,`message`,`recipients`,`attachments`,`scheduleTimes`,`sendCount`,`remainingSends`,`isEnabled`,`createdAt`,`schedulingMode`,`repeatInterval`,`currentSendIndex`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScheduledTask entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getMessage());
        final String _tmp = __converters.fromContactList(entity.getRecipients());
        statement.bindString(3, _tmp);
        final String _tmp_1 = __converters.fromAttachmentList(entity.getAttachments());
        statement.bindString(4, _tmp_1);
        final String _tmp_2 = __converters.fromLongList(entity.getScheduleTimes());
        statement.bindString(5, _tmp_2);
        statement.bindLong(6, entity.getSendCount());
        statement.bindLong(7, entity.getRemainingSends());
        final int _tmp_3 = entity.isEnabled() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        statement.bindLong(9, entity.getCreatedAt());
        final String _tmp_4 = __converters.fromSchedulingMode(entity.getSchedulingMode());
        statement.bindString(10, _tmp_4);
        if (entity.getRepeatInterval() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getRepeatInterval());
        }
        statement.bindLong(12, entity.getCurrentSendIndex());
      }
    };
    this.__deletionAdapterOfScheduledTask = new EntityDeletionOrUpdateAdapter<ScheduledTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `scheduled_tasks` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScheduledTask entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfScheduledTask = new EntityDeletionOrUpdateAdapter<ScheduledTask>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `scheduled_tasks` SET `id` = ?,`message` = ?,`recipients` = ?,`attachments` = ?,`scheduleTimes` = ?,`sendCount` = ?,`remainingSends` = ?,`isEnabled` = ?,`createdAt` = ?,`schedulingMode` = ?,`repeatInterval` = ?,`currentSendIndex` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ScheduledTask entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getMessage());
        final String _tmp = __converters.fromContactList(entity.getRecipients());
        statement.bindString(3, _tmp);
        final String _tmp_1 = __converters.fromAttachmentList(entity.getAttachments());
        statement.bindString(4, _tmp_1);
        final String _tmp_2 = __converters.fromLongList(entity.getScheduleTimes());
        statement.bindString(5, _tmp_2);
        statement.bindLong(6, entity.getSendCount());
        statement.bindLong(7, entity.getRemainingSends());
        final int _tmp_3 = entity.isEnabled() ? 1 : 0;
        statement.bindLong(8, _tmp_3);
        statement.bindLong(9, entity.getCreatedAt());
        final String _tmp_4 = __converters.fromSchedulingMode(entity.getSchedulingMode());
        statement.bindString(10, _tmp_4);
        if (entity.getRepeatInterval() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getRepeatInterval());
        }
        statement.bindLong(12, entity.getCurrentSendIndex());
        statement.bindLong(13, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteTaskById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM scheduled_tasks WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfSetTaskEnabled = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE scheduled_tasks SET isEnabled = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateRemainingSends = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE scheduled_tasks SET remainingSends = ? WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfUpdateCurrentSendIndex = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE scheduled_tasks SET currentSendIndex = ? WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertTask(final ScheduledTask task, final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfScheduledTask.insertAndReturnId(task);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTask(final ScheduledTask task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfScheduledTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateTask(final ScheduledTask task, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfScheduledTask.handle(task);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteTaskById(final long taskId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteTaskById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, taskId);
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
          __preparedStmtOfDeleteTaskById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object setTaskEnabled(final long taskId, final boolean enabled,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfSetTaskEnabled.acquire();
        int _argIndex = 1;
        final int _tmp = enabled ? 1 : 0;
        _stmt.bindLong(_argIndex, _tmp);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, taskId);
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
          __preparedStmtOfSetTaskEnabled.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateRemainingSends(final long taskId, final int count,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateRemainingSends.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, count);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, taskId);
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
          __preparedStmtOfUpdateRemainingSends.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object updateCurrentSendIndex(final long taskId, final int index,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfUpdateCurrentSendIndex.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, index);
        _argIndex = 2;
        _stmt.bindLong(_argIndex, taskId);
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
          __preparedStmtOfUpdateCurrentSendIndex.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ScheduledTask>> getAllTasks() {
    final String _sql = "SELECT * FROM scheduled_tasks ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"scheduled_tasks"}, new Callable<List<ScheduledTask>>() {
      @Override
      @NonNull
      public List<ScheduledTask> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfRecipients = CursorUtil.getColumnIndexOrThrow(_cursor, "recipients");
          final int _cursorIndexOfAttachments = CursorUtil.getColumnIndexOrThrow(_cursor, "attachments");
          final int _cursorIndexOfScheduleTimes = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduleTimes");
          final int _cursorIndexOfSendCount = CursorUtil.getColumnIndexOrThrow(_cursor, "sendCount");
          final int _cursorIndexOfRemainingSends = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingSends");
          final int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "isEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfSchedulingMode = CursorUtil.getColumnIndexOrThrow(_cursor, "schedulingMode");
          final int _cursorIndexOfRepeatInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatInterval");
          final int _cursorIndexOfCurrentSendIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "currentSendIndex");
          final List<ScheduledTask> _result = new ArrayList<ScheduledTask>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduledTask _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final List<Contact> _tmpRecipients;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfRecipients);
            _tmpRecipients = __converters.toContactList(_tmp);
            final List<Attachment> _tmpAttachments;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAttachments);
            _tmpAttachments = __converters.toAttachmentList(_tmp_1);
            final List<Long> _tmpScheduleTimes;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfScheduleTimes);
            _tmpScheduleTimes = __converters.toLongList(_tmp_2);
            final int _tmpSendCount;
            _tmpSendCount = _cursor.getInt(_cursorIndexOfSendCount);
            final int _tmpRemainingSends;
            _tmpRemainingSends = _cursor.getInt(_cursorIndexOfRemainingSends);
            final boolean _tmpIsEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsEnabled);
            _tmpIsEnabled = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final SchedulingMode _tmpSchedulingMode;
            final String _tmp_4;
            _tmp_4 = _cursor.getString(_cursorIndexOfSchedulingMode);
            _tmpSchedulingMode = __converters.toSchedulingMode(_tmp_4);
            final Integer _tmpRepeatInterval;
            if (_cursor.isNull(_cursorIndexOfRepeatInterval)) {
              _tmpRepeatInterval = null;
            } else {
              _tmpRepeatInterval = _cursor.getInt(_cursorIndexOfRepeatInterval);
            }
            final int _tmpCurrentSendIndex;
            _tmpCurrentSendIndex = _cursor.getInt(_cursorIndexOfCurrentSendIndex);
            _item = new ScheduledTask(_tmpId,_tmpMessage,_tmpRecipients,_tmpAttachments,_tmpScheduleTimes,_tmpSendCount,_tmpRemainingSends,_tmpIsEnabled,_tmpCreatedAt,_tmpSchedulingMode,_tmpRepeatInterval,_tmpCurrentSendIndex);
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
  public Object getTaskById(final long taskId,
      final Continuation<? super ScheduledTask> $completion) {
    final String _sql = "SELECT * FROM scheduled_tasks WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, taskId);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ScheduledTask>() {
      @Override
      @Nullable
      public ScheduledTask call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfRecipients = CursorUtil.getColumnIndexOrThrow(_cursor, "recipients");
          final int _cursorIndexOfAttachments = CursorUtil.getColumnIndexOrThrow(_cursor, "attachments");
          final int _cursorIndexOfScheduleTimes = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduleTimes");
          final int _cursorIndexOfSendCount = CursorUtil.getColumnIndexOrThrow(_cursor, "sendCount");
          final int _cursorIndexOfRemainingSends = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingSends");
          final int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "isEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfSchedulingMode = CursorUtil.getColumnIndexOrThrow(_cursor, "schedulingMode");
          final int _cursorIndexOfRepeatInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatInterval");
          final int _cursorIndexOfCurrentSendIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "currentSendIndex");
          final ScheduledTask _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final List<Contact> _tmpRecipients;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfRecipients);
            _tmpRecipients = __converters.toContactList(_tmp);
            final List<Attachment> _tmpAttachments;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAttachments);
            _tmpAttachments = __converters.toAttachmentList(_tmp_1);
            final List<Long> _tmpScheduleTimes;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfScheduleTimes);
            _tmpScheduleTimes = __converters.toLongList(_tmp_2);
            final int _tmpSendCount;
            _tmpSendCount = _cursor.getInt(_cursorIndexOfSendCount);
            final int _tmpRemainingSends;
            _tmpRemainingSends = _cursor.getInt(_cursorIndexOfRemainingSends);
            final boolean _tmpIsEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsEnabled);
            _tmpIsEnabled = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final SchedulingMode _tmpSchedulingMode;
            final String _tmp_4;
            _tmp_4 = _cursor.getString(_cursorIndexOfSchedulingMode);
            _tmpSchedulingMode = __converters.toSchedulingMode(_tmp_4);
            final Integer _tmpRepeatInterval;
            if (_cursor.isNull(_cursorIndexOfRepeatInterval)) {
              _tmpRepeatInterval = null;
            } else {
              _tmpRepeatInterval = _cursor.getInt(_cursorIndexOfRepeatInterval);
            }
            final int _tmpCurrentSendIndex;
            _tmpCurrentSendIndex = _cursor.getInt(_cursorIndexOfCurrentSendIndex);
            _result = new ScheduledTask(_tmpId,_tmpMessage,_tmpRecipients,_tmpAttachments,_tmpScheduleTimes,_tmpSendCount,_tmpRemainingSends,_tmpIsEnabled,_tmpCreatedAt,_tmpSchedulingMode,_tmpRepeatInterval,_tmpCurrentSendIndex);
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

  @Override
  public Object getEnabledTasks(final Continuation<? super List<ScheduledTask>> $completion) {
    final String _sql = "SELECT * FROM scheduled_tasks WHERE isEnabled = 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<List<ScheduledTask>>() {
      @Override
      @NonNull
      public List<ScheduledTask> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfMessage = CursorUtil.getColumnIndexOrThrow(_cursor, "message");
          final int _cursorIndexOfRecipients = CursorUtil.getColumnIndexOrThrow(_cursor, "recipients");
          final int _cursorIndexOfAttachments = CursorUtil.getColumnIndexOrThrow(_cursor, "attachments");
          final int _cursorIndexOfScheduleTimes = CursorUtil.getColumnIndexOrThrow(_cursor, "scheduleTimes");
          final int _cursorIndexOfSendCount = CursorUtil.getColumnIndexOrThrow(_cursor, "sendCount");
          final int _cursorIndexOfRemainingSends = CursorUtil.getColumnIndexOrThrow(_cursor, "remainingSends");
          final int _cursorIndexOfIsEnabled = CursorUtil.getColumnIndexOrThrow(_cursor, "isEnabled");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfSchedulingMode = CursorUtil.getColumnIndexOrThrow(_cursor, "schedulingMode");
          final int _cursorIndexOfRepeatInterval = CursorUtil.getColumnIndexOrThrow(_cursor, "repeatInterval");
          final int _cursorIndexOfCurrentSendIndex = CursorUtil.getColumnIndexOrThrow(_cursor, "currentSendIndex");
          final List<ScheduledTask> _result = new ArrayList<ScheduledTask>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ScheduledTask _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpMessage;
            _tmpMessage = _cursor.getString(_cursorIndexOfMessage);
            final List<Contact> _tmpRecipients;
            final String _tmp;
            _tmp = _cursor.getString(_cursorIndexOfRecipients);
            _tmpRecipients = __converters.toContactList(_tmp);
            final List<Attachment> _tmpAttachments;
            final String _tmp_1;
            _tmp_1 = _cursor.getString(_cursorIndexOfAttachments);
            _tmpAttachments = __converters.toAttachmentList(_tmp_1);
            final List<Long> _tmpScheduleTimes;
            final String _tmp_2;
            _tmp_2 = _cursor.getString(_cursorIndexOfScheduleTimes);
            _tmpScheduleTimes = __converters.toLongList(_tmp_2);
            final int _tmpSendCount;
            _tmpSendCount = _cursor.getInt(_cursorIndexOfSendCount);
            final int _tmpRemainingSends;
            _tmpRemainingSends = _cursor.getInt(_cursorIndexOfRemainingSends);
            final boolean _tmpIsEnabled;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsEnabled);
            _tmpIsEnabled = _tmp_3 != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final SchedulingMode _tmpSchedulingMode;
            final String _tmp_4;
            _tmp_4 = _cursor.getString(_cursorIndexOfSchedulingMode);
            _tmpSchedulingMode = __converters.toSchedulingMode(_tmp_4);
            final Integer _tmpRepeatInterval;
            if (_cursor.isNull(_cursorIndexOfRepeatInterval)) {
              _tmpRepeatInterval = null;
            } else {
              _tmpRepeatInterval = _cursor.getInt(_cursorIndexOfRepeatInterval);
            }
            final int _tmpCurrentSendIndex;
            _tmpCurrentSendIndex = _cursor.getInt(_cursorIndexOfCurrentSendIndex);
            _item = new ScheduledTask(_tmpId,_tmpMessage,_tmpRecipients,_tmpAttachments,_tmpScheduleTimes,_tmpSendCount,_tmpRemainingSends,_tmpIsEnabled,_tmpCreatedAt,_tmpSchedulingMode,_tmpRepeatInterval,_tmpCurrentSendIndex);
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
