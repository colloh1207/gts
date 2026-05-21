package com.sdd.marketplace.feature.kyc.ui;

import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.*;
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
import androidx.navigation.NavController;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.feature.kyc.viewmodel.KycEvent;
import com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000H\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007H\u0007\u001a4\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0007\u001a\u0010\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007\u001a \u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a\u001a\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u000b\u001a\u00020\fH\u0007\u001a\u0018\u0010\u0019\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007\u001a&\u0010\u001a\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0007\u00a8\u0006\u001c"}, d2 = {"DocumentUploadBox", "", "label", "", "uri", "Landroid/net/Uri;", "onUpload", "Lkotlin/Function0;", "DocumentUploadStep", "uiState", "Lcom/sdd/marketplace/feature/kyc/viewmodel/KycUiState;", "viewModel", "Lcom/sdd/marketplace/feature/kyc/viewmodel/KycViewModel;", "frontLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "backLauncher", "KycStatusCard", "submission", "Lcom/sdd/marketplace/domain/model/KycSubmission;", "KycStepContent", "step", "", "KycVerificationScreen", "navController", "Landroidx/navigation/NavController;", "PersonalInfoStep", "SelfieStep", "selfieLauncher", "app_debug"})
public final class KycVerificationScreenKt {
    
    @kotlin.OptIn(markerClass = {androidx.compose.material3.ExperimentalMaterial3Api.class})
    @androidx.compose.runtime.Composable()
    public static final void KycVerificationScreen(@org.jetbrains.annotations.NotNull()
    androidx.navigation.NavController navController, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void KycStatusCard(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycSubmission submission) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void KycStepContent(int step, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycUiState uiState, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void PersonalInfoStep(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycUiState uiState, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel viewModel) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DocumentUploadStep(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycUiState uiState, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.activity.result.ActivityResultLauncher<java.lang.String> frontLauncher, @org.jetbrains.annotations.NotNull()
    androidx.activity.result.ActivityResultLauncher<java.lang.String> backLauncher) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void DocumentUploadBox(@org.jetbrains.annotations.NotNull()
    java.lang.String label, @org.jetbrains.annotations.Nullable()
    android.net.Uri uri, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onUpload) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void SelfieStep(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycUiState uiState, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.feature.kyc.viewmodel.KycViewModel viewModel, @org.jetbrains.annotations.NotNull()
    androidx.activity.result.ActivityResultLauncher<java.lang.String> selfieLauncher) {
    }
}