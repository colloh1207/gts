package com.sdd.marketplace.data.repository;

import androidx.paging.*;
import com.sdd.marketplace.BuildConfig;
import com.sdd.marketplace.data.local.dao.ProductDao;
import com.sdd.marketplace.data.remote.dto.CreateProductRequest;
import com.sdd.marketplace.data.remote.dto.ProductDto;
import com.sdd.marketplace.domain.model.Category;
import com.sdd.marketplace.domain.model.Product;
import com.sdd.marketplace.domain.repository.ProductRepository;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.postgrest.query.Order;
import io.github.jan.supabase.storage.Storage;
import kotlinx.coroutines.flow.*;
import timber.log.Timber;
import java.io.File;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ$\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u000e\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0011\u0010\u000fJ2\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u0016H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0016H\u0002J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u000fJ\u0014\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00160\u001eH\u0016J\u0014\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00160\u001eH\u0016J,\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00160\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"H\u0016J$\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b&\u0010\u000fJ(\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130(0\u001e2\b\u0010)\u001a\u0004\u0018\u00010\r2\b\u0010*\u001a\u0004\u0018\u00010\rH\u0016J\u001c\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130(0\u001e2\u0006\u0010,\u001a\u00020\rH\u0016J\u0014\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00160\u001eH\u0016J\u0016\u0010.\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000fJ$\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b0\u0010\u000fJ\u000e\u00101\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u00102J\u0018\u00103\u001a\u00020\u000b2\b\u0010)\u001a\u0004\u0018\u00010\rH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u001c\u00104\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130(0\u001e2\u0006\u00105\u001a\u00020\rH\u0016J$\u00106\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u0013H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b7\u00108R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u00069"}, d2 = {"Lcom/sdd/marketplace/data/repository/ProductRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/ProductRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "storage", "Lio/github/jan/supabase/storage/Storage;", "productDao", "Lcom/sdd/marketplace/data/local/dao/ProductDao;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/storage/Storage;Lcom/sdd/marketplace/data/local/dao/ProductDao;)V", "archiveProduct", "Lkotlin/Result;", "", "productId", "", "archiveProduct-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "boostProduct", "boostProduct-gIAlu-s", "createProduct", "Lcom/sdd/marketplace/domain/model/Product;", "product", "imagePaths", "", "createProduct-0E7RQCE", "(Lcom/sdd/marketplace/domain/model/Product;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "defaultCategories", "Lcom/sdd/marketplace/domain/model/Category;", "deleteProduct", "deleteProduct-gIAlu-s", "getCategories", "Lkotlinx/coroutines/flow/Flow;", "getFeaturedProducts", "getNearbyProducts", "lat", "", "lng", "radiusKm", "getProduct", "getProduct-gIAlu-s", "getProducts", "Landroidx/paging/PagingData;", "category", "searchQuery", "getSellerProducts", "sellerId", "getTrendingProducts", "incrementViewCount", "markAsSold", "markAsSold-gIAlu-s", "refreshFeaturedProducts", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "refreshProducts", "searchProducts", "query", "updateProduct", "updateProduct-gIAlu-s", "(Lcom/sdd/marketplace/domain/model/Product;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class ProductRepositoryImpl implements com.sdd.marketplace.domain.repository.ProductRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.storage.Storage storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.data.local.dao.ProductDao productDao = null;
    
    @javax.inject.Inject()
    public ProductRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.storage.Storage storage, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.dao.ProductDao productDao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.sdd.marketplace.domain.model.Product>> getProducts(@org.jetbrains.annotations.Nullable()
    java.lang.String category, @org.jetbrains.annotations.Nullable()
    java.lang.String searchQuery) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Product>> getFeaturedProducts() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Product>> getTrendingProducts() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Product>> getNearbyProducts(double lat, double lng, double radiusKm) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.sdd.marketplace.domain.model.Product>> getSellerProducts(@org.jetbrains.annotations.NotNull()
    java.lang.String sellerId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Category>> getCategories() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object incrementViewCount(@org.jetbrains.annotations.NotNull()
    java.lang.String productId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<androidx.paging.PagingData<com.sdd.marketplace.domain.model.Product>> searchProducts(@org.jetbrains.annotations.NotNull()
    java.lang.String query) {
        return null;
    }
    
    private final java.lang.Object refreshProducts(java.lang.String category, kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.lang.Object refreshFeaturedProducts(kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    private final java.util.List<com.sdd.marketplace.domain.model.Category> defaultCategories() {
        return null;
    }
}