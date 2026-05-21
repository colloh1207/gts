package com.sdd.marketplace.feature.notifications.ui;

import androidx.compose.foundation.layout.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material.icons.outlined.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.lifecycle.ViewModel;
import androidx.navigation.NavController;
import com.sdd.marketplace.domain.model.Notification;
import com.sdd.marketplace.domain.model.NotificationType;
import com.sdd.marketplace.domain.repository.NotificationRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007\u001a\u001a\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007\u00a8\u0006\u000b"}, d2 = {"NotificationItem", "", "notification", "Lcom/sdd/marketplace/domain/model/Notification;", "onClick", "Lkotlin/Function0;", "NotificationsScreen", "navController", "Landroidx/navigation/NavController;", "viewModel", "Lcom/sdd/marketplace/feature/notifications/ui/NotificationsViewModel;", "app_debug"})
public final class NotificationsScreenKt {
    
    @androidx.compose.runtime.Composable()
    public static final void NotificationsScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.notifications.ui.NotificationsViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void NotificationItem(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.Notification notification, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onClick) {
    }
}