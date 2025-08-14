package com.plaid.internal;

import aj.b;
import aj.c;
import android.app.Application;
import com.plaid.internal.workflow.persistence.database.WorkflowDatabase;
import qk.a;

public final class l4 extends wb {

    /* renamed from: a  reason: collision with root package name */
    public final Application f22664a;

    /* renamed from: b  reason: collision with root package name */
    public a<Application> f22665b;

    /* renamed from: c  reason: collision with root package name */
    public a<nd> f22666c;

    /* renamed from: d  reason: collision with root package name */
    public a<sb> f22667d;

    /* renamed from: e  reason: collision with root package name */
    public a<kd> f22668e;

    /* renamed from: f  reason: collision with root package name */
    public a<gc> f22669f;

    /* renamed from: g  reason: collision with root package name */
    public a<bc> f22670g;

    /* renamed from: h  reason: collision with root package name */
    public a<zn.a> f22671h;

    /* renamed from: i  reason: collision with root package name */
    public a<n5> f22672i;

    /* renamed from: j  reason: collision with root package name */
    public a<z4> f22673j;

    /* renamed from: k  reason: collision with root package name */
    public a<WorkflowDatabase> f22674k;

    public l4(wc wcVar, Application application, wc wcVar2) {
        this.f22664a = application;
        a(wcVar, application);
    }

    public final void a(wc wcVar, Application application) {
        b a10 = c.a(application);
        this.f22665b = a10;
        a<nd> b10 = aj.a.b(new fd(wcVar, a10));
        this.f22666c = b10;
        this.f22667d = aj.a.b(new cd(wcVar, b10));
        this.f22668e = aj.a.b(new ed(wcVar, aj.a.b(new gd(wcVar, this.f22665b))));
        a<gc> b11 = aj.a.b(new dd(wcVar, this.f22665b));
        this.f22669f = b11;
        this.f22670g = aj.a.b(new xc(wcVar, this.f22665b, this.f22668e, b11));
        this.f22671h = aj.a.b(new bd(wcVar));
        aj.a.b(new ad(wcVar));
        this.f22672i = aj.a.b(new o5(this.f22666c, this.f22671h));
        this.f22673j = aj.a.b(new zc(wcVar, this.f22665b));
        this.f22674k = aj.a.b(new yc(wcVar, this.f22665b));
    }

    public kd b() {
        return this.f22668e.get();
    }

    public WorkflowDatabase c() {
        return this.f22674k.get();
    }

    public Application d() {
        return this.f22664a;
    }

    public zn.a e() {
        return this.f22671h.get();
    }

    public gc f() {
        return this.f22669f.get();
    }

    public m8 g() {
        return this.f22672i.get();
    }

    public z4 h() {
        return this.f22673j.get();
    }

    public bc i() {
        return this.f22670g.get();
    }

    public sb a() {
        return this.f22667d.get();
    }
}
