package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.BuildConfig;
import com.sdd.marketplace.data.local.dao.ChatDao;
import com.sdd.marketplace.data.local.dao.MessageDao;
import com.sdd.marketplace.data.local.entities.ChatEntity;
import com.sdd.marketplace.data.remote.dto.ChatDto;
import com.sdd.marketplace.data.remote.dto.MessageDto;
import com.sdd.marketplace.data.remote.dto.SendMessageRequest;
import com.sdd.marketplace.domain.model.Chat;
import com.sdd.marketplace.domain.model.Message;
import com.sdd.marketplace.domain.repository.AuthRepository;
import com.sdd.marketplace.domain.repository.ChatRepository;
import io.github.jan.supabase.postgrest.Postgrest;
import io.github.jan.supabase.postgrest.query.Order;
import io.github.jan.supabase.postgrest.query.filter.FilterOperator;
import io.github.jan.supabase.realtime.Realtime;
import io.github.jan.supabase.realtime.RealtimeChannel;
import io.github.jan.supabase.realtime.PostgresAction;
import io.github.jan.supabase.storage.Storage;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.*;
import timber.log.Timber;
import java.io.File;
import javax.inject.Inject;
import javax.inject.Singleton;

@javax.inject.Singleton()
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ$\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001f2\u0006\u0010!\u001a\u00020\u0012H\u0016J\u0014\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0#0\u001fH\u0016J\u001c\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0#0\u001f2\u0006\u0010!\u001a\u00020\u0012H\u0016J.\u0010&\u001a\b\u0012\u0004\u0012\u00020 0\u00192\u0006\u0010\'\u001a\u00020\u00122\b\u0010(\u001a\u0004\u0018\u00010\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b)\u0010*J\u000e\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u001fH\u0016J$\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010!\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b.\u0010\u001dJ\u0016\u0010/\u001a\b\u0012\u0004\u0012\u0002000\u001f2\u0006\u0010\u001b\u001a\u00020\u0012H\u0016J\u0018\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u001f2\u0006\u0010!\u001a\u00020\u0012H\u0016J,\u00102\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b4\u0010*J,\u00105\u001a\b\u0012\u0004\u0012\u00020%0\u00192\u0006\u0010!\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b7\u0010*J<\u00108\u001a\b\u0012\u0004\u0012\u00020%0\u00192\u0006\u0010!\u001a\u00020\u00122\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\b=\u0010>J4\u0010?\u001a\b\u0012\u0004\u0012\u00020%0\u00192\u0006\u0010!\u001a\u00020\u00122\u0006\u0010@\u001a\u00020\u00122\u0006\u0010A\u001a\u00020\u0012H\u0096@\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0004\bB\u0010CJ\u001e\u0010D\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u00122\u0006\u0010E\u001a\u000200H\u0096@\u00a2\u0006\u0002\u0010FJ\u0010\u0010G\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u0012H\u0002J\f\u0010H\u001a\u00020I*\u00020JH\u0002R\"\u0010\u000f\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00110\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0002\b!\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006K"}, d2 = {"Lcom/sdd/marketplace/data/repository/ChatRepositoryImpl;", "Lcom/sdd/marketplace/domain/repository/ChatRepository;", "postgrest", "Lio/github/jan/supabase/postgrest/Postgrest;", "realtime", "Lio/github/jan/supabase/realtime/Realtime;", "storage", "Lio/github/jan/supabase/storage/Storage;", "chatDao", "Lcom/sdd/marketplace/data/local/dao/ChatDao;", "messageDao", "Lcom/sdd/marketplace/data/local/dao/MessageDao;", "authRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "(Lio/github/jan/supabase/postgrest/Postgrest;Lio/github/jan/supabase/realtime/Realtime;Lio/github/jan/supabase/storage/Storage;Lcom/sdd/marketplace/data/local/dao/ChatDao;Lcom/sdd/marketplace/data/local/dao/MessageDao;Lcom/sdd/marketplace/domain/repository/AuthRepository;)V", "_typingStatus", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "", "activeChannels", "", "Lio/github/jan/supabase/realtime/RealtimeChannel;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "blockUser", "Lkotlin/Result;", "", "userId", "blockUser-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getChat", "Lkotlinx/coroutines/flow/Flow;", "Lcom/sdd/marketplace/domain/model/Chat;", "chatId", "getChats", "", "getMessages", "Lcom/sdd/marketplace/domain/model/Message;", "getOrCreateChat", "otherUserId", "productId", "getOrCreateChat-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUnreadCount", "", "markChatRead", "markChatRead-gIAlu-s", "observeOnlineStatus", "", "observeTypingStatus", "reportUser", "reason", "reportUser-0E7RQCE", "sendImageMessage", "imagePath", "sendImageMessage-0E7RQCE", "sendLocationMessage", "lat", "", "lng", "address", "sendLocationMessage-yxL6bBk", "(Ljava/lang/String;DDLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendMessage", "content", "type", "sendMessage-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendTypingIndicator", "isTyping", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "subscribeToMessages", "toChatEntity", "Lcom/sdd/marketplace/data/local/entities/ChatEntity;", "Lcom/sdd/marketplace/data/remote/dto/ChatDto;", "app_debug"})
public final class ChatRepositoryImpl implements com.sdd.marketplace.domain.repository.ChatRepository {
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.postgrest.Postgrest postgrest = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.realtime.Realtime realtime = null;
    @org.jetbrains.annotations.NotNull()
    private final io.github.jan.supabase.storage.Storage storage = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.data.local.dao.ChatDao chatDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.data.local.dao.MessageDao messageDao = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope scope = null;
    @org.jetbrains.annotations.NotNull()
    private final java.util.Map<java.lang.String, io.github.jan.supabase.realtime.RealtimeChannel> activeChannels = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.util.Map<java.lang.String, java.lang.String>> _typingStatus = null;
    
    @javax.inject.Inject()
    public ChatRepositoryImpl(@org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.postgrest.Postgrest postgrest, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.realtime.Realtime realtime, @org.jetbrains.annotations.NotNull()
    io.github.jan.supabase.storage.Storage storage, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.dao.ChatDao chatDao, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.data.local.dao.MessageDao messageDao, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.AuthRepository authRepository) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<com.sdd.marketplace.domain.model.Chat> getChat(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Chat>> getChats() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<com.sdd.marketplace.domain.model.Message>> getMessages(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Integer> getUnreadCount() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.String> observeTypingStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object sendTypingIndicator(@org.jetbrains.annotations.NotNull()
    java.lang.String chatId, boolean isTyping, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Boolean> observeOnlineStatus(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    private final void subscribeToMessages(java.lang.String chatId) {
    }
    
    private final com.sdd.marketplace.data.local.entities.ChatEntity toChatEntity(com.sdd.marketplace.data.remote.dto.ChatDto $this$toChatEntity) {
        return null;
    }
}