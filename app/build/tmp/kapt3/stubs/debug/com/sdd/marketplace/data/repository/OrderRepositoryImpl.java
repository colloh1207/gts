package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.remote.dto.*;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.OrderRepository;
import io.github.jan.supabase.functions.Functions;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.auth.Auth;
import kotlinx.coroutines.flow.*;
import kotlinx.serialization.json.*;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ,\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J,\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u0019\u0010\u001aJD\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b%\u0010&J\u001c\u0010\'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0)0(2\u0006\u0010*\u001a\u00020$H\u0016J\u0014\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0)0(H\u0016J$\u0010,\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b-\u0010\u001aJ$\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b0\u0010\u001aJ,\u00101\u001a\b\u0012\u0004\u0012\u00020\u000f0\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b2\u00103J$\u00104\u001a\b\u0012\u0004\u0012\u0002050\n2\u0006\u0010\u0014\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b6\u0010\u001aJ$\u00107\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00108\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b9\u0010\u001aJ,\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b;\u0010\u0017J$\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00130\n2\u0006\u00108\u001a\u00020\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b=\u0010\u001aJ>\u0010>\u001a\b\u0012\u0004\u0012\u00020\u001c0\n2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010?\u001a\u00020\u000f2\u0006\u0010@\u001a\u00020\u000f2\b\u0010A\u001a\u0004\u0018\u00010\u000fH\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bB\u0010CJ\f\u0010D\u001a\u00020\u001c*\u00020EH\u0002J\f\u0010D\u001a\u00020\u000b*\u00020FH\u0002J\f\u0010D\u001a\u00020!*\u00020GH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006H"}, d2 = {"Lcom/sdd/marketplace/data/repository/OrderRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/OrderRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "auth", "Lio/github/jan/supabase/auth/Auth;", "functions", "Lio/github/jan/supabase/functions/Functions;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/auth/Auth;Lio/github/jan/supabase/functions/Functions;)V", "addPaymentMethod", "Lkotlin/Result;", "Lcom/sdd/marketplace/domain/model/PaymentMethod;", "gateway", "Lcom/sdd/marketplace/domain/model/PaymentGateway;", "token", "", "addPaymentMethod-0E7RQCE", "(Lcom/sdd/marketplace/domain/model/PaymentGateway;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelOrder", "", "orderId", "reason", "cancelOrder-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "confirmDelivery", "confirmDelivery-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOrder", "Lcom/sdd/marketplace/domain/model/Order;", "productId", "quantity", "", "shippingAddress", "Lcom/sdd/marketplace/domain/model/ShippingAddress;", "paymentMethodId", "buyerTermsAccepted", "", "createOrder-hUnOzRk", "(Ljava/lang/String;ILcom/sdd/marketplace/domain/model/ShippingAddress;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMyOrders", "Lkotlinx/coroutines/flow/Flow;", "", "asBuyer", "getMyPaymentMethods", "getOrder", "getOrder-gIAlu-s", "getOrderTracking", "Lcom/sdd/marketplace/domain/model/OrderTracking;", "getOrderTracking-gIAlu-s", "initiatePayment", "initiatePayment-0E7RQCE", "(Ljava/lang/String;Lcom/sdd/marketplace/domain/model/PaymentGateway;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "pollPaymentStatus", "Lcom/sdd/marketplace/domain/model/PaymentStatus;", "pollPaymentStatus-gIAlu-s", "removePaymentMethod", "methodId", "removePaymentMethod-gIAlu-s", "requestRefund", "requestRefund-0E7RQCE", "setDefaultPaymentMethod", "setDefaultPaymentMethod-gIAlu-s", "verifyPayment", "gatewayOrderId", "gatewayPaymentId", "signature", "verifyPayment-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toDomain", "Lcom/sdd/marketplace/data/remote/dto/OrderDto;", "Lcom/sdd/marketplace/data/remote/dto/PaymentMethodDto;", "Lcom/sdd/marketplace/data/remote/dto/ShippingAddressDto;", "app_debug"})
public final class OrderRepositoryImpl implements com.sdd.marketplace.domain.repository.OrderRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.auth.Auth auth = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.functions.Functions functions = null;
    
    @javax.inject.Inject()
    public OrderRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.auth.Auth auth, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.functions.Functions functions) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Order>> getMyOrders(boolean asBuyer) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.PaymentMethod>> getMyPaymentMethods() {
        return null;
    }
    
    private final com.sdd.marketplace.domain.model.Order toDomain(com.sdd.marketplace.data.remote.dto.OrderDto $this$toDomain) {
        return null;
    }
    
    private final com.sdd.marketplace.domain.model.ShippingAddress toDomain(com.sdd.marketplace.data.remote.dto.ShippingAddressDto $this$toDomain) {
        return null;
    }
    
    private final com.sdd.marketplace.domain.model.PaymentMethod toDomain(com.sdd.marketplace.data.remote.dto.PaymentMethodDto $this$toDomain) {
        return null;
    }
}