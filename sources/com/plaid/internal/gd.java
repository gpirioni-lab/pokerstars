package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import qk.a;

public final class gd implements b<od> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f22215a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f22216b;

    public gd(wc wcVar, a<Application> aVar) {
        this.f22215a = wcVar;
        this.f22216b = aVar;
    }

    public Object get() {
        this.f22215a.getClass();
        return (od) d.e(new od(this.f22216b.get()));
    }
}
