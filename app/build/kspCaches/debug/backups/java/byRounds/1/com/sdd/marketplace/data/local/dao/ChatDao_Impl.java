package com.sdd.marketplace.data.local.dao;

import android.database.Cursor;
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
import com.sdd.marketplace.data.local.entities.ChatEntity;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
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
public final class ChatDao_Impl implements ChatDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ChatEntity> __insertionAdapterOfChatEntity;

  private final EntityDeletionOrUpdateAdapter<ChatEntity> __updateAdapterOfChatEntity;

  private final SharedSQLiteStatement __preparedStmtOfMarkChatRead;

  private final SharedSQLiteStatement __preparedStmtOfDeleteChat;

  public ChatDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfChatEntity = new EntityInsertionAdapter<ChatEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `chats` (`id`,`participantIds`,`participantNamesJson`,`lastMessageContent`,`lastMessageSentAt`,`lastMessageType`,`unreadCount`,`productId`,`productTitle`,`productImageUrl`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChatEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getParticipantIds());
        statement.bindString(3, entity.getParticipantNamesJson());
        if (entity.getLastMessageContent() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getLastMessageContent());
        }
        if (entity.getLastMessageSentAt() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLastMessageSentAt());
        }
        if (entity.getLastMessageType() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getLastMessageType());
        }
        statement.bindLong(7, entity.getUnreadCount());
        if (entity.getProductId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getProductId());
        }
        if (entity.getProductTitle() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getProductTitle());
        }
        if (entity.getProductImageUrl() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getProductImageUrl());
        }
        statement.bindString(11, entity.getCreatedAt());
        statement.bindString(12, entity.getUpdatedAt());
      }
    };
    this.__updateAdapterOfChatEntity = new EntityDeletionOrUpdateAdapter<ChatEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `chats` SET `id` = ?,`participantIds` = ?,`participantNamesJson` = ?,`lastMessageContent` = ?,`lastMessageSentAt` = ?,`lastMessageType` = ?,`unreadCount` = ?,`productId` = ?,`productTitle` = ?,`productImageUrl` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ChatEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getParticipantIds());
        statement.bindString(3, entity.getParticipantNamesJson());
        if (entity.getLastMessageContent() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getLastMessageContent());
        }
        if (entity.getLastMessageSentAt() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getLastMessageSentAt());
        }
        if (entity.getLastMessageType() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getLastMessageType());
        }
        statement.bindLong(7, entity.getUnreadCount());
        if (entity.getProductId() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getProductId());
        }
        if (entity.getProductTitle() == null) {
          statement.bindNull(9);
        } else {
          statement.bindString(9, entity.getProductTitle());
        }
        if (entity.getProductImageUrl() == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.getProductImageUrl());
        }
        statement.bindString(11, entity.getCreatedAt());
        statement.bindString(12, entity.getUpdatedAt());
        statement.bindString(13, entity.getId());
      }
    };
    this.__preparedStmtOfMarkChatRead = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "UPDATE chats SET unreadCount = 0 WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteChat = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM chats WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertChats(final List<ChatEntity> chats,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChatEntity.insert(chats);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertChat(final ChatEntity chat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfChatEntity.insert(chat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateChat(final ChatEntity chat, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfChatEntity.handle(chat);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object markChatRead(final String chatId, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfMarkChatRead.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, chatId);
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
          __preparedStmtOfMarkChatRead.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteChat(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteChat.acquire();
        int _argIndex = 1;
        _stmt.bindString(_argIndex, id);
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
          __preparedStmtOfDeleteChat.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ChatEntity>> getAllChats() {
    final String _sql = "SELECT * FROM chats ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"chats"}, new Callable<List<ChatEntity>>() {
      @Override
      @NonNull
      public List<ChatEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfParticipantIds = CursorUtil.getColumnIndexOrThrow(_cursor, "participantIds");
          final int _cursorIndexOfParticipantNamesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "participantNamesJson");
          final int _cursorIndexOfLastMessageContent = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageContent");
          final int _cursorIndexOfLastMessageSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageSentAt");
          final int _cursorIndexOfLastMessageType = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageType");
          final int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "productTitle");
          final int _cursorIndexOfProductImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "productImageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<ChatEntity> _result = new ArrayList<ChatEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ChatEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpParticipantIds;
            _tmpParticipantIds = _cursor.getString(_cursorIndexOfParticipantIds);
            final String _tmpParticipantNamesJson;
            _tmpParticipantNamesJson = _cursor.getString(_cursorIndexOfParticipantNamesJson);
            final String _tmpLastMessageContent;
            if (_cursor.isNull(_cursorIndexOfLastMessageContent)) {
              _tmpLastMessageContent = null;
            } else {
              _tmpLastMessageContent = _cursor.getString(_cursorIndexOfLastMessageContent);
            }
            final String _tmpLastMessageSentAt;
            if (_cursor.isNull(_cursorIndexOfLastMessageSentAt)) {
              _tmpLastMessageSentAt = null;
            } else {
              _tmpLastMessageSentAt = _cursor.getString(_cursorIndexOfLastMessageSentAt);
            }
            final String _tmpLastMessageType;
            if (_cursor.isNull(_cursorIndexOfLastMessageType)) {
              _tmpLastMessageType = null;
            } else {
              _tmpLastMessageType = _cursor.getString(_cursorIndexOfLastMessageType);
            }
            final int _tmpUnreadCount;
            _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
            final String _tmpProductId;
            if (_cursor.isNull(_cursorIndexOfProductId)) {
              _tmpProductId = null;
            } else {
              _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            }
            final String _tmpProductTitle;
            if (_cursor.isNull(_cursorIndexOfProductTitle)) {
              _tmpProductTitle = null;
            } else {
              _tmpProductTitle = _cursor.getString(_cursorIndexOfProductTitle);
            }
            final String _tmpProductImageUrl;
            if (_cursor.isNull(_cursorIndexOfProductImageUrl)) {
              _tmpProductImageUrl = null;
            } else {
              _tmpProductImageUrl = _cursor.getString(_cursorIndexOfProductImageUrl);
            }
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getString(_cursorIndexOfUpdatedAt);
            _item = new ChatEntity(_tmpId,_tmpParticipantIds,_tmpParticipantNamesJson,_tmpLastMessageContent,_tmpLastMessageSentAt,_tmpLastMessageType,_tmpUnreadCount,_tmpProductId,_tmpProductTitle,_tmpProductImageUrl,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Flow<ChatEntity> getChatById(final String id) {
    final String _sql = "SELECT * FROM chats WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"chats"}, new Callable<ChatEntity>() {
      @Override
      @Nullable
      public ChatEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfParticipantIds = CursorUtil.getColumnIndexOrThrow(_cursor, "participantIds");
          final int _cursorIndexOfParticipantNamesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "participantNamesJson");
          final int _cursorIndexOfLastMessageContent = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageContent");
          final int _cursorIndexOfLastMessageSentAt = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageSentAt");
          final int _cursorIndexOfLastMessageType = CursorUtil.getColumnIndexOrThrow(_cursor, "lastMessageType");
          final int _cursorIndexOfUnreadCount = CursorUtil.getColumnIndexOrThrow(_cursor, "unreadCount");
          final int _cursorIndexOfProductId = CursorUtil.getColumnIndexOrThrow(_cursor, "productId");
          final int _cursorIndexOfProductTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "productTitle");
          final int _cursorIndexOfProductImageUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "productImageUrl");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final ChatEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpParticipantIds;
            _tmpParticipantIds = _cursor.getString(_cursorIndexOfParticipantIds);
            final String _tmpParticipantNamesJson;
            _tmpParticipantNamesJson = _cursor.getString(_cursorIndexOfParticipantNamesJson);
            final String _tmpLastMessageContent;
            if (_cursor.isNull(_cursorIndexOfLastMessageContent)) {
              _tmpLastMessageContent = null;
            } else {
              _tmpLastMessageContent = _cursor.getString(_cursorIndexOfLastMessageContent);
            }
            final String _tmpLastMessageSentAt;
            if (_cursor.isNull(_cursorIndexOfLastMessageSentAt)) {
              _tmpLastMessageSentAt = null;
            } else {
              _tmpLastMessageSentAt = _cursor.getString(_cursorIndexOfLastMessageSentAt);
            }
            final String _tmpLastMessageType;
            if (_cursor.isNull(_cursorIndexOfLastMessageType)) {
              _tmpLastMessageType = null;
            } else {
              _tmpLastMessageType = _cursor.getString(_cursorIndexOfLastMessageType);
            }
            final int _tmpUnreadCount;
            _tmpUnreadCount = _cursor.getInt(_cursorIndexOfUnreadCount);
            final String _tmpProductId;
            if (_cursor.isNull(_cursorIndexOfProductId)) {
              _tmpProductId = null;
            } else {
              _tmpProductId = _cursor.getString(_cursorIndexOfProductId);
            }
            final String _tmpProductTitle;
            if (_cursor.isNull(_cursorIndexOfProductTitle)) {
              _tmpProductTitle = null;
            } else {
              _tmpProductTitle = _cursor.getString(_cursorIndexOfProductTitle);
            }
            final String _tmpProductImageUrl;
            if (_cursor.isNull(_cursorIndexOfProductImageUrl)) {
              _tmpProductImageUrl = null;
            } else {
              _tmpProductImageUrl = _cursor.getString(_cursorIndexOfProductImageUrl);
            }
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getString(_cursorIndexOfUpdatedAt);
            _result = new ChatEntity(_tmpId,_tmpParticipantIds,_tmpParticipantNamesJson,_tmpLastMessageContent,_tmpLastMessageSentAt,_tmpLastMessageType,_tmpUnreadCount,_tmpProductId,_tmpProductTitle,_tmpProductImageUrl,_tmpCreatedAt,_tmpUpdatedAt);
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
  public Flow<Integer> getTotalUnreadCount() {
    final String _sql = "SELECT SUM(unreadCount) FROM chats";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"chats"}, new Callable<Integer>() {
      @Override
      @Nullable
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
