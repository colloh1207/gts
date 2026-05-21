package com.sdd.marketplace.feature.product.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b%\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\r\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010\'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0013H\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\t\u0010*\u001a\u00020\rH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007H\u00c6\u0003J\t\u0010/\u001a\u00020\rH\u00c6\u0003J\t\u00100\u001a\u00020\rH\u00c6\u0003J\t\u00101\u001a\u00020\rH\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003J\u0097\u0001\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00072\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0015\u001a\u00020\rH\u00c6\u0001J\u0013\u00104\u001a\u00020\r2\b\u00105\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00106\u001a\u00020\u0013H\u00d6\u0001J\t\u00107\u001a\u00020\u0011H\u00d6\u0001R\u0011\u0010\u0015\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0018R\u0011\u0010\u000f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0018R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&\u00a8\u00068"}, d2 = {"Lcom/sdd/marketplace/feature/product/viewmodel/ProductDetailUiState;", "", "product", "Lcom/sdd/marketplace/domain/model/Product;", "seller", "Lcom/sdd/marketplace/domain/model/User;", "reviews", "", "Lcom/sdd/marketplace/domain/model/Review;", "reviewSummary", "Lcom/sdd/marketplace/domain/model/ReviewSummary;", "relatedProducts", "isFavorite", "", "isFollowingSeller", "isLoading", "error", "", "selectedImageIndex", "", "selectedColor", "canWriteReview", "(Lcom/sdd/marketplace/domain/model/Product;Lcom/sdd/marketplace/domain/model/User;Ljava/util/List;Lcom/sdd/marketplace/domain/model/ReviewSummary;Ljava/util/List;ZZZLjava/lang/String;ILjava/lang/String;Z)V", "getCanWriteReview", "()Z", "getError", "()Ljava/lang/String;", "getProduct", "()Lcom/sdd/marketplace/domain/model/Product;", "getRelatedProducts", "()Ljava/util/List;", "getReviewSummary", "()Lcom/sdd/marketplace/domain/model/ReviewSummary;", "getReviews", "getSelectedColor", "getSelectedImageIndex", "()I", "getSeller", "()Lcom/sdd/marketplace/domain/model/User;", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class ProductDetailUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.Product product = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.User seller = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.sdd.marketplace.domain.model.Review> reviews = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.ReviewSummary reviewSummary = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.sdd.marketplace.domain.model.Product> relatedProducts = null;
    private final boolean isFavorite = false;
    private final boolean isFollowingSeller = false;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final int selectedImageIndex = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String selectedColor = null;
    private final boolean canWriteReview = false;
    
    public ProductDetailUiState(@org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.Product product, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.User seller, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Review> reviews, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.ReviewSummary reviewSummary, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Product> relatedProducts, boolean isFavorite, boolean isFollowingSeller, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int selectedImageIndex, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedColor, boolean canWriteReview) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.Product getProduct() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.User getSeller() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Review> getReviews() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.ReviewSummary getReviewSummary() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Product> getRelatedProducts() {
        return null;
    }
    
    public final boolean isFavorite() {
        return false;
    }
    
    public final boolean isFollowingSeller() {
        return false;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final int getSelectedImageIndex() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getSelectedColor() {
        return null;
    }
    
    public final boolean getCanWriteReview() {
        return false;
    }
    
    public ProductDetailUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.Product component1() {
        return null;
    }
    
    public final int component10() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component11() {
        return null;
    }
    
    public final boolean component12() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.User component2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Review> component3() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.ReviewSummary component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Product> component5() {
        return null;
    }
    
    public final boolean component6() {
        return false;
    }
    
    public final boolean component7() {
        return false;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.feature.product.viewmodel.ProductDetailUiState copy(@org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.Product product, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.User seller, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Review> reviews, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.ReviewSummary reviewSummary, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Product> relatedProducts, boolean isFavorite, boolean isFollowingSeller, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int selectedImageIndex, @org.jetbrains.annotations.Nullable()
    java.lang.String selectedColor, boolean canWriteReview) {
        return null;
    }
    
    @java.lang.Override()
    public boolean equals(@org.jetbrains.annotations.Nullable()
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override()
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public java.lang.String toString() {
        return null;
    }
}