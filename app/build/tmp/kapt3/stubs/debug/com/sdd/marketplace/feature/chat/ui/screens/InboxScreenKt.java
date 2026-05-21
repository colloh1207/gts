package com.sdd.marketplace.feature.chat.ui.screens;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material.icons.outlined.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.navigation.NavController;
import com.sdd.marketplace.core.navigation.Screen;
import com.sdd.marketplace.core.ui.components.*;
import com.sdd.marketplace.core.ui.theme.*;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a:\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\u001a\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a8\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u00a8\u0006\u0013"}, d2 = {"ChatListItem", "", "chat", "Lcom/sdd/marketplace/domain/model/Chat;", "onClick", "Lkotlin/Function0;", "onBlock", "onReport", "InboxScreen", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/sdd/marketplace/feature/chat/viewmodel/InboxViewModel;", "ReportUserDialog", "userId", "", "Lkotlin/Function2;", "Lcom/sdd/marketplace/domain/model/ReportCategory;", "onDismiss", "app_debug"})
public final class InboxScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void InboxScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.chat.viewmodel.InboxViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ChatListItem(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Chat chat, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onBlock, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onReport) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void ReportUserDialog(@org.jetbrains.annotations.NotNull()
    java.lang.String userId, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super com.sdd.marketplace.domain.model.ReportCategory, ? super java.lang.String, kotlin.Unit> onReport, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onDismiss) {
    }
}