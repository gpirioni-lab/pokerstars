package com.pokerstars.mf;

import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class s5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f31655a;

    public /* synthetic */ s5(Settings settings) {
        this.f31655a = settings;
    }

    public final Object invoke() {
        return p1.m("appUrlSchema", 20, this.f31655a.getUrlSchemeNames());
    }
}
