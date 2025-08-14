package com.pokerstars.mf;

import com.pokerstars.casinog.analytics.reporting.MfAppHealthClient;
import com.pokerstars.casinog.analytics.reporting.b;
import kotlin.jvm.functions.Function1;
import td.a;

public final /* synthetic */ class j2 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a f31243a;

    public /* synthetic */ j2(a aVar) {
        this.f31243a = aVar;
    }

    public final Object invoke(Object obj) {
        return ((MfAppHealthClient) obj).v(b.DocumentFetched, 1, this.f31243a.a(), (String) null, Long.valueOf(System.currentTimeMillis()));
    }
}
