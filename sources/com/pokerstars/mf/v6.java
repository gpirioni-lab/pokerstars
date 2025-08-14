package com.pokerstars.mf;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public final class v6 {
    @NotNull

    /* renamed from: a  reason: collision with root package name */
    private final String f31741a;

    /* renamed from: b  reason: collision with root package name */
    private final int f31742b;

    /* renamed from: c  reason: collision with root package name */
    private final int f31743c;

    /* renamed from: d  reason: collision with root package name */
    private final boolean f31744d;

    /* renamed from: e  reason: collision with root package name */
    private final String f31745e;

    public v6(@NotNull String str, int i10, int i11) {
        this(str, i10, i11, false, (String) null, 24, (DefaultConstructorMarker) null);
    }

    public v6(@NotNull String str, int i10, int i11, boolean z10, String str2) {
        this.f31741a = str;
        this.f31742b = i10;
        this.f31743c = i11;
        this.f31744d = z10;
        this.f31745e = str2;
    }

    public final boolean a() {
        int g62 = MfRAMService.R1().g6();
        int i10 = this.f31742b;
        return (g62 & i10) == i10;
    }

    public final boolean b() {
        return this.f31744d;
    }

    public final String c() {
        return this.f31745e;
    }

    @NotNull
    public final String d() {
        return this.f31741a;
    }

    public final String e() {
        return y6.f(this.f31741a);
    }

    public final boolean f(int i10) {
        return (this.f31742b & i10) == i10;
    }

    @NotNull
    public String toString() {
        String str = this.f31741a;
        int i10 = this.f31742b;
        int i11 = this.f31743c;
        boolean z10 = this.f31744d;
        String str2 = this.f31745e;
        return "MfScreenDesc(screenId='" + str + "', routingOptions=" + i10 + ", orientation=" + i11 + ", recurse=" + z10 + ", redirectorTag=" + str2 + ")";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6(String str, int i10, int i11, boolean z10, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i12 & 8) != 0 ? false : z10, (i12 & 16) != 0 ? null : str2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v6(String str, int i10, int i11, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i10, i11, (i12 & 8) != 0 ? null : str2);
    }

    public v6(@NotNull String str, int i10, int i11, String str2) {
        this(str, i10, i11, false, str2);
    }

    public v6(@NotNull v6 v6Var, int i10) {
        this(v6Var.f31741a, v6Var.f31742b | i10, v6Var.f31743c, (String) null, 8, (DefaultConstructorMarker) null);
    }
}
