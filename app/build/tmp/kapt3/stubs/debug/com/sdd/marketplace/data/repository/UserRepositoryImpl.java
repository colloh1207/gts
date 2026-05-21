package com.sdd.marketplace.data.repository;

import android.content.Context;
import android.net.Uri;
import com.sdd.marketplace.BuildConfig;
import com.sdd.marketplace.data.local.dao.UserDao;
import com.sdd.marketplace.data.local.entities.UserEntity;
import com.sdd.marketplace.data.remote.dto.UserDto;
import com.sdd.marketplace.domain.model.User;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.UserRepository;
import dagger.hilt.android.qualifiers.ApplicationContext;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.storage.Storage;
import io.github.jan.supabase.auth.Auth;
import kotlinx.coroutines.flow.*;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\b\u0001\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0014\u0010\u0015J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001c0\u0017H\u0016J\u0010\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0017H\u0016J\u0018\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00172\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\"\u001a\u00020 H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b#\u0010$J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b&\u0010\u0015J$\u0010\'\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010(\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010\u0015J0\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00190\u00102\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020-0,H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b.\u0010/J$\u00100\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u00101\u001a\u000202H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b3\u00104J\f\u00105\u001a\u00020\u0019*\u000206H\u0002J\f\u00107\u001a\u000206*\u000208H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00069"}, d2 = {"Lcom/sdd/marketplace/data/repository/UserRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/UserRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "storage", "Lio/github/jan/supabase/storage/Storage;", "userDao", "Lcom/sdd/marketplace/data/local/dao/UserDao;", "auth", "Lio/github/jan/supabase/auth/Auth;", "authRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "context", "Landroid/content/Context;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/storage/Storage;Lcom/sdd/marketplace/data/local/dao/UserDao;Lio/github/jan/supabase/auth/Auth;Lcom/sdd/marketplace/domain/repository/AuthRepository;Landroid/content/Context;)V", "followUser", "Lkotlin/Result;", "", "userId", "", "followUser-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFollowers", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/sdd/marketplace/domain/model/User;", "getFollowing", "getFollowingIds", "", "getMyProfile", "getUserProfile", "isFollowing", "", "setOnlineStatus", "isOnline", "setOnlineStatus-gIAlu-s", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unfollowUser", "unfollowUser-gIAlu-s", "updateFcmToken", "token", "updateFcmToken-gIAlu-s", "updateProfile", "updates", "", "", "updateProfile-gIAlu-s", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadAvatar", "uri", "Landroid/net/Uri;", "uploadAvatar-gIAlu-s", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toDomain", "Lcom/sdd/marketplace/data/local/entities/UserEntity;", "toEntity", "Lcom/sdd/marketplace/data/remote/dto/UserDto;", "app_debug"})
public final class UserRepositoryImpl implements com.sdd.marketplace.domain.repository.UserRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.storage.Storage storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.data.local.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.auth.Auth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    
    @javax.inject.Inject()
    public UserRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.storage.Storage storage, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.dao.UserDao userDao, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.auth.Auth auth, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.AuthRepository authRepository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.User> getUserProfile(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.User> getMyProfile() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> isFollowing(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.User>> getFollowers(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.User>> getFollowing(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.Set<java.lang.String>> getFollowingIds() {
        return null;
    }
    
    private final com.sdd.marketplace.data.local.entities.UserEntity toEntity(com.sdd.marketplace.data.remote.dto.UserDto $this$toEntity) {
        return null;
    }
    
    private final com.sdd.marketplace.domain.model.User toDomain(com.sdd.marketplace.data.local.entities.UserEntity $this$toDomain) {
        return null;
    }
}