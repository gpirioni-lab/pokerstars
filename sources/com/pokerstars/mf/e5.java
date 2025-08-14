package com.pokerstars.mf;

import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class e5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f31139a;

    public /* synthetic */ e5(Settings settings) {
        this.f31139a = settings;
    }

    public final Object invoke() {
        return p1.m("starsDomainName", 20, this.f31139a.getStarsDomainName());
    }
}
