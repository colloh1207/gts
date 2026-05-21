package com.sdd.marketplace.core.di;

import com.sdd.marketplace.data.repository.*;
import com.sdd.marketplace.domain.repository.*;
import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;
import javax.inject.Singleton;

@dagger.Module()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\'\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\'J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\tH\'J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\fH\'J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u000fH\'J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0012H\'J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0015H\'J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u0018H\'J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u001bH\'J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u001eH\'J\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0005\u001a\u00020!H\'J\u0010\u0010\"\u001a\u00020#2\u0006\u0010\u0005\u001a\u00020$H\'\u00a8\u0006%"}, d2 = {"Lcom/sdd/marketplace/core/di/RepositoryModule;", "", "()V", "bindAuthRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "impl", "Lcom/sdd/marketplace/data/repository/AuthRepositoryImpl;", "bindBlockRepository", "Lcom/sdd/marketplace/domain/repository/BlockRepository;", "Lcom/sdd/marketplace/data/repository/BlockRepositoryImpl;", "bindChatRepository", "Lcom/sdd/marketplace/domain/repository/ChatRepository;", "Lcom/sdd/marketplace/data/repository/ChatRepositoryImpl;", "bindFavoriteRepository", "Lcom/sdd/marketplace/domain/repository/FavoriteRepository;", "Lcom/sdd/marketplace/data/repository/FavoriteRepositoryImpl;", "bindKycRepository", "Lcom/sdd/marketplace/domain/repository/KycRepository;", "Lcom/sdd/marketplace/data/repository/KycRepositoryImpl;", "bindNotificationRepository", "Lcom/sdd/marketplace/domain/repository/NotificationRepository;", "Lcom/sdd/marketplace/data/repository/NotificationRepositoryImpl;", "bindOrderRepository", "Lcom/sdd/marketplace/domain/repository/OrderRepository;", "Lcom/sdd/marketplace/data/repository/OrderRepositoryImpl;", "bindProductRepository", "Lcom/sdd/marketplace/domain/repository/ProductRepository;", "Lcom/sdd/marketplace/data/repository/ProductRepositoryImpl;", "bindReviewRepository", "Lcom/sdd/marketplace/domain/repository/ReviewRepository;", "Lcom/sdd/marketplace/data/repository/ReviewRepositoryImpl;", "bindSearchRepository", "Lcom/sdd/marketplace/domain/repository/SearchRepository;", "Lcom/sdd/marketplace/data/repository/SearchRepositoryImpl;", "bindUserRepository", "Lcom/sdd/marketplace/domain/repository/UserRepository;", "Lcom/sdd/marketplace/data/repository/UserRepositoryImpl;", "app_debug"})
@dagger.hilt.InstallIn(value = {dagger.hilt.components.SingletonComponent.class})
public abstract class RepositoryModule {
    
    public RepositoryModule() {
        super();
    }
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.AuthRepository bindAuthRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.AuthRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.ProductRepository bindProductRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.ProductRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.ChatRepository bindChatRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.ChatRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.UserRepository bindUserRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.UserRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.NotificationRepository bindNotificationRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.NotificationRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.FavoriteRepository bindFavoriteRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.FavoriteRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.ReviewRepository bindReviewRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.ReviewRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.SearchRepository bindSearchRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.SearchRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.OrderRepository bindOrderRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.OrderRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.BlockRepository bindBlockRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.BlockRepositoryImpl impl);
    
    @dagger.Binds()
    @javax.inject.Singleton()
    @org.jetbrains.annotations.NotNull()
    public abstract com.sdd.marketplace.domain.repository.KycRepository bindKycRepository(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.repository.KycRepositoryImpl impl);
}