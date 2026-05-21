package com.sdd.marketplace.data.remote.dto;

import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;

@kotlinx.serialization.Serializable()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\bX\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u0084\u00012\u00020\u0001:\u0004\u0083\u0001\u0084\u0001B\u00b1\u0002\b\u0011\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0001\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0001\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010 \u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010!\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\"\u001a\u0004\u0018\u00010#\u00a2\u0006\u0002\u0010$B\u008b\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0019\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001e\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010 \u001a\u00020\u0005\u0012\b\b\u0002\u0010!\u001a\u00020\u0005\u00a2\u0006\u0002\u0010%J\t\u0010^\u001a\u00020\u0005H\u00c6\u0003J\t\u0010_\u001a\u00020\u0010H\u00c6\u0003J\t\u0010`\u001a\u00020\u0005H\u00c6\u0003J\t\u0010a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010b\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010f\u001a\u0004\u0018\u00010\u0019H\u00c6\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010i\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010j\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010k\u001a\u00020\u001eH\u00c6\u0003J\u000b\u0010l\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010m\u001a\u00020\u0005H\u00c6\u0003J\t\u0010n\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010o\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010p\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010q\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\t\u0010r\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010s\u001a\u0004\u0018\u00010\rH\u00c6\u0003J\t\u0010t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010u\u001a\u00020\u0010H\u00c6\u0003J\u008f\u0002\u0010v\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010w\u001a\u00020\u001e2\b\u0010x\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010y\u001a\u00020\u0003H\u00d6\u0001J\t\u0010z\u001a\u00020\u0005H\u00d6\u0001J)\u0010{\u001a\u00020|2\u0006\u0010}\u001a\u00020\u00002\u0006\u0010~\u001a\u00020\u007f2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u00c1\u0001\u00a2\u0006\u0003\b\u0082\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b&\u0010\'\u001a\u0004\b(\u0010)R\u001c\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b*\u0010\'\u001a\u0004\b+\u0010,R\u001c\u0010\u001d\u001a\u00020\u001e8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b-\u0010\'\u001a\u0004\b.\u0010/R\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b0\u0010\'\u001a\u0004\b1\u0010,R\u001c\u0010 \u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b2\u0010\'\u001a\u0004\b3\u0010,R\u001c\u0010\u0012\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b4\u0010\'\u001a\u0004\b5\u0010,R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b6\u0010\'\u001a\u0004\b7\u0010,R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b8\u0010\'\u001a\u0004\b9\u0010,R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b:\u0010\'\u001a\u0004\b;\u0010,R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b<\u0010\'\u001a\u0004\b=\u0010,R\u001c\u0010\u0014\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b>\u0010\'\u001a\u0004\b?\u0010,R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b@\u0010\'\u001a\u0004\bA\u0010,R\u001e\u0010\f\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bB\u0010\'\u001a\u0004\bC\u0010DR\u001c\u0010\u000b\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bE\u0010\'\u001a\u0004\bF\u0010,R\u001c\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bG\u0010\'\u001a\u0004\bH\u0010IR\u001e\u0010\n\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bJ\u0010\'\u001a\u0004\bK\u0010)R\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bL\u0010\'\u001a\u0004\bM\u0010,R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bN\u0010\'\u001a\u0004\bO\u0010PR\u001c\u0010\u0013\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bQ\u0010\'\u001a\u0004\bR\u0010,R\u001c\u0010\u0011\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bS\u0010\'\u001a\u0004\bT\u0010UR\u001e\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bV\u0010\'\u001a\u0004\bW\u0010,R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bX\u0010\'\u001a\u0004\bY\u0010,R\u001c\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\bZ\u0010\'\u001a\u0004\b[\u0010UR\u001c\u0010!\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\\\u0010\'\u001a\u0004\b]\u0010,\u00a8\u0006\u0085\u0001"}, d2 = {"Lcom/sdd/marketplace/data/remote/dto/OrderDto;", "", "seen1", "", "id", "", "buyerId", "buyer", "Lcom/sdd/marketplace/data/remote/dto/UserDto;", "sellerId", "seller", "productId", "product", "Lcom/sdd/marketplace/data/remote/dto/ProductDto;", "quantity", "unitPrice", "", "totalAmount", "currency", "status", "paymentStatus", "paymentMethod", "paymentGateway", "paymentTransactionId", "shippingAddress", "Lcom/sdd/marketplace/data/remote/dto/ShippingAddressDto;", "trackingNumber", "trackingUrl", "notes", "buyerTermsAccepted", "", "buyerTermsAcceptedAt", "createdAt", "updatedAt", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/lang/String;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/UserDto;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/UserDto;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/ProductDto;IDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/ShippingAddressDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/UserDto;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/UserDto;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/ProductDto;IDDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/sdd/marketplace/data/remote/dto/ShippingAddressDto;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBuyer$annotations", "()V", "getBuyer", "()Lcom/sdd/marketplace/data/remote/dto/UserDto;", "getBuyerId$annotations", "getBuyerId", "()Ljava/lang/String;", "getBuyerTermsAccepted$annotations", "getBuyerTermsAccepted", "()Z", "getBuyerTermsAcceptedAt$annotations", "getBuyerTermsAcceptedAt", "getCreatedAt$annotations", "getCreatedAt", "getCurrency$annotations", "getCurrency", "getId$annotations", "getId", "getNotes$annotations", "getNotes", "getPaymentGateway$annotations", "getPaymentGateway", "getPaymentMethod$annotations", "getPaymentMethod", "getPaymentStatus$annotations", "getPaymentStatus", "getPaymentTransactionId$annotations", "getPaymentTransactionId", "getProduct$annotations", "getProduct", "()Lcom/sdd/marketplace/data/remote/dto/ProductDto;", "getProductId$annotations", "getProductId", "getQuantity$annotations", "getQuantity", "()I", "getSeller$annotations", "getSeller", "getSellerId$annotations", "getSellerId", "getShippingAddress$annotations", "getShippingAddress", "()Lcom/sdd/marketplace/data/remote/dto/ShippingAddressDto;", "getStatus$annotations", "getStatus", "getTotalAmount$annotations", "getTotalAmount", "()D", "getTrackingNumber$annotations", "getTrackingNumber", "getTrackingUrl$annotations", "getTrackingUrl", "getUnitPrice$annotations", "getUnitPrice", "getUpdatedAt$annotations", "getUpdatedAt", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$app_debug", "$serializer", "Companion", "app_debug"})
public final class OrderDto {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String id = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String buyerId = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.data.remote.dto.UserDto buyer = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String sellerId = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.data.remote.dto.UserDto seller = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String productId = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.data.remote.dto.ProductDto product = null;
    private final int quantity = 0;
    private final double unitPrice = 0.0;
    private final double totalAmount = 0.0;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String currency = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String status = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String paymentStatus = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String paymentMethod = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String paymentGateway = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String paymentTransactionId = null;
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.data.remote.dto.ShippingAddressDto shippingAddress = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String trackingNumber = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String trackingUrl = null;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String notes = null;
    private final boolean buyerTermsAccepted = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String buyerTermsAcceptedAt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String createdAt = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String updatedAt = null;
    @org.jetbrains.annotations.NotNull()
    public static final com.sdd.marketplace.data.remote.dto.OrderDto.Companion Companion = null;
    
    public OrderDto(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String buyerId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.UserDto buyer, @org.jetbrains.annotations.NotNull()
    java.lang.String sellerId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.UserDto seller, @org.jetbrains.annotations.NotNull()
    java.lang.String productId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.ProductDto product, int quantity, double unitPrice, double totalAmount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentMethod, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentGateway, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentTransactionId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.ShippingAddressDto shippingAddress, @org.jetbrains.annotations.Nullable()
    java.lang.String trackingNumber, @org.jetbrains.annotations.Nullable()
    java.lang.String trackingUrl, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, boolean buyerTermsAccepted, @org.jetbrains.annotations.Nullable()
    java.lang.String buyerTermsAcceptedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String createdAt, @org.jetbrains.annotations.NotNull()
    java.lang.String updatedAt) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getId() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "id")
    @java.lang.Deprecated()
    public static void getId$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getBuyerId() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "buyer_id")
    @java.lang.Deprecated()
    public static void getBuyerId$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.UserDto getBuyer() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "buyer")
    @java.lang.Deprecated()
    public static void getBuyer$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getSellerId() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "seller_id")
    @java.lang.Deprecated()
    public static void getSellerId$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.UserDto getSeller() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "seller")
    @java.lang.Deprecated()
    public static void getSeller$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getProductId() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "product_id")
    @java.lang.Deprecated()
    public static void getProductId$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.ProductDto getProduct() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "product")
    @java.lang.Deprecated()
    public static void getProduct$annotations() {
    }
    
    public final int getQuantity() {
        return 0;
    }
    
    @kotlinx.serialization.SerialName(value = "quantity")
    @java.lang.Deprecated()
    public static void getQuantity$annotations() {
    }
    
    public final double getUnitPrice() {
        return 0.0;
    }
    
    @kotlinx.serialization.SerialName(value = "unit_price")
    @java.lang.Deprecated()
    public static void getUnitPrice$annotations() {
    }
    
    public final double getTotalAmount() {
        return 0.0;
    }
    
    @kotlinx.serialization.SerialName(value = "total_amount")
    @java.lang.Deprecated()
    public static void getTotalAmount$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCurrency() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "currency")
    @java.lang.Deprecated()
    public static void getCurrency$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getStatus() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "status")
    @java.lang.Deprecated()
    public static void getStatus$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getPaymentStatus() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "payment_status")
    @java.lang.Deprecated()
    public static void getPaymentStatus$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPaymentMethod() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "payment_method")
    @java.lang.Deprecated()
    public static void getPaymentMethod$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPaymentGateway() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "payment_gateway")
    @java.lang.Deprecated()
    public static void getPaymentGateway$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getPaymentTransactionId() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "payment_transaction_id")
    @java.lang.Deprecated()
    public static void getPaymentTransactionId$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.ShippingAddressDto getShippingAddress() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "shipping_address")
    @java.lang.Deprecated()
    public static void getShippingAddress$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTrackingNumber() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "tracking_number")
    @java.lang.Deprecated()
    public static void getTrackingNumber$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getTrackingUrl() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "tracking_url")
    @java.lang.Deprecated()
    public static void getTrackingUrl$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getNotes() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "notes")
    @java.lang.Deprecated()
    public static void getNotes$annotations() {
    }
    
    public final boolean getBuyerTermsAccepted() {
        return false;
    }
    
    @kotlinx.serialization.SerialName(value = "buyer_terms_accepted")
    @java.lang.Deprecated()
    public static void getBuyerTermsAccepted$annotations() {
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getBuyerTermsAcceptedAt() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "buyer_terms_accepted_at")
    @java.lang.Deprecated()
    public static void getBuyerTermsAcceptedAt$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getCreatedAt() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "created_at")
    @java.lang.Deprecated()
    public static void getCreatedAt$annotations() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getUpdatedAt() {
        return null;
    }
    
    @kotlinx.serialization.SerialName(value = "updated_at")
    @java.lang.Deprecated()
    public static void getUpdatedAt$annotations() {
    }
    
    public OrderDto() {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component1() {
        return null;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component11() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component12() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component13() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component14() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component15() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component16() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.ShippingAddressDto component17() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component18() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component19() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component2() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component20() {
        return null;
    }
    
    public final boolean component21() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component22() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component23() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component24() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.UserDto component3() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component4() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.UserDto component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.data.remote.dto.ProductDto component7() {
        return null;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final double component9() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.data.remote.dto.OrderDto copy(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    java.lang.String buyerId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.UserDto buyer, @org.jetbrains.annotations.NotNull()
    java.lang.String sellerId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.UserDto seller, @org.jetbrains.annotations.NotNull()
    java.lang.String productId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.ProductDto product, int quantity, double unitPrice, double totalAmount, @org.jetbrains.annotations.NotNull()
    java.lang.String currency, @org.jetbrains.annotations.NotNull()
    java.lang.String status, @org.jetbrains.annotations.NotNull()
    java.lang.String paymentStatus, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentMethod, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentGateway, @org.jetbrains.annotations.Nullable()
    java.lang.String paymentTransactionId, @org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.data.remote.dto.ShippingAddressDto shippingAddress, @org.jetbrains.annotations.Nullable()
    java.lang.String trackingNumber, @org.jetbrains.annotations.Nullable()
    java.lang.String trackingUrl, @org.jetbrains.annotations.Nullable()
    java.lang.String notes, boolean buyerTermsAccepted, @org.jetbrains.annotations.Nullable()
    java.lang.String buyerTermsAcceptedAt, @org.jetbrains.annotations.NotNull()
    java.lang.String createdAt, @org.jetbrains.annotations.NotNull()
    java.lang.String updatedAt) {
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
    
    @kotlin.jvm.JvmStatic()
    public static final void write$Self$app_debug(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.remote.dto.OrderDto self, @org.jetbrains.annotations.NotNull()
    kotlinx.serialization.encoding.CompositeEncoder output, @org.jetbrains.annotations.NotNull()
    kotlinx.serialization.descriptors.SerialDescriptor serialDesc) {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\tH\u00d6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0011\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\u0019\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002H\u00d6\u0001R\u0014\u0010\u0004\u001a\u00020\u00058VX\u00d6\u0005\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0014"}, d2 = {"com/sdd/marketplace/data/remote/dto/OrderDto.$serializer", "Lkotlinx/serialization/internal/GeneratedSerializer;", "Lcom/sdd/marketplace/data/remote/dto/OrderDto;", "()V", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "childSerializers", "", "Lkotlinx/serialization/KSerializer;", "()[Lkotlinx/serialization/KSerializer;", "deserialize", "decoder", "Lkotlinx/serialization/encoding/Decoder;", "serialize", "", "encoder", "Lkotlinx/serialization/encoding/Encoder;", "value", "app_debug"})
    @java.lang.Deprecated()
    public static final class $serializer implements kotlinx.serialization.internal.GeneratedSerializer<com.sdd.marketplace.data.remote.dto.OrderDto> {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.data.remote.dto.OrderDto.$serializer INSTANCE = null;
        
        private $serializer() {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public kotlinx.serialization.KSerializer<?>[] childSerializers() {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public com.sdd.marketplace.data.remote.dto.OrderDto deserialize(@org.jetbrains.annotations.NotNull()
        kotlinx.serialization.encoding.Decoder decoder) {
            return null;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public kotlinx.serialization.descriptors.SerialDescriptor getDescriptor() {
            return null;
        }
        
        @java.lang.Override()
        public void serialize(@org.jetbrains.annotations.NotNull()
        kotlinx.serialization.encoding.Encoder encoder, @org.jetbrains.annotations.NotNull()
        com.sdd.marketplace.data.remote.dto.OrderDto value) {
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public kotlinx.serialization.KSerializer<?>[] typeParametersSerializers() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u00c6\u0001\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/data/remote/dto/OrderDto$Companion;", "", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/sdd/marketplace/data/remote/dto/OrderDto;", "app_debug"})
    public static final class Companion {
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final kotlinx.serialization.KSerializer<com.sdd.marketplace.data.remote.dto.OrderDto> serializer() {
            return null;
        }
    }
}