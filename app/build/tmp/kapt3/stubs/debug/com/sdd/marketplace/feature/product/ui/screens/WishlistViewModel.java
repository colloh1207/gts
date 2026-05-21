package com.sdd.marketplace.feature.product.ui.screens;

import androidx.compose.foundation.layout.*;
import androidx.compose.foundation.lazy.grid.*;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.text.font.FontWeight;
import androidx.lifecycle.ViewModel;
import androidx.navigation.NavController;
import com.sdd.marketplace.core.navigation.Screen;
import com.sdd.marketplace.core.ui.components.*;
import com.sdd.marketplace.domain.model.Product;
import com.sdd.marketplace.domain.repository.FavoriteRepository;
import dagger.hilt.android.lifecycle.HiltViewModel;
import kotlinx.coroutines.flow.*;
import javax.inject.Inject;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000f"}, d2 = {"Lcom/sdd/marketplace/feature/product/ui/screens/WishlistViewModel;", "Landroidx/lifecycle/ViewModel;", "favoriteRepository", "Lcom/sdd/marketplace/domain/repository/FavoriteRepository;", "(Lcom/sdd/marketplace/domain/repository/FavoriteRepository;)V", "favorites", "Lkotlinx/coroutines/flow/StateFlow;", "", "Lcom/sdd/marketplace/domain/model/Product;", "getFavorites", "()Lkotlinx/coroutines/flow/StateFlow;", "removeFavorite", "Lkotlinx/coroutines/Job;", "productId", "", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel()
public final class WishlistViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.sdd.marketplace.domain.repository.FavoriteRepository favoriteRepository = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.StateFlow<java.util.List<com.sdd.marketplace.domain.model.Product>> favorites = null;
    
    @javax.inject.Inject()
    public WishlistViewModel(@org.jetbrains.annotations.NotNull()
    com.sdd.marketplace.domain.repository.FavoriteRepository favoriteRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.StateFlow<java.util.List<com.sdd.marketplace.domain.model.Product>> getFavorites() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.Job removeFavorite(@org.jetbrains.annotations.NotNull()
    java.lang.String productId) {
        return null;
    }
}