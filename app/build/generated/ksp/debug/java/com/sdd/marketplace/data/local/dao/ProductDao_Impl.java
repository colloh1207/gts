package com.sdd.marketplace.data.local.dao;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.paging.PagingSource;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.paging.LimitOffsetPagingSource;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.sdd.marketplace.data.local.entities.ProductEntity;
import java.lang.Class;
import java.lang.Double;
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
public final class ProductDao_Impl implements ProductDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<ProductEntity> __insertionAdapterOfProductEntity;

  private final EntityDeletionOrUpdateAdapter<ProductEntity> __updateAdapterOfProductEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteProduct;

  private final SharedSQLiteStatement __preparedStmtOfDeleteOldCache;

  public ProductDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfProductEntity = new EntityInsertionAdapter<ProductEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `products` (`id`,`title`,`description`,`price`,`discountPrice`,`currency`,`category`,`brand`,`condition`,`stockQuantity`,`imagesJson`,`tagsJson`,`sellerId`,`sellerName`,`sellerAvatarUrl`,`sellerIsVerified`,`location`,`latitude`,`longitude`,`isNegotiable`,`isFeatured`,`isBoosted`,`isNew`,`isSold`,`viewCount`,`favoriteCount`,`rating`,`reviewCount`,`createdAt`,`updatedAt`,`cachedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindDouble(4, entity.getPrice());
        if (entity.getDiscountPrice() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getDiscountPrice());
        }
        statement.bindString(6, entity.getCurrency());
        statement.bindString(7, entity.getCategory());
        if (entity.getBrand() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBrand());
        }
        statement.bindString(9, entity.getCondition());
        statement.bindLong(10, entity.getStockQuantity());
        statement.bindString(11, entity.getImagesJson());
        statement.bindString(12, entity.getTagsJson());
        statement.bindString(13, entity.getSellerId());
        statement.bindString(14, entity.getSellerName());
        if (entity.getSellerAvatarUrl() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getSellerAvatarUrl());
        }
        final int _tmp = entity.getSellerIsVerified() ? 1 : 0;
        statement.bindLong(16, _tmp);
        if (entity.getLocation() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getLocation());
        }
        if (entity.getLatitude() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getLongitude());
        }
        final int _tmp_1 = entity.isNegotiable() ? 1 : 0;
        statement.bindLong(20, _tmp_1);
        final int _tmp_2 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(21, _tmp_2);
        final int _tmp_3 = entity.isBoosted() ? 1 : 0;
        statement.bindLong(22, _tmp_3);
        final int _tmp_4 = entity.isNew() ? 1 : 0;
        statement.bindLong(23, _tmp_4);
        final int _tmp_5 = entity.isSold() ? 1 : 0;
        statement.bindLong(24, _tmp_5);
        statement.bindLong(25, entity.getViewCount());
        statement.bindLong(26, entity.getFavoriteCount());
        statement.bindDouble(27, entity.getRating());
        statement.bindLong(28, entity.getReviewCount());
        statement.bindString(29, entity.getCreatedAt());
        statement.bindString(30, entity.getUpdatedAt());
        statement.bindLong(31, entity.getCachedAt());
      }
    };
    this.__updateAdapterOfProductEntity = new EntityDeletionOrUpdateAdapter<ProductEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `products` SET `id` = ?,`title` = ?,`description` = ?,`price` = ?,`discountPrice` = ?,`currency` = ?,`category` = ?,`brand` = ?,`condition` = ?,`stockQuantity` = ?,`imagesJson` = ?,`tagsJson` = ?,`sellerId` = ?,`sellerName` = ?,`sellerAvatarUrl` = ?,`sellerIsVerified` = ?,`location` = ?,`latitude` = ?,`longitude` = ?,`isNegotiable` = ?,`isFeatured` = ?,`isBoosted` = ?,`isNew` = ?,`isSold` = ?,`viewCount` = ?,`favoriteCount` = ?,`rating` = ?,`reviewCount` = ?,`createdAt` = ?,`updatedAt` = ?,`cachedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final ProductEntity entity) {
        statement.bindString(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDescription());
        statement.bindDouble(4, entity.getPrice());
        if (entity.getDiscountPrice() == null) {
          statement.bindNull(5);
        } else {
          statement.bindDouble(5, entity.getDiscountPrice());
        }
        statement.bindString(6, entity.getCurrency());
        statement.bindString(7, entity.getCategory());
        if (entity.getBrand() == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.getBrand());
        }
        statement.bindString(9, entity.getCondition());
        statement.bindLong(10, entity.getStockQuantity());
        statement.bindString(11, entity.getImagesJson());
        statement.bindString(12, entity.getTagsJson());
        statement.bindString(13, entity.getSellerId());
        statement.bindString(14, entity.getSellerName());
        if (entity.getSellerAvatarUrl() == null) {
          statement.bindNull(15);
        } else {
          statement.bindString(15, entity.getSellerAvatarUrl());
        }
        final int _tmp = entity.getSellerIsVerified() ? 1 : 0;
        statement.bindLong(16, _tmp);
        if (entity.getLocation() == null) {
          statement.bindNull(17);
        } else {
          statement.bindString(17, entity.getLocation());
        }
        if (entity.getLatitude() == null) {
          statement.bindNull(18);
        } else {
          statement.bindDouble(18, entity.getLatitude());
        }
        if (entity.getLongitude() == null) {
          statement.bindNull(19);
        } else {
          statement.bindDouble(19, entity.getLongitude());
        }
        final int _tmp_1 = entity.isNegotiable() ? 1 : 0;
        statement.bindLong(20, _tmp_1);
        final int _tmp_2 = entity.isFeatured() ? 1 : 0;
        statement.bindLong(21, _tmp_2);
        final int _tmp_3 = entity.isBoosted() ? 1 : 0;
        statement.bindLong(22, _tmp_3);
        final int _tmp_4 = entity.isNew() ? 1 : 0;
        statement.bindLong(23, _tmp_4);
        final int _tmp_5 = entity.isSold() ? 1 : 0;
        statement.bindLong(24, _tmp_5);
        statement.bindLong(25, entity.getViewCount());
        statement.bindLong(26, entity.getFavoriteCount());
        statement.bindDouble(27, entity.getRating());
        statement.bindLong(28, entity.getReviewCount());
        statement.bindString(29, entity.getCreatedAt());
        statement.bindString(30, entity.getUpdatedAt());
        statement.bindLong(31, entity.getCachedAt());
        statement.bindString(32, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteProduct = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM products WHERE id = ?";
        return _query;
      }
    };
    this.__preparedStmtOfDeleteOldCache = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM products WHERE cachedAt < ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertProducts(final List<ProductEntity> products,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfProductEntity.insert(products);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object insertProduct(final ProductEntity product,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __insertionAdapterOfProductEntity.insert(product);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateProduct(final ProductEntity product,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfProductEntity.handle(product);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteProduct(final String id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteProduct.acquire();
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
          __preparedStmtOfDeleteProduct.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteOldCache(final long olderThan, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteOldCache.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, olderThan);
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
          __preparedStmtOfDeleteOldCache.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<ProductEntity>> getAllProducts() {
    final String _sql = "SELECT * FROM products ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "discountPrice");
          final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "condition");
          final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "stockQuantity");
          final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imagesJson");
          final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "tagsJson");
          final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerId");
          final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerName");
          final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerAvatarUrl");
          final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerIsVerified");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(_cursor, "isNegotiable");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(_cursor, "isBoosted");
          final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(_cursor, "isNew");
          final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(_cursor, "isSold");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(_cursor, "favoriteCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final Double _tmpDiscountPrice;
            if (_cursor.isNull(_cursorIndexOfDiscountPrice)) {
              _tmpDiscountPrice = null;
            } else {
              _tmpDiscountPrice = _cursor.getDouble(_cursorIndexOfDiscountPrice);
            }
            final String _tmpCurrency;
            _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            if (_cursor.isNull(_cursorIndexOfBrand)) {
              _tmpBrand = null;
            } else {
              _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            }
            final String _tmpCondition;
            _tmpCondition = _cursor.getString(_cursorIndexOfCondition);
            final int _tmpStockQuantity;
            _tmpStockQuantity = _cursor.getInt(_cursorIndexOfStockQuantity);
            final String _tmpImagesJson;
            _tmpImagesJson = _cursor.getString(_cursorIndexOfImagesJson);
            final String _tmpTagsJson;
            _tmpTagsJson = _cursor.getString(_cursorIndexOfTagsJson);
            final String _tmpSellerId;
            _tmpSellerId = _cursor.getString(_cursorIndexOfSellerId);
            final String _tmpSellerName;
            _tmpSellerName = _cursor.getString(_cursorIndexOfSellerName);
            final String _tmpSellerAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
              _tmpSellerAvatarUrl = null;
            } else {
              _tmpSellerAvatarUrl = _cursor.getString(_cursorIndexOfSellerAvatarUrl);
            }
            final boolean _tmpSellerIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSellerIsVerified);
            _tmpSellerIsVerified = _tmp != 0;
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final boolean _tmpIsNegotiable;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsNegotiable);
            _tmpIsNegotiable = _tmp_1 != 0;
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            final boolean _tmpIsBoosted;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsBoosted);
            _tmpIsBoosted = _tmp_3 != 0;
            final boolean _tmpIsNew;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsNew);
            _tmpIsNew = _tmp_4 != 0;
            final boolean _tmpIsSold;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsSold);
            _tmpIsSold = _tmp_5 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final int _tmpFavoriteCount;
            _tmpFavoriteCount = _cursor.getInt(_cursorIndexOfFavoriteCount);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getString(_cursorIndexOfUpdatedAt);
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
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
  public PagingSource<Integer, ProductEntity> getPagedProducts() {
    final String _sql = "SELECT * FROM products ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return new LimitOffsetPagingSource<ProductEntity>(_statement, __db, "products") {
      @Override
      @NonNull
      protected List<ProductEntity> convertRows(@NonNull final Cursor cursor) {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(cursor, "id");
        final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(cursor, "title");
        final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(cursor, "description");
        final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(cursor, "price");
        final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(cursor, "discountPrice");
        final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(cursor, "currency");
        final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(cursor, "category");
        final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(cursor, "brand");
        final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(cursor, "condition");
        final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(cursor, "stockQuantity");
        final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(cursor, "imagesJson");
        final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(cursor, "tagsJson");
        final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(cursor, "sellerId");
        final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(cursor, "sellerName");
        final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(cursor, "sellerAvatarUrl");
        final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(cursor, "sellerIsVerified");
        final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(cursor, "location");
        final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(cursor, "latitude");
        final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(cursor, "longitude");
        final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(cursor, "isNegotiable");
        final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(cursor, "isFeatured");
        final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(cursor, "isBoosted");
        final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(cursor, "isNew");
        final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(cursor, "isSold");
        final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(cursor, "viewCount");
        final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(cursor, "favoriteCount");
        final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(cursor, "rating");
        final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(cursor, "reviewCount");
        final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "createdAt");
        final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "updatedAt");
        final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(cursor, "cachedAt");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>(cursor.getCount());
        while (cursor.moveToNext()) {
          final ProductEntity _item;
          final String _tmpId;
          _tmpId = cursor.getString(_cursorIndexOfId);
          final String _tmpTitle;
          _tmpTitle = cursor.getString(_cursorIndexOfTitle);
          final String _tmpDescription;
          _tmpDescription = cursor.getString(_cursorIndexOfDescription);
          final double _tmpPrice;
          _tmpPrice = cursor.getDouble(_cursorIndexOfPrice);
          final Double _tmpDiscountPrice;
          if (cursor.isNull(_cursorIndexOfDiscountPrice)) {
            _tmpDiscountPrice = null;
          } else {
            _tmpDiscountPrice = cursor.getDouble(_cursorIndexOfDiscountPrice);
          }
          final String _tmpCurrency;
          _tmpCurrency = cursor.getString(_cursorIndexOfCurrency);
          final String _tmpCategory;
          _tmpCategory = cursor.getString(_cursorIndexOfCategory);
          final String _tmpBrand;
          if (cursor.isNull(_cursorIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = cursor.getString(_cursorIndexOfBrand);
          }
          final String _tmpCondition;
          _tmpCondition = cursor.getString(_cursorIndexOfCondition);
          final int _tmpStockQuantity;
          _tmpStockQuantity = cursor.getInt(_cursorIndexOfStockQuantity);
          final String _tmpImagesJson;
          _tmpImagesJson = cursor.getString(_cursorIndexOfImagesJson);
          final String _tmpTagsJson;
          _tmpTagsJson = cursor.getString(_cursorIndexOfTagsJson);
          final String _tmpSellerId;
          _tmpSellerId = cursor.getString(_cursorIndexOfSellerId);
          final String _tmpSellerName;
          _tmpSellerName = cursor.getString(_cursorIndexOfSellerName);
          final String _tmpSellerAvatarUrl;
          if (cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
            _tmpSellerAvatarUrl = null;
          } else {
            _tmpSellerAvatarUrl = cursor.getString(_cursorIndexOfSellerAvatarUrl);
          }
          final boolean _tmpSellerIsVerified;
          final int _tmp;
          _tmp = cursor.getInt(_cursorIndexOfSellerIsVerified);
          _tmpSellerIsVerified = _tmp != 0;
          final String _tmpLocation;
          if (cursor.isNull(_cursorIndexOfLocation)) {
            _tmpLocation = null;
          } else {
            _tmpLocation = cursor.getString(_cursorIndexOfLocation);
          }
          final Double _tmpLatitude;
          if (cursor.isNull(_cursorIndexOfLatitude)) {
            _tmpLatitude = null;
          } else {
            _tmpLatitude = cursor.getDouble(_cursorIndexOfLatitude);
          }
          final Double _tmpLongitude;
          if (cursor.isNull(_cursorIndexOfLongitude)) {
            _tmpLongitude = null;
          } else {
            _tmpLongitude = cursor.getDouble(_cursorIndexOfLongitude);
          }
          final boolean _tmpIsNegotiable;
          final int _tmp_1;
          _tmp_1 = cursor.getInt(_cursorIndexOfIsNegotiable);
          _tmpIsNegotiable = _tmp_1 != 0;
          final boolean _tmpIsFeatured;
          final int _tmp_2;
          _tmp_2 = cursor.getInt(_cursorIndexOfIsFeatured);
          _tmpIsFeatured = _tmp_2 != 0;
          final boolean _tmpIsBoosted;
          final int _tmp_3;
          _tmp_3 = cursor.getInt(_cursorIndexOfIsBoosted);
          _tmpIsBoosted = _tmp_3 != 0;
          final boolean _tmpIsNew;
          final int _tmp_4;
          _tmp_4 = cursor.getInt(_cursorIndexOfIsNew);
          _tmpIsNew = _tmp_4 != 0;
          final boolean _tmpIsSold;
          final int _tmp_5;
          _tmp_5 = cursor.getInt(_cursorIndexOfIsSold);
          _tmpIsSold = _tmp_5 != 0;
          final int _tmpViewCount;
          _tmpViewCount = cursor.getInt(_cursorIndexOfViewCount);
          final int _tmpFavoriteCount;
          _tmpFavoriteCount = cursor.getInt(_cursorIndexOfFavoriteCount);
          final double _tmpRating;
          _tmpRating = cursor.getDouble(_cursorIndexOfRating);
          final int _tmpReviewCount;
          _tmpReviewCount = cursor.getInt(_cursorIndexOfReviewCount);
          final String _tmpCreatedAt;
          _tmpCreatedAt = cursor.getString(_cursorIndexOfCreatedAt);
          final String _tmpUpdatedAt;
          _tmpUpdatedAt = cursor.getString(_cursorIndexOfUpdatedAt);
          final long _tmpCachedAt;
          _tmpCachedAt = cursor.getLong(_cursorIndexOfCachedAt);
          _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
          _result.add(_item);
        }
        return _result;
      }
    };
  }

  @Override
  public PagingSource<Integer, ProductEntity> getProductsByCategory(final String category) {
    final String _sql = "SELECT * FROM products WHERE category = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, category);
    return new LimitOffsetPagingSource<ProductEntity>(_statement, __db, "products") {
      @Override
      @NonNull
      protected List<ProductEntity> convertRows(@NonNull final Cursor cursor) {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(cursor, "id");
        final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(cursor, "title");
        final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(cursor, "description");
        final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(cursor, "price");
        final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(cursor, "discountPrice");
        final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(cursor, "currency");
        final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(cursor, "category");
        final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(cursor, "brand");
        final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(cursor, "condition");
        final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(cursor, "stockQuantity");
        final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(cursor, "imagesJson");
        final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(cursor, "tagsJson");
        final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(cursor, "sellerId");
        final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(cursor, "sellerName");
        final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(cursor, "sellerAvatarUrl");
        final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(cursor, "sellerIsVerified");
        final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(cursor, "location");
        final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(cursor, "latitude");
        final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(cursor, "longitude");
        final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(cursor, "isNegotiable");
        final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(cursor, "isFeatured");
        final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(cursor, "isBoosted");
        final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(cursor, "isNew");
        final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(cursor, "isSold");
        final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(cursor, "viewCount");
        final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(cursor, "favoriteCount");
        final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(cursor, "rating");
        final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(cursor, "reviewCount");
        final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "createdAt");
        final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "updatedAt");
        final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(cursor, "cachedAt");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>(cursor.getCount());
        while (cursor.moveToNext()) {
          final ProductEntity _item;
          final String _tmpId;
          _tmpId = cursor.getString(_cursorIndexOfId);
          final String _tmpTitle;
          _tmpTitle = cursor.getString(_cursorIndexOfTitle);
          final String _tmpDescription;
          _tmpDescription = cursor.getString(_cursorIndexOfDescription);
          final double _tmpPrice;
          _tmpPrice = cursor.getDouble(_cursorIndexOfPrice);
          final Double _tmpDiscountPrice;
          if (cursor.isNull(_cursorIndexOfDiscountPrice)) {
            _tmpDiscountPrice = null;
          } else {
            _tmpDiscountPrice = cursor.getDouble(_cursorIndexOfDiscountPrice);
          }
          final String _tmpCurrency;
          _tmpCurrency = cursor.getString(_cursorIndexOfCurrency);
          final String _tmpCategory;
          _tmpCategory = cursor.getString(_cursorIndexOfCategory);
          final String _tmpBrand;
          if (cursor.isNull(_cursorIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = cursor.getString(_cursorIndexOfBrand);
          }
          final String _tmpCondition;
          _tmpCondition = cursor.getString(_cursorIndexOfCondition);
          final int _tmpStockQuantity;
          _tmpStockQuantity = cursor.getInt(_cursorIndexOfStockQuantity);
          final String _tmpImagesJson;
          _tmpImagesJson = cursor.getString(_cursorIndexOfImagesJson);
          final String _tmpTagsJson;
          _tmpTagsJson = cursor.getString(_cursorIndexOfTagsJson);
          final String _tmpSellerId;
          _tmpSellerId = cursor.getString(_cursorIndexOfSellerId);
          final String _tmpSellerName;
          _tmpSellerName = cursor.getString(_cursorIndexOfSellerName);
          final String _tmpSellerAvatarUrl;
          if (cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
            _tmpSellerAvatarUrl = null;
          } else {
            _tmpSellerAvatarUrl = cursor.getString(_cursorIndexOfSellerAvatarUrl);
          }
          final boolean _tmpSellerIsVerified;
          final int _tmp;
          _tmp = cursor.getInt(_cursorIndexOfSellerIsVerified);
          _tmpSellerIsVerified = _tmp != 0;
          final String _tmpLocation;
          if (cursor.isNull(_cursorIndexOfLocation)) {
            _tmpLocation = null;
          } else {
            _tmpLocation = cursor.getString(_cursorIndexOfLocation);
          }
          final Double _tmpLatitude;
          if (cursor.isNull(_cursorIndexOfLatitude)) {
            _tmpLatitude = null;
          } else {
            _tmpLatitude = cursor.getDouble(_cursorIndexOfLatitude);
          }
          final Double _tmpLongitude;
          if (cursor.isNull(_cursorIndexOfLongitude)) {
            _tmpLongitude = null;
          } else {
            _tmpLongitude = cursor.getDouble(_cursorIndexOfLongitude);
          }
          final boolean _tmpIsNegotiable;
          final int _tmp_1;
          _tmp_1 = cursor.getInt(_cursorIndexOfIsNegotiable);
          _tmpIsNegotiable = _tmp_1 != 0;
          final boolean _tmpIsFeatured;
          final int _tmp_2;
          _tmp_2 = cursor.getInt(_cursorIndexOfIsFeatured);
          _tmpIsFeatured = _tmp_2 != 0;
          final boolean _tmpIsBoosted;
          final int _tmp_3;
          _tmp_3 = cursor.getInt(_cursorIndexOfIsBoosted);
          _tmpIsBoosted = _tmp_3 != 0;
          final boolean _tmpIsNew;
          final int _tmp_4;
          _tmp_4 = cursor.getInt(_cursorIndexOfIsNew);
          _tmpIsNew = _tmp_4 != 0;
          final boolean _tmpIsSold;
          final int _tmp_5;
          _tmp_5 = cursor.getInt(_cursorIndexOfIsSold);
          _tmpIsSold = _tmp_5 != 0;
          final int _tmpViewCount;
          _tmpViewCount = cursor.getInt(_cursorIndexOfViewCount);
          final int _tmpFavoriteCount;
          _tmpFavoriteCount = cursor.getInt(_cursorIndexOfFavoriteCount);
          final double _tmpRating;
          _tmpRating = cursor.getDouble(_cursorIndexOfRating);
          final int _tmpReviewCount;
          _tmpReviewCount = cursor.getInt(_cursorIndexOfReviewCount);
          final String _tmpCreatedAt;
          _tmpCreatedAt = cursor.getString(_cursorIndexOfCreatedAt);
          final String _tmpUpdatedAt;
          _tmpUpdatedAt = cursor.getString(_cursorIndexOfUpdatedAt);
          final long _tmpCachedAt;
          _tmpCachedAt = cursor.getLong(_cursorIndexOfCachedAt);
          _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
          _result.add(_item);
        }
        return _result;
      }
    };
  }

  @Override
  public Flow<List<ProductEntity>> getFeaturedProducts() {
    final String _sql = "SELECT * FROM products WHERE isFeatured = 1 ORDER BY createdAt DESC LIMIT 20";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"products"}, new Callable<List<ProductEntity>>() {
      @Override
      @NonNull
      public List<ProductEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "discountPrice");
          final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "condition");
          final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "stockQuantity");
          final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imagesJson");
          final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "tagsJson");
          final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerId");
          final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerName");
          final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerAvatarUrl");
          final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerIsVerified");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(_cursor, "isNegotiable");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(_cursor, "isBoosted");
          final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(_cursor, "isNew");
          final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(_cursor, "isSold");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(_cursor, "favoriteCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final List<ProductEntity> _result = new ArrayList<ProductEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final ProductEntity _item;
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final Double _tmpDiscountPrice;
            if (_cursor.isNull(_cursorIndexOfDiscountPrice)) {
              _tmpDiscountPrice = null;
            } else {
              _tmpDiscountPrice = _cursor.getDouble(_cursorIndexOfDiscountPrice);
            }
            final String _tmpCurrency;
            _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            if (_cursor.isNull(_cursorIndexOfBrand)) {
              _tmpBrand = null;
            } else {
              _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            }
            final String _tmpCondition;
            _tmpCondition = _cursor.getString(_cursorIndexOfCondition);
            final int _tmpStockQuantity;
            _tmpStockQuantity = _cursor.getInt(_cursorIndexOfStockQuantity);
            final String _tmpImagesJson;
            _tmpImagesJson = _cursor.getString(_cursorIndexOfImagesJson);
            final String _tmpTagsJson;
            _tmpTagsJson = _cursor.getString(_cursorIndexOfTagsJson);
            final String _tmpSellerId;
            _tmpSellerId = _cursor.getString(_cursorIndexOfSellerId);
            final String _tmpSellerName;
            _tmpSellerName = _cursor.getString(_cursorIndexOfSellerName);
            final String _tmpSellerAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
              _tmpSellerAvatarUrl = null;
            } else {
              _tmpSellerAvatarUrl = _cursor.getString(_cursorIndexOfSellerAvatarUrl);
            }
            final boolean _tmpSellerIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSellerIsVerified);
            _tmpSellerIsVerified = _tmp != 0;
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final boolean _tmpIsNegotiable;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsNegotiable);
            _tmpIsNegotiable = _tmp_1 != 0;
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            final boolean _tmpIsBoosted;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsBoosted);
            _tmpIsBoosted = _tmp_3 != 0;
            final boolean _tmpIsNew;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsNew);
            _tmpIsNew = _tmp_4 != 0;
            final boolean _tmpIsSold;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsSold);
            _tmpIsSold = _tmp_5 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final int _tmpFavoriteCount;
            _tmpFavoriteCount = _cursor.getInt(_cursorIndexOfFavoriteCount);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getString(_cursorIndexOfUpdatedAt);
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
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
  public PagingSource<Integer, ProductEntity> getSellerProducts(final String sellerId) {
    final String _sql = "SELECT * FROM products WHERE sellerId = ? ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, sellerId);
    return new LimitOffsetPagingSource<ProductEntity>(_statement, __db, "products") {
      @Override
      @NonNull
      protected List<ProductEntity> convertRows(@NonNull final Cursor cursor) {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(cursor, "id");
        final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(cursor, "title");
        final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(cursor, "description");
        final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(cursor, "price");
        final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(cursor, "discountPrice");
        final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(cursor, "currency");
        final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(cursor, "category");
        final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(cursor, "brand");
        final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(cursor, "condition");
        final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(cursor, "stockQuantity");
        final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(cursor, "imagesJson");
        final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(cursor, "tagsJson");
        final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(cursor, "sellerId");
        final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(cursor, "sellerName");
        final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(cursor, "sellerAvatarUrl");
        final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(cursor, "sellerIsVerified");
        final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(cursor, "location");
        final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(cursor, "latitude");
        final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(cursor, "longitude");
        final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(cursor, "isNegotiable");
        final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(cursor, "isFeatured");
        final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(cursor, "isBoosted");
        final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(cursor, "isNew");
        final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(cursor, "isSold");
        final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(cursor, "viewCount");
        final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(cursor, "favoriteCount");
        final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(cursor, "rating");
        final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(cursor, "reviewCount");
        final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "createdAt");
        final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "updatedAt");
        final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(cursor, "cachedAt");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>(cursor.getCount());
        while (cursor.moveToNext()) {
          final ProductEntity _item;
          final String _tmpId;
          _tmpId = cursor.getString(_cursorIndexOfId);
          final String _tmpTitle;
          _tmpTitle = cursor.getString(_cursorIndexOfTitle);
          final String _tmpDescription;
          _tmpDescription = cursor.getString(_cursorIndexOfDescription);
          final double _tmpPrice;
          _tmpPrice = cursor.getDouble(_cursorIndexOfPrice);
          final Double _tmpDiscountPrice;
          if (cursor.isNull(_cursorIndexOfDiscountPrice)) {
            _tmpDiscountPrice = null;
          } else {
            _tmpDiscountPrice = cursor.getDouble(_cursorIndexOfDiscountPrice);
          }
          final String _tmpCurrency;
          _tmpCurrency = cursor.getString(_cursorIndexOfCurrency);
          final String _tmpCategory;
          _tmpCategory = cursor.getString(_cursorIndexOfCategory);
          final String _tmpBrand;
          if (cursor.isNull(_cursorIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = cursor.getString(_cursorIndexOfBrand);
          }
          final String _tmpCondition;
          _tmpCondition = cursor.getString(_cursorIndexOfCondition);
          final int _tmpStockQuantity;
          _tmpStockQuantity = cursor.getInt(_cursorIndexOfStockQuantity);
          final String _tmpImagesJson;
          _tmpImagesJson = cursor.getString(_cursorIndexOfImagesJson);
          final String _tmpTagsJson;
          _tmpTagsJson = cursor.getString(_cursorIndexOfTagsJson);
          final String _tmpSellerId;
          _tmpSellerId = cursor.getString(_cursorIndexOfSellerId);
          final String _tmpSellerName;
          _tmpSellerName = cursor.getString(_cursorIndexOfSellerName);
          final String _tmpSellerAvatarUrl;
          if (cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
            _tmpSellerAvatarUrl = null;
          } else {
            _tmpSellerAvatarUrl = cursor.getString(_cursorIndexOfSellerAvatarUrl);
          }
          final boolean _tmpSellerIsVerified;
          final int _tmp;
          _tmp = cursor.getInt(_cursorIndexOfSellerIsVerified);
          _tmpSellerIsVerified = _tmp != 0;
          final String _tmpLocation;
          if (cursor.isNull(_cursorIndexOfLocation)) {
            _tmpLocation = null;
          } else {
            _tmpLocation = cursor.getString(_cursorIndexOfLocation);
          }
          final Double _tmpLatitude;
          if (cursor.isNull(_cursorIndexOfLatitude)) {
            _tmpLatitude = null;
          } else {
            _tmpLatitude = cursor.getDouble(_cursorIndexOfLatitude);
          }
          final Double _tmpLongitude;
          if (cursor.isNull(_cursorIndexOfLongitude)) {
            _tmpLongitude = null;
          } else {
            _tmpLongitude = cursor.getDouble(_cursorIndexOfLongitude);
          }
          final boolean _tmpIsNegotiable;
          final int _tmp_1;
          _tmp_1 = cursor.getInt(_cursorIndexOfIsNegotiable);
          _tmpIsNegotiable = _tmp_1 != 0;
          final boolean _tmpIsFeatured;
          final int _tmp_2;
          _tmp_2 = cursor.getInt(_cursorIndexOfIsFeatured);
          _tmpIsFeatured = _tmp_2 != 0;
          final boolean _tmpIsBoosted;
          final int _tmp_3;
          _tmp_3 = cursor.getInt(_cursorIndexOfIsBoosted);
          _tmpIsBoosted = _tmp_3 != 0;
          final boolean _tmpIsNew;
          final int _tmp_4;
          _tmp_4 = cursor.getInt(_cursorIndexOfIsNew);
          _tmpIsNew = _tmp_4 != 0;
          final boolean _tmpIsSold;
          final int _tmp_5;
          _tmp_5 = cursor.getInt(_cursorIndexOfIsSold);
          _tmpIsSold = _tmp_5 != 0;
          final int _tmpViewCount;
          _tmpViewCount = cursor.getInt(_cursorIndexOfViewCount);
          final int _tmpFavoriteCount;
          _tmpFavoriteCount = cursor.getInt(_cursorIndexOfFavoriteCount);
          final double _tmpRating;
          _tmpRating = cursor.getDouble(_cursorIndexOfRating);
          final int _tmpReviewCount;
          _tmpReviewCount = cursor.getInt(_cursorIndexOfReviewCount);
          final String _tmpCreatedAt;
          _tmpCreatedAt = cursor.getString(_cursorIndexOfCreatedAt);
          final String _tmpUpdatedAt;
          _tmpUpdatedAt = cursor.getString(_cursorIndexOfUpdatedAt);
          final long _tmpCachedAt;
          _tmpCachedAt = cursor.getLong(_cursorIndexOfCachedAt);
          _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
          _result.add(_item);
        }
        return _result;
      }
    };
  }

  @Override
  public Object getProductById(final String id,
      final Continuation<? super ProductEntity> $completion) {
    final String _sql = "SELECT * FROM products WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<ProductEntity>() {
      @Override
      @Nullable
      public ProductEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(_cursor, "description");
          final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "price");
          final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(_cursor, "discountPrice");
          final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(_cursor, "currency");
          final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(_cursor, "category");
          final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(_cursor, "brand");
          final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(_cursor, "condition");
          final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(_cursor, "stockQuantity");
          final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(_cursor, "imagesJson");
          final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(_cursor, "tagsJson");
          final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerId");
          final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerName");
          final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerAvatarUrl");
          final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(_cursor, "sellerIsVerified");
          final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "location");
          final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(_cursor, "latitude");
          final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(_cursor, "longitude");
          final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(_cursor, "isNegotiable");
          final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(_cursor, "isFeatured");
          final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(_cursor, "isBoosted");
          final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(_cursor, "isNew");
          final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(_cursor, "isSold");
          final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "viewCount");
          final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(_cursor, "favoriteCount");
          final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(_cursor, "rating");
          final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(_cursor, "reviewCount");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "cachedAt");
          final ProductEntity _result;
          if (_cursor.moveToFirst()) {
            final String _tmpId;
            _tmpId = _cursor.getString(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDescription;
            _tmpDescription = _cursor.getString(_cursorIndexOfDescription);
            final double _tmpPrice;
            _tmpPrice = _cursor.getDouble(_cursorIndexOfPrice);
            final Double _tmpDiscountPrice;
            if (_cursor.isNull(_cursorIndexOfDiscountPrice)) {
              _tmpDiscountPrice = null;
            } else {
              _tmpDiscountPrice = _cursor.getDouble(_cursorIndexOfDiscountPrice);
            }
            final String _tmpCurrency;
            _tmpCurrency = _cursor.getString(_cursorIndexOfCurrency);
            final String _tmpCategory;
            _tmpCategory = _cursor.getString(_cursorIndexOfCategory);
            final String _tmpBrand;
            if (_cursor.isNull(_cursorIndexOfBrand)) {
              _tmpBrand = null;
            } else {
              _tmpBrand = _cursor.getString(_cursorIndexOfBrand);
            }
            final String _tmpCondition;
            _tmpCondition = _cursor.getString(_cursorIndexOfCondition);
            final int _tmpStockQuantity;
            _tmpStockQuantity = _cursor.getInt(_cursorIndexOfStockQuantity);
            final String _tmpImagesJson;
            _tmpImagesJson = _cursor.getString(_cursorIndexOfImagesJson);
            final String _tmpTagsJson;
            _tmpTagsJson = _cursor.getString(_cursorIndexOfTagsJson);
            final String _tmpSellerId;
            _tmpSellerId = _cursor.getString(_cursorIndexOfSellerId);
            final String _tmpSellerName;
            _tmpSellerName = _cursor.getString(_cursorIndexOfSellerName);
            final String _tmpSellerAvatarUrl;
            if (_cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
              _tmpSellerAvatarUrl = null;
            } else {
              _tmpSellerAvatarUrl = _cursor.getString(_cursorIndexOfSellerAvatarUrl);
            }
            final boolean _tmpSellerIsVerified;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfSellerIsVerified);
            _tmpSellerIsVerified = _tmp != 0;
            final String _tmpLocation;
            if (_cursor.isNull(_cursorIndexOfLocation)) {
              _tmpLocation = null;
            } else {
              _tmpLocation = _cursor.getString(_cursorIndexOfLocation);
            }
            final Double _tmpLatitude;
            if (_cursor.isNull(_cursorIndexOfLatitude)) {
              _tmpLatitude = null;
            } else {
              _tmpLatitude = _cursor.getDouble(_cursorIndexOfLatitude);
            }
            final Double _tmpLongitude;
            if (_cursor.isNull(_cursorIndexOfLongitude)) {
              _tmpLongitude = null;
            } else {
              _tmpLongitude = _cursor.getDouble(_cursorIndexOfLongitude);
            }
            final boolean _tmpIsNegotiable;
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsNegotiable);
            _tmpIsNegotiable = _tmp_1 != 0;
            final boolean _tmpIsFeatured;
            final int _tmp_2;
            _tmp_2 = _cursor.getInt(_cursorIndexOfIsFeatured);
            _tmpIsFeatured = _tmp_2 != 0;
            final boolean _tmpIsBoosted;
            final int _tmp_3;
            _tmp_3 = _cursor.getInt(_cursorIndexOfIsBoosted);
            _tmpIsBoosted = _tmp_3 != 0;
            final boolean _tmpIsNew;
            final int _tmp_4;
            _tmp_4 = _cursor.getInt(_cursorIndexOfIsNew);
            _tmpIsNew = _tmp_4 != 0;
            final boolean _tmpIsSold;
            final int _tmp_5;
            _tmp_5 = _cursor.getInt(_cursorIndexOfIsSold);
            _tmpIsSold = _tmp_5 != 0;
            final int _tmpViewCount;
            _tmpViewCount = _cursor.getInt(_cursorIndexOfViewCount);
            final int _tmpFavoriteCount;
            _tmpFavoriteCount = _cursor.getInt(_cursorIndexOfFavoriteCount);
            final double _tmpRating;
            _tmpRating = _cursor.getDouble(_cursorIndexOfRating);
            final int _tmpReviewCount;
            _tmpReviewCount = _cursor.getInt(_cursorIndexOfReviewCount);
            final String _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getString(_cursorIndexOfCreatedAt);
            final String _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getString(_cursorIndexOfUpdatedAt);
            final long _tmpCachedAt;
            _tmpCachedAt = _cursor.getLong(_cursorIndexOfCachedAt);
            _result = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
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
  public PagingSource<Integer, ProductEntity> searchProducts(final String query) {
    final String _sql = "SELECT * FROM products WHERE title LIKE '%' || ? || '%' OR description LIKE '%' || ? || '%' OR category LIKE '%' || ? || '%' ORDER BY createdAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 3);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    _argIndex = 3;
    _statement.bindString(_argIndex, query);
    return new LimitOffsetPagingSource<ProductEntity>(_statement, __db, "products") {
      @Override
      @NonNull
      protected List<ProductEntity> convertRows(@NonNull final Cursor cursor) {
        final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(cursor, "id");
        final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(cursor, "title");
        final int _cursorIndexOfDescription = CursorUtil.getColumnIndexOrThrow(cursor, "description");
        final int _cursorIndexOfPrice = CursorUtil.getColumnIndexOrThrow(cursor, "price");
        final int _cursorIndexOfDiscountPrice = CursorUtil.getColumnIndexOrThrow(cursor, "discountPrice");
        final int _cursorIndexOfCurrency = CursorUtil.getColumnIndexOrThrow(cursor, "currency");
        final int _cursorIndexOfCategory = CursorUtil.getColumnIndexOrThrow(cursor, "category");
        final int _cursorIndexOfBrand = CursorUtil.getColumnIndexOrThrow(cursor, "brand");
        final int _cursorIndexOfCondition = CursorUtil.getColumnIndexOrThrow(cursor, "condition");
        final int _cursorIndexOfStockQuantity = CursorUtil.getColumnIndexOrThrow(cursor, "stockQuantity");
        final int _cursorIndexOfImagesJson = CursorUtil.getColumnIndexOrThrow(cursor, "imagesJson");
        final int _cursorIndexOfTagsJson = CursorUtil.getColumnIndexOrThrow(cursor, "tagsJson");
        final int _cursorIndexOfSellerId = CursorUtil.getColumnIndexOrThrow(cursor, "sellerId");
        final int _cursorIndexOfSellerName = CursorUtil.getColumnIndexOrThrow(cursor, "sellerName");
        final int _cursorIndexOfSellerAvatarUrl = CursorUtil.getColumnIndexOrThrow(cursor, "sellerAvatarUrl");
        final int _cursorIndexOfSellerIsVerified = CursorUtil.getColumnIndexOrThrow(cursor, "sellerIsVerified");
        final int _cursorIndexOfLocation = CursorUtil.getColumnIndexOrThrow(cursor, "location");
        final int _cursorIndexOfLatitude = CursorUtil.getColumnIndexOrThrow(cursor, "latitude");
        final int _cursorIndexOfLongitude = CursorUtil.getColumnIndexOrThrow(cursor, "longitude");
        final int _cursorIndexOfIsNegotiable = CursorUtil.getColumnIndexOrThrow(cursor, "isNegotiable");
        final int _cursorIndexOfIsFeatured = CursorUtil.getColumnIndexOrThrow(cursor, "isFeatured");
        final int _cursorIndexOfIsBoosted = CursorUtil.getColumnIndexOrThrow(cursor, "isBoosted");
        final int _cursorIndexOfIsNew = CursorUtil.getColumnIndexOrThrow(cursor, "isNew");
        final int _cursorIndexOfIsSold = CursorUtil.getColumnIndexOrThrow(cursor, "isSold");
        final int _cursorIndexOfViewCount = CursorUtil.getColumnIndexOrThrow(cursor, "viewCount");
        final int _cursorIndexOfFavoriteCount = CursorUtil.getColumnIndexOrThrow(cursor, "favoriteCount");
        final int _cursorIndexOfRating = CursorUtil.getColumnIndexOrThrow(cursor, "rating");
        final int _cursorIndexOfReviewCount = CursorUtil.getColumnIndexOrThrow(cursor, "reviewCount");
        final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "createdAt");
        final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(cursor, "updatedAt");
        final int _cursorIndexOfCachedAt = CursorUtil.getColumnIndexOrThrow(cursor, "cachedAt");
        final List<ProductEntity> _result = new ArrayList<ProductEntity>(cursor.getCount());
        while (cursor.moveToNext()) {
          final ProductEntity _item;
          final String _tmpId;
          _tmpId = cursor.getString(_cursorIndexOfId);
          final String _tmpTitle;
          _tmpTitle = cursor.getString(_cursorIndexOfTitle);
          final String _tmpDescription;
          _tmpDescription = cursor.getString(_cursorIndexOfDescription);
          final double _tmpPrice;
          _tmpPrice = cursor.getDouble(_cursorIndexOfPrice);
          final Double _tmpDiscountPrice;
          if (cursor.isNull(_cursorIndexOfDiscountPrice)) {
            _tmpDiscountPrice = null;
          } else {
            _tmpDiscountPrice = cursor.getDouble(_cursorIndexOfDiscountPrice);
          }
          final String _tmpCurrency;
          _tmpCurrency = cursor.getString(_cursorIndexOfCurrency);
          final String _tmpCategory;
          _tmpCategory = cursor.getString(_cursorIndexOfCategory);
          final String _tmpBrand;
          if (cursor.isNull(_cursorIndexOfBrand)) {
            _tmpBrand = null;
          } else {
            _tmpBrand = cursor.getString(_cursorIndexOfBrand);
          }
          final String _tmpCondition;
          _tmpCondition = cursor.getString(_cursorIndexOfCondition);
          final int _tmpStockQuantity;
          _tmpStockQuantity = cursor.getInt(_cursorIndexOfStockQuantity);
          final String _tmpImagesJson;
          _tmpImagesJson = cursor.getString(_cursorIndexOfImagesJson);
          final String _tmpTagsJson;
          _tmpTagsJson = cursor.getString(_cursorIndexOfTagsJson);
          final String _tmpSellerId;
          _tmpSellerId = cursor.getString(_cursorIndexOfSellerId);
          final String _tmpSellerName;
          _tmpSellerName = cursor.getString(_cursorIndexOfSellerName);
          final String _tmpSellerAvatarUrl;
          if (cursor.isNull(_cursorIndexOfSellerAvatarUrl)) {
            _tmpSellerAvatarUrl = null;
          } else {
            _tmpSellerAvatarUrl = cursor.getString(_cursorIndexOfSellerAvatarUrl);
          }
          final boolean _tmpSellerIsVerified;
          final int _tmp;
          _tmp = cursor.getInt(_cursorIndexOfSellerIsVerified);
          _tmpSellerIsVerified = _tmp != 0;
          final String _tmpLocation;
          if (cursor.isNull(_cursorIndexOfLocation)) {
            _tmpLocation = null;
          } else {
            _tmpLocation = cursor.getString(_cursorIndexOfLocation);
          }
          final Double _tmpLatitude;
          if (cursor.isNull(_cursorIndexOfLatitude)) {
            _tmpLatitude = null;
          } else {
            _tmpLatitude = cursor.getDouble(_cursorIndexOfLatitude);
          }
          final Double _tmpLongitude;
          if (cursor.isNull(_cursorIndexOfLongitude)) {
            _tmpLongitude = null;
          } else {
            _tmpLongitude = cursor.getDouble(_cursorIndexOfLongitude);
          }
          final boolean _tmpIsNegotiable;
          final int _tmp_1;
          _tmp_1 = cursor.getInt(_cursorIndexOfIsNegotiable);
          _tmpIsNegotiable = _tmp_1 != 0;
          final boolean _tmpIsFeatured;
          final int _tmp_2;
          _tmp_2 = cursor.getInt(_cursorIndexOfIsFeatured);
          _tmpIsFeatured = _tmp_2 != 0;
          final boolean _tmpIsBoosted;
          final int _tmp_3;
          _tmp_3 = cursor.getInt(_cursorIndexOfIsBoosted);
          _tmpIsBoosted = _tmp_3 != 0;
          final boolean _tmpIsNew;
          final int _tmp_4;
          _tmp_4 = cursor.getInt(_cursorIndexOfIsNew);
          _tmpIsNew = _tmp_4 != 0;
          final boolean _tmpIsSold;
          final int _tmp_5;
          _tmp_5 = cursor.getInt(_cursorIndexOfIsSold);
          _tmpIsSold = _tmp_5 != 0;
          final int _tmpViewCount;
          _tmpViewCount = cursor.getInt(_cursorIndexOfViewCount);
          final int _tmpFavoriteCount;
          _tmpFavoriteCount = cursor.getInt(_cursorIndexOfFavoriteCount);
          final double _tmpRating;
          _tmpRating = cursor.getDouble(_cursorIndexOfRating);
          final int _tmpReviewCount;
          _tmpReviewCount = cursor.getInt(_cursorIndexOfReviewCount);
          final String _tmpCreatedAt;
          _tmpCreatedAt = cursor.getString(_cursorIndexOfCreatedAt);
          final String _tmpUpdatedAt;
          _tmpUpdatedAt = cursor.getString(_cursorIndexOfUpdatedAt);
          final long _tmpCachedAt;
          _tmpCachedAt = cursor.getLong(_cursorIndexOfCachedAt);
          _item = new ProductEntity(_tmpId,_tmpTitle,_tmpDescription,_tmpPrice,_tmpDiscountPrice,_tmpCurrency,_tmpCategory,_tmpBrand,_tmpCondition,_tmpStockQuantity,_tmpImagesJson,_tmpTagsJson,_tmpSellerId,_tmpSellerName,_tmpSellerAvatarUrl,_tmpSellerIsVerified,_tmpLocation,_tmpLatitude,_tmpLongitude,_tmpIsNegotiable,_tmpIsFeatured,_tmpIsBoosted,_tmpIsNew,_tmpIsSold,_tmpViewCount,_tmpFavoriteCount,_tmpRating,_tmpReviewCount,_tmpCreatedAt,_tmpUpdatedAt,_tmpCachedAt);
          _result.add(_item);
        }
        return _result;
      }
    };
  }

  @Override
  public Object getCount(final Continuation<? super Integer> $completion) {
    final String _sql = "SELECT COUNT(*) FROM products";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<Integer>() {
      @Override
      @NonNull
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final int _tmp;
            _tmp = _cursor.getInt(0);
            _result = _tmp;
          } else {
            _result = 0;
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
