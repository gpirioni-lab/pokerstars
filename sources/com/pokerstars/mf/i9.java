package com.pokerstars.mf;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class i9 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31234a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f31235b;

    public i9(@NotNull String str, boolean z10) {
        this.f31234a = str;
        this.f31235b = z10;
    }

    @NotNull
    public final String a() {
        return this.f31234a;
    }

    public final boolean b() {
        return this.f31235b;
    }

    public final void c(boolean z10) {
        this.f31235b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i9)) {
            return false;
        }
        i9 i9Var = (i9) obj;
        return Intrinsics.a(this.f31234a, i9Var.f31234a) && this.f31235b == i9Var.f31235b;
    }

    public int hashCode() {
        int hashCode = this.f31234a.hashCode() * 31;
        boolean z10 = this.f31235b;
        if (z10) {
            z10 = true;
        }
        return hashCode + (z10 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        String str = this.f31234a;
        boolean z10 = this.f31235b;
        return "MfValidationRule(text=" + str + ", isValid=" + z10 + ")";
    }
}
