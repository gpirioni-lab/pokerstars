package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import com.plaid.internal.nd;
import qk.a;

public final class fd implements b<nd> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f22163a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f22164b;

    public fd(wc wcVar, a<Application> aVar) {
        this.f22163a = wcVar;
        this.f22164b = aVar;
    }

    public Object get() {
        wc wcVar = this.f22163a;
        Application application = this.f22164b.get();
        wcVar.getClass();
        nd.a aVar = nd.f22937b;
        nd ndVar = nd.f22938c;
        if (ndVar == null) {
            synchronized (aVar) {
                ndVar = nd.f22938c;
                if (ndVar == null) {
                    ndVar = new nd(application.getApplicationContext());
                    nd.f22938c = ndVar;
                }
            }
        }
        return (nd) d.e(ndVar);
    }
}
