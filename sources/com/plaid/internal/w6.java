package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import android.content.res.Resources;
import qk.a;

public final class w6 implements b<Resources> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f23530a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f23531b;

    public w6(a6 a6Var, a<Application> aVar) {
        this.f23530a = a6Var;
        this.f23531b = aVar;
    }

    public Object get() {
        this.f23530a.getClass();
        return (Resources) d.e(this.f23531b.get().getResources());
    }
}
