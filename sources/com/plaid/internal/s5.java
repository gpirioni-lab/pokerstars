package com.plaid.internal;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class s5 extends r3 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f23256b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f23257c;

    /* renamed from: d  reason: collision with root package name */
    public final int f23258d;

    public s5(@NotNull String str, @NotNull Map<String, String> map, int i10) {
        super((DefaultConstructorMarker) null);
        this.f23256b = str;
        this.f23257c = map;
        this.f23258d = i10;
    }

    @NotNull
    public Map<String, String> a() {
        return this.f23257c;
    }

    public int b() {
        return this.f23258d;
    }

    @NotNull
    public String c() {
        return this.f23256b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s5)) {
            return false;
        }
        s5 s5Var = (s5) obj;
        if (Intrinsics.a(this.f23256b, s5Var.f23256b) && Intrinsics.a(this.f23257c, s5Var.f23257c) && this.f23258d == s5Var.f23258d) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.f23257c.hashCode();
        return this.f23258d + ((hashCode + (this.f23256b.hashCode() * 31)) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("InformationBreadCrumb(message=");
        a10.append(this.f23256b);
        a10.append(", data=");
        a10.append(this.f23257c);
        a10.append(", logLevel=");
        a10.append(this.f23258d);
        a10.append(')');
        return a10.toString();
    }
}
