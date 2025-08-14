package com.pokerstars.mf;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class x1 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31789a;

    /* renamed from: b  reason: collision with root package name */
    private final String f31790b;

    /* renamed from: c  reason: collision with root package name */
    private final String f31791c;
    @NotNull

    /* renamed from: d  reason: collision with root package name */
    private final String f31792d;

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0014, code lost:
        r7 = com.pokerstars.mf.z2.v(com.pokerstars.mf.z2.f31909a, r7, (java.lang.String) null, 2, (java.lang.Object) null);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public x1(@org.jetbrains.annotations.NotNull java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            r5.<init>()
            r5.f31789a = r6
            r5.f31790b = r7
            r5.f31791c = r8
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 2
            java.lang.String r2 = ""
            r3 = 0
            if (r7 == 0) goto L_0x001c
            com.pokerstars.mf.z2 r4 = com.pokerstars.mf.z2.f31909a
            java.lang.String r7 = com.pokerstars.mf.z2.v(r4, r7, r3, r1, r3)
            if (r7 != 0) goto L_0x001d
        L_0x001c:
            r7 = r2
        L_0x001d:
            r0.append(r7)
            r7 = 32
            r0.append(r7)
            r0.append(r6)
            r0.append(r7)
            if (r8 == 0) goto L_0x0037
            com.pokerstars.mf.z2 r6 = com.pokerstars.mf.z2.f31909a
            java.lang.String r6 = com.pokerstars.mf.z2.v(r6, r8, r3, r1, r3)
            if (r6 != 0) goto L_0x0036
            goto L_0x0037
        L_0x0036:
            r2 = r6
        L_0x0037:
            r0.append(r2)
            java.lang.CharSequence r6 = kotlin.text.s.n1(r0)
            java.lang.String r6 = r6.toString()
            r5.f31792d = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pokerstars.mf.x1.<init>(java.lang.String, java.lang.String, java.lang.String):void");
    }

    @NotNull
    public final String a() {
        return this.f31792d;
    }

    @NotNull
    public final String b() {
        return this.f31789a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x1)) {
            return false;
        }
        x1 x1Var = (x1) obj;
        return Intrinsics.a(this.f31789a, x1Var.f31789a) && Intrinsics.a(this.f31790b, x1Var.f31790b) && Intrinsics.a(this.f31791c, x1Var.f31791c);
    }

    public int hashCode() {
        int hashCode = this.f31789a.hashCode() * 31;
        String str = this.f31790b;
        int i10 = 0;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f31791c;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return hashCode2 + i10;
    }

    @NotNull
    public String toString() {
        String str = this.f31789a;
        String str2 = this.f31790b;
        String str3 = this.f31791c;
        return "MfLimit(value=" + str + ", prefix=" + str2 + ", suffix=" + str3 + ")";
    }
}
