package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import qk.a;

public final class d6 implements b<ec> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f22006a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f22007b;

    public d6(a6 a6Var, a<Application> aVar) {
        this.f22006a = a6Var;
        this.f22007b = aVar;
    }

    public Object get() {
        this.f22006a.getClass();
        return (ec) d.e(new ec(this.f22007b.get().getCacheDir(), "plaid-sdk/images"));
    }
}
