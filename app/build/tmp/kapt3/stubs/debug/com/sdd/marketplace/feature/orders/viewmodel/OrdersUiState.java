package com.sdd.marketplace.feature.orders.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.OrderRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0002\u0010\u0013J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0004H\u00c6\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\t0\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u000bH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010)\u001a\u00020\u000fH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003Jy\u0010,\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00c6\u0001J\u0013\u0010-\u001a\u00020\u000b2\b\u0010.\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010/\u001a\u00020\u000fH\u00d6\u0001J\t\u00100\u001a\u00020\rH\u00d6\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"\u00a8\u00061"}, d2 = {"Lcom/sdd/marketplace/feature/orders/viewmodel/OrdersUiState;", "", "orders", "", "Lcom/sdd/marketplace/domain/model/Order;", "selectedOrder", "tracking", "Lcom/sdd/marketplace/domain/model/OrderTracking;", "paymentMethods", "Lcom/sdd/marketplace/domain/model/PaymentMethod;", "isLoading", "", "error", "", "selectedTab", "", "checkoutUrl", "paymentStatus", "Lcom/sdd/marketplace/domain/model/PaymentStatus;", "(Ljava/util/List;Lcom/sdd/marketplace/domain/model/Order;Lcom/sdd/marketplace/domain/model/OrderTracking;Ljava/util/List;ZLjava/lang/String;ILjava/lang/String;Lcom/sdd/marketplace/domain/model/PaymentStatus;)V", "getCheckoutUrl", "()Ljava/lang/String;", "getError", "()Z", "getOrders", "()Ljava/util/List;", "getPaymentMethods", "getPaymentStatus", "()Lcom/sdd/marketplace/domain/model/PaymentStatus;", "getSelectedOrder", "()Lcom/sdd/marketplace/domain/model/Order;", "getSelectedTab", "()I", "getTracking", "()Lcom/sdd/marketplace/domain/model/OrderTracking;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class OrdersUiState {
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.sdd.marketplace.domain.model.Order> orders = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.Order selectedOrder = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.OrderTracking tracking = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.sdd.marketplace.domain.model.PaymentMethod> paymentMethods = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final int selectedTab = 0;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String checkoutUrl = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.PaymentStatus paymentStatus = null;
    
    public OrdersUiState(@org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Order> orders, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.Order selectedOrder, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.OrderTracking tracking, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.PaymentMethod> paymentMethods, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int selectedTab, @org.jetbrains.annotations.Nullable()
    java.lang.String checkoutUrl, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.PaymentStatus paymentStatus) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Order> getOrders() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.Order getSelectedOrder() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.OrderTracking getTracking() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.PaymentMethod> getPaymentMethods() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final int getSelectedTab() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getCheckoutUrl() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.PaymentStatus getPaymentStatus() {
        return null;
    }
    
    public OrdersUiState() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.Order> component1() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.Order component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.OrderTracking component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.util.List<com.sdd.marketplace.domain.model.PaymentMethod> component4() {
        return null;
    }
    
    public final boolean component5() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component6() {
        return null;
    }
    
    public final int component7() {
        return 0;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.PaymentStatus component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.feature.orders.viewmodel.OrdersUiState copy(@org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.Order> orders, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.Order selectedOrder, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.OrderTracking tracking, @org.jetbrains.annotations.NotNull()
    java.util.List<com.sdd.marketplace.domain.model.PaymentMethod> paymentMethods, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int selectedTab, @org.jetbrains.annotations.Nullable()
    java.lang.String checkoutUrl, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.PaymentStatus paymentStatus) {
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