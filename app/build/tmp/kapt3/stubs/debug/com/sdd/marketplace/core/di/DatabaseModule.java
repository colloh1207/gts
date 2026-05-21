package com.sdd.marketplace.core.di;

import android.content.Context;
import androidx.room.Room;
import com.sdd.marketplace.data.local.SddDatabase;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import net.sqlcipher.database.SQLiteDatabase;
import net.sqlcipher.database.SupportFactory;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u000f\u001a\u00020\u00062\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0006H\u0007\u00a8\u0006\u0014"}, d2 = {"Lcom/sdd/marketplace/core/di/DatabaseModule;", "", "()V", "provideChatDao", "Lcom/sdd/marketplace/data/local/dao/ChatDao;", "db", "Lcom/sdd/marketplace/data/local/SddDatabase;", "provideFavoriteDao", "Lcom/sdd/marketplace/data/local/dao/FavoriteDao;", "provideMessageDao", "Lcom/sdd/marketplace/data/local/dao/MessageDao;", "provideNotificationDao", "Lcom/sdd/marketplace/data/local/dao/NotificationDao;", "provideProductDao", "Lcom/sdd/marketplace/data/local/dao/ProductDao;", "provideSddDatabase", "context", "Landroid/content/Context;", "provideUserDao", "Lcom/sdd/marketplace/data/local/dao/UserDao;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public final class DatabaseModule {
    @org.jetbrains.annotations.NotNull()
    public static final com.sdd.marketplace.core.di.DatabaseModule INSTANCE = null;
    
    private DatabaseModule() {
        super();
    }
    
    @dagger.Provides()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.SddDatabase provideSddDatabase(@dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.ProductDao provideProductDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.UserDao provideUserDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.ChatDao provideChatDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.MessageDao provideMessageDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.NotificationDao provideNotificationDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
    
    @dagger.Provides()
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.local.dao.FavoriteDao provideFavoriteDao(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.SddDatabase db) {
        return null;
    }
}