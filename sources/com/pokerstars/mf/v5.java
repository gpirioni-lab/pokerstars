package com.pokerstars.mf;

import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class v5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f31740a;

    public /* synthetic */ v5(Settings settings) {
        this.f31740a = settings;
    }

    public final Object invoke() {
        return p1.m("downloadSource", 20, this.f31740a.getDownloadSource().name());
    }
}
