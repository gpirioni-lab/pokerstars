package com.pokerstars.mf;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import td.d;

public final /* synthetic */ class i7 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ long f31232a;

    public /* synthetic */ i7(long j10) {
        this.f31232a = j10;
    }

    public final Object invoke(Object obj) {
        return ((MfAppHealthClient) obj).w(b.safeValueOf("resolveZoneTimeElapsed"), this.f31232a, (Map<String, ? extends Object>) null, (d) null);
    }
}
