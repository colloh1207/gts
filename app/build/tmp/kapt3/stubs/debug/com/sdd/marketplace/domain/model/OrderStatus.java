package com.sdd.marketplace.domain.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014\u00a8\u0006\u0015"}, d2 = {"Lcom/sdd/marketplace/domain/model/OrderStatus;", "", "label", "", "color", "", "(Ljava/lang/String;ILjava/lang/String;J)V", "getColor", "()J", "getLabel", "()Ljava/lang/String;", "PENDING", "CONFIRMED", "PROCESSING", "SHIPPED", "OUT_FOR_DELIVERY", "DELIVERED", "CANCELLED", "REFUND_REQUESTED", "REFUNDED", "DISPUTED", "app_debug"})
public enum OrderStatus {
    /*public static final*/ PENDING /* = new PENDING(null, 0L) */,
    /*public static final*/ CONFIRMED /* = new CONFIRMED(null, 0L) */,
    /*public static final*/ PROCESSING /* = new PROCESSING(null, 0L) */,
    /*public static final*/ SHIPPED /* = new SHIPPED(null, 0L) */,
    /*public static final*/ OUT_FOR_DELIVERY /* = new OUT_FOR_DELIVERY(null, 0L) */,
    /*public static final*/ DELIVERED /* = new DELIVERED(null, 0L) */,
    /*public static final*/ CANCELLED /* = new CANCELLED(null, 0L) */,
    /*public static final*/ REFUND_REQUESTED /* = new REFUND_REQUESTED(null, 0L) */,
    /*public static final*/ REFUNDED /* = new REFUNDED(null, 0L) */,
    /*public static final*/ DISPUTED /* = new DISPUTED(null, 0L) */;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String label = null;
    private final long color = 0L;
    
    OrderStatus(java.lang.String label, long color) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getLabel() {
        return null;
    }
    
    public final long getColor() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull()
    public static kotlin.enums.EnumEntries<com.sdd.marketplace.domain.model.OrderStatus> getEntries() {
        return null;
    }
}