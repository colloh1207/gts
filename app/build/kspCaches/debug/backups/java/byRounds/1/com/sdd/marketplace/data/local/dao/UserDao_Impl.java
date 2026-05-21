package com.sdd.marketplace.data.local.dao;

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
import com.sdd.marketplace.data.local.entities.UserEntity;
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
public final class UserDao_Impl implements UserDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<UserEntity> __insertionAdapterOfUserEntity;

  private final EntityDeletionOrUpdateAdapter<UserEntity> __updateAdapterOfUserEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteUser;

  private final SharedSQLiteStatement __preparedStmtOfClearAll;

  public UserDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfUserEntity = new EntityInsertionAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `users` (`id`,`fullName`,`email`,`phone`,`avatarUrl`,`bio`,`isVerified`,`isSeller`,`rating`,`reviewCount`,`followerCount`,`followingCount`,`productCount`,`soldCount`,`responseRate`,`location`,`joinedAt`,`isOnline`,`lastSeen`,`cachedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getFullName());
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhone());
        }
        if (entity.getAvatarUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getAvatarUrl());
        }
        if (entity.getBio() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getBio());
        }
        final int _tmp = entity.isVerified() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isSeller() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindDouble(9, entity.getRating());
        statement.bindLong(10, entity.getReviewCount());
        statement.bindLong(11, entity.getFollowerCount());
        statement.bindLong(12, entity.getFollowingCount());
        statement.bindLong(13, entity.getProductCount());
        statement.bindLong(14, entity.getSoldCount());
        statement.bindLong(15, entity.getResponseRate());
        if (entity.getLocation() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getLocation());
        }
        statement.bindString(17, entity.getJoinedAt());
        final int _tmp_2 = entity.isOnline() ? 1 : 0;
        statement.bindLong(18, _tmp_2);
        if (entity.getLastSeen() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getLastSeen());
        }
        statement.bindLong(20, entity.getCachedAt());
      }
    };
    this.__updateAdapterOfUserEntity = new EntityDeletionOrUpdateAdapter<UserEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `users` SET `id` = ?,`fullName` = ?,`email` = ?,`phone` = ?,`avatarUrl` = ?,`bio` = ?,`isVerified` = ?,`isSeller` = ?,`rating` = ?,`reviewCount` = ?,`followerCount` = ?,`followingCount` = ?,`productCount` = ?,`soldCount` = ?,`responseRate` = ?,`location` = ?,`joinedAt` = ?,`isOnline` = ?,`lastSeen` = ?,`cachedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final UserEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getFullName());
        if (entity.getEmail() == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.getEmail());
        }
        if (entity.getPhone() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getPhone());
        }
        if (entity.getAvatarUrl() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getAvatarUrl());
        }
        if (entity.getBio() == null) {
          statement.bindNull(6);
        } else {
          statement.bindString(6, entity.getBio());
        }
        final int _tmp = entity.isVerified() ? 1 : 0;
        statement.bindLong(7, _tmp);
        final int _tmp_1 = entity.isSeller() ? 1 : 0;
        statement.bindLong(8, _tmp_1);
        statement.bindDouble(9, entity.getRating());
        statement.bindLong(10, entity.getReviewCount());
        statement.bindLong(11, entity.getFollowerCount());
        statement.bindLong(12, entity.getFollowingCount());
        statement.bindLong(13, entity.getProductCount());
        statement.bindLong(14, entity.getSoldCount());
        statement.bindLong(15, entity.getResponseRate());
        if (entity.getLocation() == null) {
          statement.bindNull(16);
        } else {
          statement.bindString(16, entity.getLocation());
        }
        statement.bindString(17, entity.getJoinedAt());
        final int _tmp_2 = entity.isOnline() ? 1 : 0;
        statement.bindLong(18, _tmp_2);
        if (entity.getLastSeen() == null) {
          statement.bindNull(19);
        } else {
          statement.bindString(19, entity.getLastSeen());
        }
        statement.bindLong(20, entity.getCachedAt());
        statement.bindString(21, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteUser = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfClearAll = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM users";
        return _query;
      }
    };
  }

  @Override
  public Object insertUser(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfUserEntity.insert(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateUser(final UserEntity user, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfUserEntity.handle(user);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteUser(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteUser.acquire();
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
          __preparedStmtOfDeleteUser.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object clearAll(final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfClearAll.acquire();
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
          __preparedStmtOfClearAll.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<UserEntity> getUserById(final String id) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"users"}, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "avatarUrl");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfIsSeller = CursorUtil.getColumnIndexOrThrow(_cursor, "isSeller");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfFollowerCount = CursorUtil.getColumnIndexOrThrow(_cursor, "followerCount");
          final int _cursorIndexOfFollowingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "followingCount");
          final int _cursorIndexOfProductCount = CursorUtil.getColumnIndexOrThrow(_cursor, "productCount");
          final int _cursorIndexOfSoldCount = CursorUtil.getColumnIndexOrThrow(_cursor, "soldCount");
          final int _cursorIndexOfResponseRate = CursorUtil.getColumnIndexOrThrow(_cursor, "responseRate");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfJoinedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedAt");
          final int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
          final int _cursorIndexOfLastSeen = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSeen");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpFullName;
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final String _tmpAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfAvatarUrl)) {
              _tmpAvatarUrl = null;
            } else {
              _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final boolean _tmpIsSeller;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSeller);
            _tmpIsSeller = _tmp_1 != 0;
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final int _tmpFollowerCount;
            _tmpFollowerCount = _cursor.getInt(_cursorIndexOfFollowerCount);
            final int _tmpFollowingCount;
            _tmpFollowingCount = _cursor.getInt(_cursorIndexOfFollowingCount);
            final int _tmpProductCount;
            _tmpProductCount = _cursor.getInt(_cursorIndexOfProductCount);
            final int _tmpSoldCount;
            _tmpSoldCount = _cursor.getInt(_cursorIndexOfSoldCount);
            final int _tmpResponseRate;
            _tmpResponseRate = _cursor.getInt(_cursorIndexOfResponseRate);
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final String _tmpJoinedAt;
            _tmpJoinedAt = _cursor.getString(_cursorIndexOfJoinedAt);
            final boolean _tmpIsOnline;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsOnline);
            _tmpIsOnline = _tmp_2 != 0;
            final String _tmpLastSeen;
            if (_cursor.isNull(_cursorIndexOfLastSeen)) {
              _tmpLastSeen = null;
            } else {
              _tmpLastSeen = _cursor.getString(_cursorIndexOfLastSeen);
            }
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _result = new UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpAvatarUrl,_tmpBio,_tmpIsVerified,_tmpIsSeller,_tmpRating,_tmpReviewCount,_tmpFollowerCount,_tmpFollowingCount,_tmpProductCount,_tmpSoldCount,_tmpResponseRate,_tmpLocation,_tmpJoinedAt,_tmpIsOnline,_tmpLastSeen,_tmpCachedAt);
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
  public Object getUserByIdOnce(final String id,
      final Continuation<? super UserEntity> $completion) {
    final String _sql = "SELECT * FROM users WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<UserEntity>() {
      @Override
      @Nullable
      public UserEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfFullName = CursorUtil.getColumnIndexOrThrow(_cursor, "fullName");
          final int _cursorIndexOfEmail = CursorUtil.getColumnIndexOrThrow(_cursor, "email");
          final int _cursorIndexOfPhone = CursorUtil.getColumnIndexOrThrow(_cursor, "phone");
          final int _cursorIndexOfAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "avatarUrl");
          final int _cursorIndexOfBio = CursorUtil.getColumnIndexOrThrow(_cursor, "bio");
          final int _cursorIndexOfIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "isVerified");
          final int _cursorIndexOfIsSeller = CursorUtil.getColumnIndexOrThrow(_cursor, "isSeller");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfFollowerCount = CursorUtil.getColumnIndexOrThrow(_cursor, "followerCount");
          final int _cursorIndexOfFollowingCount = CursorUtil.getColumnIndexOrThrow(_cursor, "followingCount");
          final int _cursorIndexOfProductCount = CursorUtil.getColumnIndexOrThrow(_cursor, "productCount");
          final int _cursorIndexOfSoldCount = CursorUtil.getColumnIndexOrThrow(_cursor, "soldCount");
          final int _cursorIndexOfResponseRate = CursorUtil.getColumnIndexOrThrow(_cursor, "responseRate");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfJoinedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "joinedAt");
          final int _cursorIndexOfIsOnline = CursorUtil.getColumnIndexOrThrow(_cursor, "isOnline");
          final int _cursorIndexOfLastSeen = CursorUtil.getColumnIndexOrThrow(_cursor, "lastSeen");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final UserEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpFullName;
            _tmpFullName = _cursor.getString(_cursorIndexOfFullName);
            final String _tmpEmail;
            if (_cursor.isNull(_cursorIndexOfEmail)) {
              _tmpEmail = null;
            } else {
              _tmpEmail = _cursor.getString(_cursorIndexOfEmail);
            }
            final String _tmpPhone;
            if (_cursor.isNull(_cursorIndexOfPhone)) {
              _tmpPhone = null;
            } else {
              _tmpPhone = _cursor.getString(_cursorIndexOfPhone);
            }
            final String _tmpAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfAvatarUrl)) {
              _tmpAvatarUrl = null;
            } else {
              _tmpAvatarUrl = _cursor.getString(_cursorIndexOfAvatarUrl);
            }
            final String _tmpBio;
            if (_cursor.isNull(_cursorIndexOfBio)) {
              _tmpBio = null;
            } else {
              _tmpBio = _cursor.getString(_cursorIndexOfBio);
            }
            final boolean _tmpIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsVerified);
            _tmpIsVerified = _tmp != 0;
            final boolean _tmpIsSeller;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsSeller);
            _tmpIsSeller = _tmp_1 != 0;
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final int _tmpFollowerCount;
            _tmpFollowerCount = _cursor.getInt(_cursorIndexOfFollowerCount);
            final int _tmpFollowingCount;
            _tmpFollowingCount = _cursor.getInt(_cursorIndexOfFollowingCount);
            final int _tmpProductCount;
            _tmpProductCount = _cursor.getInt(_cursorIndexOfProductCount);
            final int _tmpSoldCount;
            _tmpSoldCount = _cursor.getInt(_cursorIndexOfSoldCount);
            final int _tmpResponseRate;
            _tmpResponseRate = _cursor.getInt(_cursorIndexOfResponseRate);
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final String _tmpJoinedAt;
            _tmpJoinedAt = _cursor.getString(_cursorIndexOfJoinedAt);
            final boolean _tmpIsOnline;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsOnline);
            _tmpIsOnline = _tmp_2 != 0;
            final String _tmpLastSeen;
            if (_cursor.isNull(_cursorIndexOfLastSeen)) {
              _tmpLastSeen = null;
            } else {
              _tmpLastSeen = _cursor.getString(_cursorIndexOfLastSeen);
            }
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _result = new UserEntity(_tmpId,_tmpFullName,_tmpEmail,_tmpPhone,_tmpAvatarUrl,_tmpBio,_tmpIsVerified,_tmpIsSeller,_tmpRating,_tmpReviewCount,_tmpFollowerCount,_tmpFollowingCount,_tmpProductCount,_tmpSoldCount,_tmpResponseRate,_tmpLocation,_tmpJoinedAt,_tmpIsOnline,_tmpLastSeen,_tmpCachedAt);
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
