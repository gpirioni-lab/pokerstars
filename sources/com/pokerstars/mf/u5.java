package com.pokerstars.mf;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.pokerstars.mpsrv.Settings;
import kotlin.jvm.functions.Function0;
import we.p1;

public final /* synthetic */ class u5 implements Function0 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Settings f31724a;

    public /* synthetic */ u5(Settings settings) {
        this.f31724a = settings;
    }

    public final Object invoke() {
        return p1.m(RemoteConfigConstants.RequestFieldKey.TIME_ZONE, 20, this.f31724a.getTimeZone());
    }
}
