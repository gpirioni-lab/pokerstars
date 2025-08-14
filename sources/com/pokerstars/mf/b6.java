package com.pokerstars.mf;

import com.pokerstars.mpsrv.PYRLicense;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class b6 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ PYRLicense f31010a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f31011b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f31012c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f31013d;

    public /* synthetic */ b6(PYRLicense pYRLicense, boolean z10, String str, String str2) {
        this.f31010a = pYRLicense;
        this.f31011b = z10;
        this.f31012c = str;
        this.f31013d = str2;
    }

    public final Object invoke() {
        return String.format("onLicenseMismatch - factoryBuildLicense: %s, caonLicenseCriteria: %s, countryCode: %s, stateCode: %s", new Object[]{this.f31010a, Boolean.valueOf(this.f31011b), this.f31012c, this.f31013d});
    }
}
