package com.plaid.internal.core.networking.models;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/plaid/internal/core/networking/models/NetworkException;", "", "a", "networking_release"}, k = 1, mv = {1, 6, 0})
public final class NetworkException extends Throwable {
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public static final a f21646c = new a();
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f21647a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f21648b;

    public static final class a {
    }

    public NetworkException(@NotNull String str, @NotNull String str2) {
        this.f21647a = str;
        this.f21648b = str2;
    }

    @NotNull
    public String getMessage() {
        return this.f21648b;
    }
}
