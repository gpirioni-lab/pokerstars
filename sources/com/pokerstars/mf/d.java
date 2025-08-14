package com.pokerstars.mf;

import org.jetbrains.annotations.NotNull;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    private boolean f31118a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f31119b;

    public d(boolean z10, boolean z11) {
        this.f31118a = z10;
        this.f31119b = z11;
    }

    public final boolean a() {
        return this.f31118a;
    }

    public final boolean b() {
        return this.f31119b;
    }

    public final void c(boolean z10) {
        this.f31118a = z10;
    }

    public final void d(boolean z10) {
        this.f31119b = z10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f31118a == dVar.f31118a && this.f31119b == dVar.f31119b;
    }

    public int hashCode() {
        boolean z10 = this.f31118a;
        boolean z11 = true;
        if (z10) {
            z10 = true;
        }
        int i10 = (z10 ? 1 : 0) * true;
        boolean z12 = this.f31119b;
        if (!z12) {
            z11 = z12;
        }
        return i10 + (z11 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        boolean z10 = this.f31118a;
        boolean z11 = this.f31119b;
        return "LogConfig(internal=" + z10 + ", toFile=" + z11 + ")";
    }
}
