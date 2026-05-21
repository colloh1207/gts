package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.UserDao;
import com.sdd.marketplace.data.remote.dto.UserDto;
import com.sdd.marketplace.domain.model.User;
import com.sdd.marketplace.domain.repository.AuthRepository;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.auth.OtpType;
import io.github.jan.supabase.auth.providers.builtin.Email;
import io.github.jan.supabase.auth.providers.builtin.Phone;
import io.github.jan.supabase.postgrest.Postgrest;
import kotlinx.coroutines.flow.*;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u001e\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014J8\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00172\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0017H\u0082@\u00a2\u0006\u0002\u0010\u001bJ\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0002\u0010\u001dJ\n\u0010\u001e\u001a\u0004\u0018\u00010\u0017H\u0016J\u001c\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b \u0010\u0014J$\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0019\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\"\u0010\u001dJ\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b$\u0010\u0014J,\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\'\u0010(J$\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u001a\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b*\u0010\u001dJ\u001c\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b,\u0010\u0014J<\u0010-\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u0010&\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b.\u0010\u001bJ$\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u00100\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b1\u0010\u001dJ,\u00102\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00112\u0006\u0010\u001a\u001a\u00020\u00172\u0006\u00103\u001a\u00020\u0017H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b4\u0010(R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\nX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00065"}, d2 = {"Lcom/sdd/marketplace/data/repository/AuthRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "auth", "Lio/github/jan/supabase/auth/Auth;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "userDao", "Lcom/sdd/marketplace/data/local/dao/UserDao;", "(Lio/github/jan/supabase/auth/Auth;Lio/github/jan/supabase/postgrest/Postgrest;Lcom/sdd/marketplace/data/local/dao/UserDao;)V", "currentUser", "Lkotlinx/coroutines/flow/Flow;", "Lcom/sdd/marketplace/domain/model/User;", "getCurrentUser", "()Lkotlinx/coroutines/flow/Flow;", "isAuthenticated", "", "deleteAccount", "Lkotlin/Result;", "", "deleteAccount-IoAF18A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ensureUserProfile", "userId", "", "fullName", "email", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUserProfile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentUserId", "refreshSession", "refreshSession-IoAF18A", "sendPasswordResetEmail", "sendPasswordResetEmail-gIAlu-s", "signInAnonymously", "signInAnonymously-IoAF18A", "signInWithEmail", "password", "signInWithEmail-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signInWithPhone", "signInWithPhone-gIAlu-s", "signOut", "signOut-IoAF18A", "signUpWithEmail", "signUpWithEmail-yxL6bBk", "updatePassword", "newPassword", "updatePassword-gIAlu-s", "verifyOtp", "otp", "verifyOtp-0E7RQCE", "app_debug"})
public final class AuthRepositoryImpl implements com.sdd.marketplace.domain.repository.AuthRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.auth.Auth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.data.local.dao.UserDao userDao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.User> currentUser = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Boolean> isAuthenticated = null;
    
    @javax.inject.Inject()
    public AuthRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.auth.Auth auth, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.dao.UserDao userDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.User> getCurrentUser() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> isAuthenticated() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.String getCurrentUserId() {
        return null;
    }
    
    private final java.lang.Object fetchUserProfile(java.lang.String userId, kotlin.coroutines.Continuation<? super com.sdd.marketplace.domain.model.User> $completion) {
        return null;
    }
    
    private final java.lang.Object ensureUserProfile(java.lang.String userId, java.lang.String fullName, java.lang.String email, java.lang.String phone, kotlin.coroutines.Continuation<? super com.sdd.marketplace.domain.model.User> $completion) {
        return null;
    }
}