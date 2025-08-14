package com.plaid.internal;

import aj.b;
import aj.d;
import android.app.Application;
import com.plaid.internal.core.crashreporting.internal.models.SentryProject;
import com.plaid.internal.u3;
import com.plaid.link.Plaid;
import qk.a;

public final class xc implements b<bc> {

    /* renamed from: a  reason: collision with root package name */
    public final wc f23623a;

    /* renamed from: b  reason: collision with root package name */
    public final a<Application> f23624b;

    /* renamed from: c  reason: collision with root package name */
    public final a<kd> f23625c;

    /* renamed from: d  reason: collision with root package name */
    public final a<gc> f23626d;

    public xc(wc wcVar, a<Application> aVar, a<kd> aVar2, a<gc> aVar3) {
        this.f23623a = wcVar;
        this.f23624b = aVar;
        this.f23625c = aVar2;
        this.f23626d = aVar3;
    }

    public Object get() {
        wc wcVar = this.f23623a;
        Application application = this.f23624b.get();
        wcVar.getClass();
        return (bc) d.e(new bc(application, SentryProject.LinkSdk.INSTANCE, Plaid.getVERSION_NAME(), u3.a.f23363a, this.f23625c.get(), this.f23626d.get(), new i8(application)));
    }
}
