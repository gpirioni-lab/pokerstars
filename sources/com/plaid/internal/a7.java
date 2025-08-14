package com.plaid.internal;

import aj.b;
import aj.d;
import com.google.gson.Gson;
import javax.net.SocketFactory;
import qk.a;

public final class a7 implements b<ch> {

    /* renamed from: a  reason: collision with root package name */
    public final a6 f21474a;

    /* renamed from: b  reason: collision with root package name */
    public final a<kd> f21475b;

    /* renamed from: c  reason: collision with root package name */
    public final a<gc> f21476c;

    public a7(a6 a6Var, a<kd> aVar, a<gc> aVar2) {
        this.f21474a = a6Var;
        this.f21475b = aVar;
        this.f21476c = aVar2;
    }

    public static ch a(a6 a6Var, kd kdVar, gc gcVar) {
        a6Var.getClass();
        return (ch) d.e((ch) kdVar.a(gcVar.c(), new md((Gson) null, (SocketFactory) null, 3)).b(ch.class));
    }

    public Object get() {
        return a(this.f21474a, this.f21475b.get(), this.f21476c.get());
    }
}
