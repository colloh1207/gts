package com.sdd.marketplace.feature.product.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J\u0006\u0010!\u001a\u00020\"J\u0006\u0010#\u001a\u00020$J\u0006\u0010%\u001a\u00020\"J\b\u0010&\u001a\u00020\"H\u0002J\b\u0010\'\u001a\u00020\"H\u0002J\u0010\u0010(\u001a\u00020\"2\u0006\u0010)\u001a\u00020\u001cH\u0002J\u0016\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-J\u0006\u0010.\u001a\u00020\"J\u0016\u0010/\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u001c2\u0006\u00100\u001a\u00020\u001cJ\u0016\u00101\u001a\u00020\"2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001cJ\u000e\u00105\u001a\u00020$2\u0006\u00106\u001a\u00020\u001cJ\u000e\u00107\u001a\u00020$2\u0006\u00108\u001a\u000209J\u0006\u0010:\u001a\u00020\"J&\u0010;\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010<\u001a\u0002092\u0006\u0010=\u001a\u00020\u001cR\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u0018\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006>"}, d2 = {"Lcom/sdd/marketplace/feature/product/viewmodel/ProductViewModel;", "Landroidx/lifecycle/ViewModel;", "productRepository", "Lcom/sdd/marketplace/domain/repository/ProductRepository;", "favoriteRepository", "Lcom/sdd/marketplace/domain/repository/FavoriteRepository;", "reviewRepository", "Lcom/sdd/marketplace/domain/repository/ReviewRepository;", "userRepository", "Lcom/sdd/marketplace/domain/repository/UserRepository;", "chatRepository", "Lcom/sdd/marketplace/domain/repository/ChatRepository;", "blockRepository", "Lcom/sdd/marketplace/domain/repository/BlockRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/sdd/marketplace/domain/repository/ProductRepository;Lcom/sdd/marketplace/domain/repository/FavoriteRepository;Lcom/sdd/marketplace/domain/repository/ReviewRepository;Lcom/sdd/marketplace/domain/repository/UserRepository;Lcom/sdd/marketplace/domain/repository/ChatRepository;Lcom/sdd/marketplace/domain/repository/BlockRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/sdd/marketplace/feature/product/viewmodel/ProductDetailEvent;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/sdd/marketplace/feature/product/viewmodel/ProductDetailUiState;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "productId", "", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "buyNow", "Lkotlinx/coroutines/Job;", "clearError", "", "followSeller", "loadProduct", "loadReviews", "loadSellerInfo", "sellerId", "markHelpful", "reviewId", "currentlyHelpful", "", "messageSeller", "replyToReview", "content", "reportListing", "category", "Lcom/sdd/marketplace/domain/model/ReportCategory;", "description", "selectColor", "color", "selectImage", "index", "", "toggleFavorite", "writeReview", "rating", "comment", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ProductViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.ProductRepository productRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.FavoriteRepository favoriteRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.ReviewRepository reviewRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.UserRepository userRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.ChatRepository chatRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.BlockRepository blockRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String productId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailEvent> events = null;
    
    @javax.inject.Inject()
    public ProductViewModel(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.ProductRepository productRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.FavoriteRepository favoriteRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.ReviewRepository reviewRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.UserRepository userRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.ChatRepository chatRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.BlockRepository blockRepository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.product.viewmodel.ProductDetailEvent> getEvents() {
        return null;
    }
    
    private final kotlinx.coroutines.Job loadProduct() {
        return null;
    }
    
    private final kotlinx.coroutines.Job loadSellerInfo(java.lang.String sellerId) {
        return null;
    }
    
    private final kotlinx.coroutines.Job loadReviews() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job toggleFavorite() {
        return null;
    }
    
    public final void selectImage(int index) {
    }
    
    public final void selectColor(@org.jetbrains.annotations.NotNull()
    java.lang.String color) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job messageSeller() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job followSeller() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job writeReview(@org.jetbrains.annotations.NotNull()
    java.lang.String productId, @org.jetbrains.annotations.NotNull()
    java.lang.String sellerId, int rating, @org.jetbrains.annotations.NotNull()
    java.lang.String comment) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job markHelpful(@org.jetbrains.annotations.NotNull()
    java.lang.String reviewId, boolean currentlyHelpful) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job replyToReview(@org.jetbrains.annotations.NotNull()
    java.lang.String reviewId, @org.jetbrains.annotations.NotNull()
    java.lang.String content) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job buyNow() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job reportListing(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.ReportCategory category, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
        return null;
    }
    
    public final void clearError() {
    }
}