package com.sdd.marketplace.feature.chat.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.*;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.FlowPreview;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0011J\b\u0010\u001b\u001a\u00020\u0019H\u0002J\b\u0010\u001c\u001a\u00020\u0019H\u0002J\b\u0010\u001d\u001a\u00020\u0019H\u0002J\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0011J\u001e\u0010#\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0011J\u0006\u0010\'\u001a\u00020\u0019J\u001e\u0010(\u001a\u00020\u00192\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0011J\u0006\u0010-\u001a\u00020\u0019R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0015\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006."}, d2 = {"Lcom/sdd/marketplace/feature/chat/viewmodel/ChatDetailViewModel;", "Landroidx/lifecycle/ViewModel;", "chatRepository", "Lcom/sdd/marketplace/domain/repository/ChatRepository;", "authRepository", "Lcom/sdd/marketplace/domain/repository/AuthRepository;", "blockRepository", "Lcom/sdd/marketplace/domain/repository/BlockRepository;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "(Lcom/sdd/marketplace/domain/repository/ChatRepository;Lcom/sdd/marketplace/domain/repository/AuthRepository;Lcom/sdd/marketplace/domain/repository/BlockRepository;Landroidx/lifecycle/SavedStateHandle;)V", "_typingDebounce", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "_uiState", "Lcom/sdd/marketplace/feature/chat/viewmodel/ChatUiState;", "chatId", "", "getChatId", "()Ljava/lang/String;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "blockUser", "Lkotlinx/coroutines/Job;", "userId", "loadChat", "loadMessages", "markRead", "observeTyping", "observeTypingDebounce", "onMessageTextChanged", "", "text", "reportUser", "category", "Lcom/sdd/marketplace/domain/model/ReportCategory;", "description", "sendImage", "sendLocation", "lat", "", "lng", "address", "sendMessage", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class ChatDetailViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.ChatRepository chatRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.AuthRepository authRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.BlockRepository blockRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String chatId = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.sdd.marketplace.feature.chat.viewmodel.ChatUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.chat.viewmodel.ChatUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<java.lang.Boolean> _typingDebounce = null;
    
    @javax.inject.Inject()
    public ChatDetailViewModel(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.ChatRepository chatRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.AuthRepository authRepository, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.BlockRepository blockRepository, @org.jetbrains.annotations.NotNull()
    androidx.lifecycle.SavedStateHandle savedStateHandle) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getChatId() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.chat.viewmodel.ChatUiState> getUiState() {
        return null;
    }
    
    private final kotlinx.coroutines.Job loadChat() {
        return null;
    }
    
    private final kotlinx.coroutines.Job loadMessages() {
        return null;
    }
    
    private final kotlinx.coroutines.Job observeTyping() {
        return null;
    }
    
    @kotlin.OptIn(markerClass = {kotlinx.coroutines.FlowPreview.class})
    private final kotlinx.coroutines.Job observeTypingDebounce() {
        return null;
    }
    
    private final kotlinx.coroutines.Job markRead() {
        return null;
    }
    
    public final void onMessageTextChanged(@org.jetbrains.annotations.NotNull()
    java.lang.String text) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job sendMessage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job sendLocation(double lat, double lng, @org.jetbrains.annotations.NotNull()
    java.lang.String address) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job sendImage() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job blockUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job reportUser(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.ReportCategory category, @org.jetbrains.annotations.NotNull()
    java.lang.String description) {
        return null;
    }
}