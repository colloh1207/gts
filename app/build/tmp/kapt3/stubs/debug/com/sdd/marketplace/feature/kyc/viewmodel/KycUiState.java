package com.sdd.marketplace.feature.kyc.viewmodel;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.sdd.marketplace.domain.model.*;
import com.sdd.marketplace.domain.repository.KycRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010%\u001a\u00020\tH\u00c6\u0003J\t\u0010&\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\'\u001a\u00020\rH\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003Jm\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010,\u001a\u00020\u00052\b\u0010-\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010.\u001a\u00020\tH\u00d6\u0001J\t\u0010/\u001a\u00020\u0007H\u00d6\u0001R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0014R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!\u00a8\u00060"}, d2 = {"Lcom/sdd/marketplace/feature/kyc/viewmodel/KycUiState;", "", "submission", "Lcom/sdd/marketplace/domain/model/KycSubmission;", "isLoading", "", "error", "", "step", "", "personalInfo", "Lcom/sdd/marketplace/domain/model/KycPersonalInfo;", "selectedDocType", "Lcom/sdd/marketplace/domain/model/KycDocumentType;", "frontImageUri", "Landroid/net/Uri;", "backImageUri", "selfieUri", "(Lcom/sdd/marketplace/domain/model/KycSubmission;ZLjava/lang/String;ILcom/sdd/marketplace/domain/model/KycPersonalInfo;Lcom/sdd/marketplace/domain/model/KycDocumentType;Landroid/net/Uri;Landroid/net/Uri;Landroid/net/Uri;)V", "getBackImageUri", "()Landroid/net/Uri;", "getError", "()Ljava/lang/String;", "getFrontImageUri", "()Z", "getPersonalInfo", "()Lcom/sdd/marketplace/domain/model/KycPersonalInfo;", "getSelectedDocType", "()Lcom/sdd/marketplace/domain/model/KycDocumentType;", "getSelfieUri", "getStep", "()I", "getSubmission", "()Lcom/sdd/marketplace/domain/model/KycSubmission;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_debug"})
public final class KycUiState {
    @org.jetbrains.annotations.Nullable()
    private final com.sdd.marketplace.domain.model.KycSubmission submission = null;
    private final boolean isLoading = false;
    @org.jetbrains.annotations.Nullable()
    private final java.lang.String error = null;
    private final int step = 0;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.model.KycPersonalInfo personalInfo = null;
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.model.KycDocumentType selectedDocType = null;
    @org.jetbrains.annotations.Nullable()
    private final android.net.Uri frontImageUri = null;
    @org.jetbrains.annotations.Nullable()
    private final android.net.Uri backImageUri = null;
    @org.jetbrains.annotations.Nullable()
    private final android.net.Uri selfieUri = null;
    
    public KycUiState(@org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.KycSubmission submission, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int step, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycPersonalInfo personalInfo, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycDocumentType selectedDocType, @org.jetbrains.annotations.Nullable()
    android.net.Uri frontImageUri, @org.jetbrains.annotations.Nullable()
    android.net.Uri backImageUri, @org.jetbrains.annotations.Nullable()
    android.net.Uri selfieUri) {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.KycSubmission getSubmission() {
        return null;
    }
    
    public final boolean isLoading() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String getError() {
        return null;
    }
    
    public final int getStep() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.domain.model.KycPersonalInfo getPersonalInfo() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.domain.model.KycDocumentType getSelectedDocType() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri getFrontImageUri() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri getBackImageUri() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri getSelfieUri() {
        return null;
    }
    
    public KycUiState() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable()
    public final com.sdd.marketplace.domain.model.KycSubmission component1() {
        return null;
    }
    
    public final boolean component2() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String component3() {
        return null;
    }
    
    public final int component4() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.domain.model.KycPersonalInfo component5() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.domain.model.KycDocumentType component6() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri component7() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri component8() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final android.net.Uri component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.sdd.marketplace.feature.kyc.viewmodel.KycUiState copy(@org.jetbrains.annotations.Nullable()
    com.sdd.marketplace.domain.model.KycSubmission submission, boolean isLoading, @org.jetbrains.annotations.Nullable()
    java.lang.String error, int step, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycPersonalInfo personalInfo, @org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.model.KycDocumentType selectedDocType, @org.jetbrains.annotations.Nullable()
    android.net.Uri frontImageUri, @org.jetbrains.annotations.Nullable()
    android.net.Uri backImageUri, @org.jetbrains.annotations.Nullable()
    android.net.Uri selfieUri) {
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
}