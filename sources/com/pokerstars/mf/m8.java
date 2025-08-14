package com.pokerstars.mf;

import com.pokerstars.mpsrv.PYRLicense;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class m8 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31384a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final PYRLicense f31385b;

    public m8(@NotNull String str, @NotNull PYRLicense pYRLicense) {
        this.f31384a = str;
        this.f31385b = pYRLicense;
    }

    @NotNull
    public final PYRLicense a() {
        return this.f31385b;
    }

    @NotNull
    public final String b() {
        return this.f31384a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8)) {
            return false;
        }
        m8 m8Var = (m8) obj;
        return Intrinsics.a(this.f31384a, m8Var.f31384a) && this.f31385b == m8Var.f31385b;
    }

    public int hashCode() {
        return (this.f31384a.hashCode() * 31) + this.f31385b.hashCode();
    }

    @NotNull
    public String toString() {
        String str = this.f31384a;
        PYRLicense pYRLicense = this.f31385b;
        return "MfUniClientIdentity(userId=" + str + ", pyrLicense=" + pYRLicense + ")";
    }
}
