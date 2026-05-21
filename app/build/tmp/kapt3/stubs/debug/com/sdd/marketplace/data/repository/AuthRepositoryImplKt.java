package com.sdd.marketplace.data.repository;

import com.sdd.marketplace.data.local.dao.UserDao;
import com.sdd.marketplace.data.remote.dto.UserDto;
import com.sdd.marketplace.domain.model.User;
import com.sdd.marketplace.domain.repository.AuthRepository;
import io.github.jan.supabase.auth.Auth;
import io.github.jan.supabase.auth.OtpType;
import io.github.jan.supabase.auth.providers.builtin.Email;
import io.github.jan.supabase.auth.providers.builtin.Phone;
import io.github.jan.supabase.postgrest.Postgrest;
import kotlinx.coroutines.flow.*;
import timber.log.Timber;
import javax.inject.Inject;
import javax.inject.Singleton;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\b\n\u0000\u001a!\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\b\u0006H\u0002\u001a\u001c\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002\u001a\u001c\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\fH\u0002\u001a\u001c\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\rH\u0002\u001a\u001e\u0010\u0007\u001a\u00020\u0005*\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002\u00a8\u0006\u000e"}, d2 = {"buildJsonObject", "Lkotlinx/serialization/json/JsonObject;", "builder", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "", "Lkotlin/ExtensionFunctionType;", "put", "key", "", "value", "", "", "", "app_debug"})
public final class AuthRepositoryImplKt {
    
    private static final kotlinx.serialization.json.JsonObject buildJsonObject(kotlin.jvm.functions.Function1<? super kotlinx.serialization.json.JsonObjectBuilder, kotlin.Unit> builder) {
        return null;
    }
    
    private static final void put(kotlinx.serialization.json.JsonObjectBuilder $this$put, java.lang.String key, java.lang.String value) {
    }
    
    private static final void put(kotlinx.serialization.json.JsonObjectBuilder $this$put, java.lang.String key, boolean value) {
    }
    
    private static final void put(kotlinx.serialization.json.JsonObjectBuilder $this$put, java.lang.String key, double value) {
    }
    
    private static final void put(kotlinx.serialization.json.JsonObjectBuilder $this$put, java.lang.String key, int value) {
    }
}