package com.plaid.internal;

import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class l9 extends r3 {
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f22753b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f22754c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22755d = 4;

    public l9(@NotNull String str, @NotNull Map<String, String> map) {
        super((DefaultConstructorMarker) null);
        this.f22753b = str;
        this.f22754c = map;
    }

    @NotNull
    public Map<String, String> a() {
        return this.f22754c;
    }

    public int b() {
        return this.f22755d;
    }

    @NotNull
    public String c() {
        return this.f22753b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l9)) {
            return false;
        }
        l9 l9Var = (l9) obj;
        if (Intrinsics.a(this.f22753b, l9Var.f22753b) && Intrinsics.a(this.f22754c, l9Var.f22754c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f22754c.hashCode() + (this.f22753b.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("NavigationBreadCrumb(message=");
        a10.append(this.f22753b);
        a10.append(", data=");
        a10.append(this.f22754c);
        a10.append(')');
        return a10.toString();
    }
}
