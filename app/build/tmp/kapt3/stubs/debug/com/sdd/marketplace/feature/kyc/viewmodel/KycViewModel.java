package com.sdd.marketplace.feature.kyc.viewmodel;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.KycRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\u000e\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001e\u001a\u00020\u001fJ\u000e\u0010 \u001a\u00020\u00142\u0006\u0010!\u001a\u00020\"R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006#"}, d2 = {"Lcom/sdd/marketplace/feature/kyc/viewmodel/KycViewModel;", "Landroidx/lifecycle/ViewModel;", "kycRepository", "Lcom/sdd/marketplace/domain/repository/KycRepository;", "(Lcom/sdd/marketplace/domain/repository/KycRepository;)V", "_events", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/sdd/marketplace/feature/kyc/viewmodel/KycEvent;", "_uiState", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/sdd/marketplace/feature/kyc/viewmodel/KycUiState;", "events", "Lkotlinx/coroutines/flow/SharedFlow;", "getEvents", "()Lkotlinx/coroutines/flow/SharedFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "nextStep", "", "prevStep", "selectDocType", "type", "Lcom/sdd/marketplace/domain/model/KycDocumentType;", "setBackImage", "uri", "Landroid/net/Uri;", "setFrontImage", "setSelfieImage", "submitKyc", "Lkotlinx/coroutines/Job;", "updatePersonalInfo", "info", "Lcom/sdd/marketplace/domain/model/KycPersonalInfo;", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class KycViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.KycRepository kycRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableStateFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycUiState> _uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycUiState> uiState = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.MutableSharedFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycEvent> _events = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycEvent> events = null;
    
    @javax.inject.Inject()
    public KycViewModel(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.KycRepository kycRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycUiState> getUiState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.SharedFlow<com.sdd.marketplace.feature.kyc.viewmodel.KycEvent> getEvents() {
        return null;
    }
    
    public final void updatePersonalInfo(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycPersonalInfo info) {
    }
    
    public final void selectDocType(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycDocumentType type) {
    }
    
    public final void setFrontImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void setBackImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void setSelfieImage(@org.jetbrains.annotations.NotNull()
    android.net.Uri uri) {
    }
    
    public final void nextStep() {
    }
    
    public final void prevStep() {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job submitKyc() {
        return null;
    }
}