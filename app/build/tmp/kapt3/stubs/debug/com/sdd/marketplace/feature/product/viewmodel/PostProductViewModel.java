package com.sdd.marketplace.feature.product.viewmodel;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.Product;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.ProductRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import dagger.hilt.android.qualifiers.ApplicationContext;
import kotlinx.coroutines.flow.*;
import java.io.File;
import java.io.FileOutputStream;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0018J\u000e\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\"\u001a\u00020#J\u0006\u0010$\u001a\u00020\u0018J\u000e\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u001dJ\u0006\u0010\'\u001a\u00020\u0018J\u0006\u0010(\u001a\u00020\u0018J\u000e\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u001dJ\u000e\u0010+\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u001dJ\u000e\u0010-\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u001dJ\u000e\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u001dJ\u000e\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u00020\u001dJ+\u00103\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u001d2\n\b\u0002\u00105\u001a\u0004\u0018\u0001062\n\b\u0002\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0002\u00108J\u000e\u00109\u001a\u00020\u00182\u0006\u0010:\u001a\u00020\u001dJ\u000e\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020\u001dJ\u000e\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020\u001dJ\u0012\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006D"}, d2 = {"Lcom/sdd/marketplace/feature/product/viewmodel/PostProductViewModel;", "Landroidx/lifecycle/ViewModel;", "productRepository", "Lcom/sdd/marketplace/domain/repository/ProductRepository;", "authRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "context", "Landroid/content/Context;", "(Lcom/sdd/marketplace/domain/repository/ProductRepository;Lcom/sdd/marketplace/domain/repository/AuthRepository;Landroid/content/Context;)V", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/sdd/marketplace/feature/product/viewmodel/PostProductEvent;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/sdd/marketplace/feature/product/viewmodel/PostProductUiState;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "addImage", "", "uri", "Landroid/net/Uri;", "addTag", "tag", "", "nextStep", "prevStep", "removeImage", "removeTag", "submitProduct", "Lkotlinx/coroutines/Job;", "toggleBoosted", "toggleDeliveryOption", "option", "toggleNegotiable", "toggleNew", "updateBrand", "brand", "updateCategory", "cat", "updateCondition", "cond", "updateDescription", "desc", "updateDiscountPrice", "p", "updateLocation", "loc", "lat", "", "lng", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/Double;)V", "updatePrice", "price", "updateReturnPolicy", "policy", "updateStock", "qty", "", "updateTitle", "title", "uriToFile", "Ljava/io/File;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class PostProductViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.ProductRepository productRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final android.content.Context context = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductEvent> events = null;
    
    @javax.inject.Inject()
    public PostProductViewModel(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.ProductRepository productRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.AuthRepository authRepository, @dagger.hilt.android.qualifiers.ApplicationContext()
    @org.jetbrains.annotations.NotNull()
    android.content.Context context) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.product.viewmodel.PostProductEvent> getEvents() {
        return null;
    }
    
    public final void updateTitle(@org.jetbrains.annotations.NotNull()
    java.lang.String title) {
    }
    
    public final void updateDescription(@org.jetbrains.annotations.NotNull()
    java.lang.String desc) {
    }
    
    public final void updateCategory(@org.jetbrains.annotations.NotNull()
    java.lang.String cat) {
    }
    
    public final void updateBrand(@org.jetbrains.annotations.NotNull()
    java.lang.String brand) {
    }
    
    public final void updateCondition(@org.jetbrains.annotations.NotNull()
    java.lang.String cond) {
    }
    
    public final void updatePrice(@org.jetbrains.annotations.NotNull()
    java.lang.String price) {
    }
    
    public final void updateDiscountPrice(@org.jetbrains.annotations.NotNull()
    java.lang.String p) {
    }
    
    public final void updateStock(int qty) {
    }
    
    public final void updateLocation(@org.jetbrains.annotations.NotNull()
    java.lang.String loc, @org.jetbrains.annotations.Nullable()
    java.lang.Double lat, @org.jetbrains.annotations.Nullable()
    java.lang.Double lng) {
    }
    
    public final void updateReturnPolicy(@org.jetbrains.annotations.NotNull()
    java.lang.String policy) {
    }
    
    public final void toggleNegotiable() {
    }
    
    public final void toggleNew() {
    }
    
    public final void toggleBoosted() {
    }
    
    public final void addImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void removeImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void addTag(@org.jetbrains.annotations.NotNull()
    java.lang.String tag) {
    }
    
    public final void removeTag(@org.jetbrains.annotations.NotNull()
    java.lang.String tag) {
    }
    
    public final void toggleDeliveryOption(@org.jetbrains.annotations.NotNull()
    java.lang.String option) {
    }
    
    public final void nextStep() {
    }
    
    public final void prevStep() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job submitProduct() {
        return null;
    }
    
    private final java.io.File uriToFile(android.net.Uri uri) {
        return null;
    }
}