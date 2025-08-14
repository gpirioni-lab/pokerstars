package com.plaid.internal;

import aj.b;
import android.app.Application;
import qk.a;

public final class pd implements b<od> {

    /* renamed from: a  reason: collision with root package name */
    public final a<Application> f23113a;

    public pd(a<Application> aVar) {
        this.f23113a = aVar;
    }

    public Object get() {
        return new od(this.f23113a.get());
    }
}
