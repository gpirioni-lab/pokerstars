package com.pokerstars.mf;

import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class a5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f30975a;

    public /* synthetic */ a5(Settings settings) {
        this.f30975a = settings;
    }

    public final Object invoke() {
        return p1.m("brandId", 20, this.f30975a.getBrand());
    }
}
