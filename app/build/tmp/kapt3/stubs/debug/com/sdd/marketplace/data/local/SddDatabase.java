package com.sdd.marketplace.data.local;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.sdd.marketplace.data.local.dao.*;
import com.sdd.marketplace.data.local.entities.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\fH&J\b\u0010\r\u001a\u00020\u000eH&\u00a8\u0006\u000f"}, d2 = {"Lcom/sdd/marketplace/data/local/SddDatabase;", "Landroidx/room/RoomDatabase;", "()V", "chatDao", "Lcom/sdd/marketplace/data/local/dao/ChatDao;", "favoriteDao", "Lcom/sdd/marketplace/data/local/dao/FavoriteDao;", "messageDao", "Lcom/sdd/marketplace/data/local/dao/MessageDao;", "notificationDao", "Lcom/sdd/marketplace/data/local/dao/NotificationDao;", "productDao", "Lcom/sdd/marketplace/data/local/dao/ProductDao;", "userDao", "Lcom/sdd/marketplace/data/local/dao/UserDao;", "app_debug"})
@androidx.room.Database(entities = {com.sdd.marketplace.data.local.entities.ProductEntity.class, com.sdd.marketplace.data.local.entities.UserEntity.class, com.sdd.marketplace.data.local.entities.MessageEntity.class, com.sdd.marketplace.data.local.entities.ChatEntity.class, com.sdd.marketplace.data.local.entities.NotificationEntity.class, com.sdd.marketplace.data.local.entities.FavoriteEntity.class}, version = 1, exportSchema = false)
public abstract class SddDatabase extends androidx.room.RoomDatabase {
    
    public SddDatabase() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.ProductDao productDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.UserDao userDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.ChatDao chatDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.MessageDao messageDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.NotificationDao notificationDao();
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.data.local.dao.FavoriteDao favoriteDao();
}