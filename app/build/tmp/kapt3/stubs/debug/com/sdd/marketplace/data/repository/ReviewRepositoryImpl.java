package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.remote.dto.ReviewDto;
import com.sdd.marketplace.data.remote.dto.ReviewReplyDto;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.ReviewRepository;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.postgrest.Postgrest;
import kotlinx.coroutines.flow.*;
import kotlinx.serialization.json.*;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0013\u0010\u000fJ\u001c\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\f\u001a\u00020\rH\u0016J\"\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00160\u00152\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00152\u0006\u0010\u001d\u001a\u00020\rH\u0016J$\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001f\u0010\u000fJ,\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010!\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\"\u0010#J$\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0012\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b%\u0010\u000fJ<\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00170\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\'\u001a\u00020(2\u0006\u0010)\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b*\u0010+R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006,"}, d2 = {"Lcom/sdd/marketplace/data/repository/ReviewRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/ReviewRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "auth", "Lio/github/jan/supabase/auth/Auth;", "authRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/auth/Auth;Lcom/sdd/marketplace/domain/repository/AuthRepository;)V", "canWriteReview", "Lkotlin/Result;", "", "productId", "", "canWriteReview-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteReview", "", "reviewId", "deleteReview-gIAlu-s", "getProductReviews", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/sdd/marketplace/domain/model/Review;", "getReviewReplies", "Lcom/sdd/marketplace/domain/model/ReviewReply;", "getReviewSummary", "Lcom/sdd/marketplace/domain/model/ReviewSummary;", "getSellerReviews", "sellerId", "markHelpful", "markHelpful-gIAlu-s", "replyToReview", "content", "replyToReview-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "unmarkHelpful", "unmarkHelpful-gIAlu-s", "writeReview", "rating", "", "comment", "writeReview-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ReviewRepositoryImpl implements com.sdd.marketplace.domain.repository.ReviewRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.auth.Auth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.AuthRepository authRepository = null;
    
    @javax.inject.Inject()
    public ReviewRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.auth.Auth auth, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Review>> getProductReviews(@org.jetbrains.annotations.NotNull()
    java.lang.String productId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Review>> getSellerReviews(@org.jetbrains.annotations.NotNull()
    java.lang.String sellerId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getReviewSummary(@org.jetbrains.annotations.NotNull()
    java.lang.String productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super com.sdd.marketplace.domain.model.ReviewSummary> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object getReviewReplies(@org.jetbrains.annotations.NotNull()
    java.lang.String reviewId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlinx.coroutines.flow.Flow<? extends java.util.List<com.sdd.marketplace.domain.model.ReviewReply>>> $completion) {
        return null;
    }
}