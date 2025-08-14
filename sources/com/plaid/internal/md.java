package com.plaid.internal;

import com.google.gson.Gson;
import javax.net.SocketFactory;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class md {

    /* renamed from: a  reason: collision with root package name */
    public final Gson f22858a;

    /* renamed from: b  reason: collision with root package name */
    public final SocketFactory f22859b;

    public md() {
        this((Gson) null, (SocketFactory) null, 3);
    }

    public md(Gson gson, SocketFactory socketFactory) {
        this.f22858a = gson;
        this.f22859b = socketFactory;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md)) {
            return false;
        }
        md mdVar = (md) obj;
        return Intrinsics.a(this.f22858a, mdVar.f22858a) && Intrinsics.a(this.f22859b, mdVar.f22859b);
    }

    public int hashCode() {
        Gson gson = this.f22858a;
        int i10 = 0;
        int hashCode = (gson == null ? 0 : gson.hashCode()) * 31;
        SocketFactory socketFactory = this.f22859b;
        if (socketFactory != null) {
            i10 = socketFactory.hashCode();
        }
        return hashCode + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("PlaidRetrofitOptions(gson=");
        a10.append(this.f22858a);
        a10.append(", socketFactory=");
        a10.append(this.f22859b);
        a10.append(')');
        return a10.toString();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ md(Gson gson, SocketFactory socketFactory, int i10) {
        this((i10 & 1) != 0 ? null : gson, (SocketFactory) null);
    }
}
