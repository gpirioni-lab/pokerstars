package com.pokerstars.mf;

import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class b5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f31009a;

    public /* synthetic */ b5(Settings settings) {
        this.f31009a = settings;
    }

    public final Object invoke() {
        return p1.m("clientType", 20, this.f31009a.getClientType());
    }
}
