package com.sdd.marketplace.data.repository;

import android.content.Context;
import android.net.Uri;
import com.sdd.marketplace.data.remote.dto.*;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.KycRepository;
import dagger.hilt.android.qualifiers.ApplicationContext;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.storage.Storage;
import io.github.jan.supabase.auth.Auth;
import kotlinx.coroutines.flow.*;
import kotlinx.serialization.json.*;
import timber.log.Timber;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fH\u0016J>\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J>\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\r0\u000f2\u0006\u0010\u001a\u001a\u00020\u001b2\u0018\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00160\u00140\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001dJ,\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\u000f2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u0011H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b!\u0010\"J\u001a\u0010#\u001a\u00020\r*\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u0013H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006\'"}, d2 = {"Lcom/sdd/marketplace/data/repository/KycRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/KycRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "auth", "Lio/github/jan/supabase/auth/Auth;", "storage", "Lio/github/jan/supabase/storage/Storage;", "context", "Landroid/content/Context;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/auth/Auth;Lio/github/jan/supabase/storage/Storage;Landroid/content/Context;)V", "getMyKycStatus", "Lkotlinx/coroutines/flow/Flow;", "Lcom/sdd/marketplace/domain/model/KycSubmission;", "resubmitKyc", "Lkotlin/Result;", "submissionId", "", "documents", "", "Lkotlin/Pair;", "Lcom/sdd/marketplace/domain/model/KycDocumentType;", "Landroid/net/Uri;", "resubmitKyc-0E7RQCE", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "submitKyc", "personalInfo", "Lcom/sdd/marketplace/domain/model/KycPersonalInfo;", "submitKyc-0E7RQCE", "(Lcom/sdd/marketplace/domain/model/KycPersonalInfo;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "uploadDocument", "uri", "folder", "uploadDocument-0E7RQCE", "(Landroid/net/Uri;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toDomain", "Lcom/sdd/marketplace/data/remote/dto/KycSubmissionDto;", "docs", "Lcom/sdd/marketplace/data/remote/dto/KycDocumentDto;", "app_debug"})
public final class KycRepositoryImpl implements com.sdd.marketplace.domain.repository.KycRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.auth.Auth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.storage.Storage storage = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    
    @javax.inject.Inject()
    public KycRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.auth.Auth auth, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.storage.Storage storage, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.KycSubmission> getMyKycStatus() {
        return null;
    }
    
    private final com.sdd.marketplace.domain.model.KycSubmission toDomain(com.sdd.marketplace.data.remote.dto.KycSubmissionDto $this$toDomain, java.util.List<com.sdd.marketplace.data.remote.dto.KycDocumentDto> docs) {
        return null;
    }
}