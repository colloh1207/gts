package com.sdd.marketplace.feature.chat.ui.screens;

import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.lazy.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material.icons.outlined.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.navigation.NavController;
import com.google.android.gms.maps.model.LatLng;
import com.google.maps.android.compose.*;
import com.sdd.marketplace.core.navigation.Screen;
import com.sdd.marketplace.core.ui.theme.*;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000@\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a&\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u001a\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001aN\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00052\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a\u0018\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007\u001a\u0018\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007\u001a\u0018\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007\u001a\u0018\u0010\u001b\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0007\u001a\b\u0010\u001c\u001a\u00020\u0001H\u0007\u00a8\u0006\u001d"}, d2 = {"AttachmentOption", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "", "onClick", "Lkotlin/Function0;", "ChatDetailScreen", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/sdd/marketplace/feature/chat/viewmodel/ChatDetailViewModel;", "ChatInputBar", "messageText", "onMessageChanged", "Lkotlin/Function1;", "onSend", "onAttach", "onLocation", "ImageMessageBubble", "message", "Lcom/sdd/marketplace/domain/model/Message;", "isMine", "", "LocationMessageBubble", "MessageBubble", "TextMessageBubble", "TypingIndicator", "app_debug"})
public final class ChatDetailScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void ChatDetailScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.chat.viewmodel.ChatDetailViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void AttachmentOption(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.vector.ImageVector icon, @org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void MessageBubble(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Message message, boolean isMine) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TextMessageBubble(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Message message, boolean isMine) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ImageMessageBubble(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Message message, boolean isMine) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void LocationMessageBubble(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Message message, boolean isMine) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void TypingIndicator() {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ChatInputBar(@org.jetbrains.annotations.NotNull()
    java.lang.String messageText, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onMessageChanged, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onSend, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onAttach, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onLocation) {
    }
}