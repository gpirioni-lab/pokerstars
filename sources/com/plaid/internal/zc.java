package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import qk.a;

public final class zc implements b<z4> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f23694a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f23695b;

    public zc(wc wcVar, a<Application> aVar) {
        this.f23694a = wcVar;
        this.f23695b = aVar;
    }

    public Object get() {
        wc wcVar = this.f23694a;
        Application application = this.f23695b.get();
        wcVar.getClass();
        return (z4) d.e(new gf(application.getSharedPreferences("plaid_feature_overrides", 0), application.getSharedPreferences("plaid_features_from_server", 0)));
    }
}
