package com.sdd.marketplace.core.navigation;

import androidx.compose.animation.*;
import androidx.compose.material3.*;
import androidx.compose.runtime.*;
import androidx.compose.ui.Modifier;
import androidx.navigation.*;
import androidx.navigation.compose.*;
import com.sdd.marketplace.feature.auth.ui.screens.*;
import com.sdd.marketplace.feature.chat.ui.screens.*;
import com.sdd.marketplace.feature.orders.ui.*;
import com.sdd.marketplace.feature.product.ui.screens.*;
import com.sdd.marketplace.feature.settings.ui.screens.*;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\"\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&\'(B\u000f\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u0082\u0001\")*+,-./0123456789:;<=>?@ABCDEFGHIJ\u00a8\u0006K"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen;", "", "route", "", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "BuyerTerms", "ChangeEmail", "ChangeLanguage", "ChangePassword", "ChatDetail", "ConfirmLogout", "DeleteAccount", "EditProfile", "Followers", "ForgotPassword", "HelpSupport", "Home", "Inbox", "KycVerification", "Login", "Notifications", "OrderDetail", "Orders", "OtpVerify", "Payment", "PostProduct", "PrivacyPolicy", "ProductDetail", "Profile", "RateApp", "Register", "ReportBug", "Search", "SellerProfile", "SellerTerms", "Settings", "SwitchAccount", "TermsConditions", "Wishlist", "Lcom/sdd/marketplace/core/navigation/Screen$BuyerTerms;", "Lcom/sdd/marketplace/core/navigation/Screen$ChangeEmail;", "Lcom/sdd/marketplace/core/navigation/Screen$ChangeLanguage;", "Lcom/sdd/marketplace/core/navigation/Screen$ChangePassword;", "Lcom/sdd/marketplace/core/navigation/Screen$ChatDetail;", "Lcom/sdd/marketplace/core/navigation/Screen$ConfirmLogout;", "Lcom/sdd/marketplace/core/navigation/Screen$DeleteAccount;", "Lcom/sdd/marketplace/core/navigation/Screen$EditProfile;", "Lcom/sdd/marketplace/core/navigation/Screen$Followers;", "Lcom/sdd/marketplace/core/navigation/Screen$ForgotPassword;", "Lcom/sdd/marketplace/core/navigation/Screen$HelpSupport;", "Lcom/sdd/marketplace/core/navigation/Screen$Home;", "Lcom/sdd/marketplace/core/navigation/Screen$Inbox;", "Lcom/sdd/marketplace/core/navigation/Screen$KycVerification;", "Lcom/sdd/marketplace/core/navigation/Screen$Login;", "Lcom/sdd/marketplace/core/navigation/Screen$Notifications;", "Lcom/sdd/marketplace/core/navigation/Screen$OrderDetail;", "Lcom/sdd/marketplace/core/navigation/Screen$Orders;", "Lcom/sdd/marketplace/core/navigation/Screen$OtpVerify;", "Lcom/sdd/marketplace/core/navigation/Screen$Payment;", "Lcom/sdd/marketplace/core/navigation/Screen$PostProduct;", "Lcom/sdd/marketplace/core/navigation/Screen$PrivacyPolicy;", "Lcom/sdd/marketplace/core/navigation/Screen$ProductDetail;", "Lcom/sdd/marketplace/core/navigation/Screen$Profile;", "Lcom/sdd/marketplace/core/navigation/Screen$RateApp;", "Lcom/sdd/marketplace/core/navigation/Screen$Register;", "Lcom/sdd/marketplace/core/navigation/Screen$ReportBug;", "Lcom/sdd/marketplace/core/navigation/Screen$Search;", "Lcom/sdd/marketplace/core/navigation/Screen$SellerProfile;", "Lcom/sdd/marketplace/core/navigation/Screen$SellerTerms;", "Lcom/sdd/marketplace/core/navigation/Screen$Settings;", "Lcom/sdd/marketplace/core/navigation/Screen$SwitchAccount;", "Lcom/sdd/marketplace/core/navigation/Screen$TermsConditions;", "Lcom/sdd/marketplace/core/navigation/Screen$Wishlist;", "app_debug"})
public abstract class Screen {
    @org.jetbrains.annotations.NotNull()
    private final java.lang.String route = null;
    
    private Screen(java.lang.String route) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final java.lang.String getRoute() {
        return null;
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$BuyerTerms;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class BuyerTerms extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.BuyerTerms INSTANCE = null;
        
        private BuyerTerms() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ChangeEmail;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ChangeEmail extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ChangeEmail INSTANCE = null;
        
        private ChangeEmail() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ChangeLanguage;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ChangeLanguage extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ChangeLanguage INSTANCE = null;
        
        private ChangeLanguage() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ChangePassword;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ChangePassword extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ChangePassword INSTANCE = null;
        
        private ChangePassword() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ChatDetail;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class ChatDetail extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ChatDetail INSTANCE = null;
        
        private ChatDetail() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ConfirmLogout;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ConfirmLogout extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ConfirmLogout INSTANCE = null;
        
        private ConfirmLogout() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$DeleteAccount;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class DeleteAccount extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.DeleteAccount INSTANCE = null;
        
        private DeleteAccount() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$EditProfile;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class EditProfile extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.EditProfile INSTANCE = null;
        
        private EditProfile() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Followers;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class Followers extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Followers INSTANCE = null;
        
        private Followers() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ForgotPassword;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ForgotPassword extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ForgotPassword INSTANCE = null;
        
        private ForgotPassword() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$HelpSupport;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class HelpSupport extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.HelpSupport INSTANCE = null;
        
        private HelpSupport() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Home;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Home extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Home INSTANCE = null;
        
        private Home() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Inbox;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Inbox extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Inbox INSTANCE = null;
        
        private Inbox() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$KycVerification;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class KycVerification extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.KycVerification INSTANCE = null;
        
        private KycVerification() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Login;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Login extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Login INSTANCE = null;
        
        private Login() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Notifications;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Notifications extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Notifications INSTANCE = null;
        
        private Notifications() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$OrderDetail;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class OrderDetail extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.OrderDetail INSTANCE = null;
        
        private OrderDetail() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Orders;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Orders extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Orders INSTANCE = null;
        
        private Orders() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$OtpVerify;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "phone", "app_debug"})
    public static final class OtpVerify extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.OtpVerify INSTANCE = null;
        
        private OtpVerify() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String phone) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Payment;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class Payment extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Payment INSTANCE = null;
        
        private Payment() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$PostProduct;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class PostProduct extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.PostProduct INSTANCE = null;
        
        private PostProduct() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$PrivacyPolicy;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class PrivacyPolicy extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.PrivacyPolicy INSTANCE = null;
        
        private PrivacyPolicy() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ProductDetail;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class ProductDetail extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ProductDetail INSTANCE = null;
        
        private ProductDetail() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Profile;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class Profile extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Profile INSTANCE = null;
        
        private Profile() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.Nullable()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$RateApp;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class RateApp extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.RateApp INSTANCE = null;
        
        private RateApp() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Register;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Register extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Register INSTANCE = null;
        
        private Register() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$ReportBug;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class ReportBug extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.ReportBug INSTANCE = null;
        
        private ReportBug() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Search;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Search extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Search INSTANCE = null;
        
        private Search() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$SellerProfile;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "createRoute", "", "id", "app_debug"})
    public static final class SellerProfile extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.SellerProfile INSTANCE = null;
        
        private SellerProfile() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final java.lang.String createRoute(@org.jetbrains.annotations.NotNull()
        java.lang.String id) {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$SellerTerms;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class SellerTerms extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.SellerTerms INSTANCE = null;
        
        private SellerTerms() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Settings;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Settings extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Settings INSTANCE = null;
        
        private Settings() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$SwitchAccount;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class SwitchAccount extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.SwitchAccount INSTANCE = null;
        
        private SwitchAccount() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$TermsConditions;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class TermsConditions extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.TermsConditions INSTANCE = null;
        
        private TermsConditions() {
        }
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/sdd/marketplace/core/navigation/Screen$Wishlist;", "Lcom/sdd/marketplace/core/navigation/Screen;", "()V", "app_debug"})
    public static final class Wishlist extends com.sdd.marketplace.core.navigation.Screen {
        @org.jetbrains.annotations.NotNull()
        public static final com.sdd.marketplace.core.navigation.Screen.Wishlist INSTANCE = null;
        
        private Wishlist() {
        }
    }
}