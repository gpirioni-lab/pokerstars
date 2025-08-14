package com.plaid.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class wa {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    public final String f23533a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final String f23534b;
    @NotNull

    /* renamed from: c  reason: collision with root package name */
    public final byte[] f23535c;

    public wa(@NotNull String str, @NotNull String str2, @NotNull byte[] bArr) {
        this.f23533a = str;
        this.f23534b = str2;
        this.f23535c = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa)) {
            return false;
        }
        wa waVar = (wa) obj;
        return Intrinsics.a(this.f23533a, waVar.f23533a) && Intrinsics.a(this.f23534b, waVar.f23534b) && Intrinsics.a(this.f23535c, waVar.f23535c);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23535c) + b0.a(this.f23534b, this.f23533a.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder a10 = da.a("PaneEntity(workflowId=");
        a10.append(this.f23533a);
        a10.append(", renderingId=");
        a10.append(this.f23534b);
        a10.append(", model=");
        a10.append(Arrays.toString(this.f23535c));
        a10.append(')');
        return a10.toString();
    }
}
