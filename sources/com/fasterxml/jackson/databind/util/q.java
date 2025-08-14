package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonLocation;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.g;

public class q extends g {

    /* renamed from: c  reason: collision with root package name */
    protected final g f10649c;

    /* renamed from: d  reason: collision with root package name */
    protected final JsonLocation f10650d;

    /* renamed from: e  reason: collision with root package name */
    protected String f10651e;

    /* renamed from: f  reason: collision with root package name */
    protected Object f10652f;

    protected q(g gVar, JsonLocation jsonLocation) {
        super(gVar);
        this.f10649c = gVar.e();
        this.f10651e = gVar.b();
        this.f10652f = gVar.c();
        this.f10650d = jsonLocation;
    }

    public static q m(g gVar) {
        if (gVar == null) {
            return new q();
        }
        return new q(gVar, (JsonLocation) null);
    }

    public String b() {
        return this.f10651e;
    }

    public Object c() {
        return this.f10652f;
    }

    public g e() {
        return this.f10649c;
    }

    public void i(Object obj) {
        this.f10652f = obj;
    }

    public q k() {
        return new q(this, 1, -1);
    }

    public q l() {
        return new q(this, 2, -1);
    }

    public q n() {
        g gVar = this.f10649c;
        if (gVar instanceof q) {
            return (q) gVar;
        }
        if (gVar == null) {
            return new q();
        }
        return new q(gVar, this.f10650d);
    }

    public void o(String str) throws f {
        this.f10651e = str;
    }

    protected q() {
        super(0, -1);
        this.f10649c = null;
        this.f10650d = JsonLocation.f9031f;
    }

    protected q(q qVar, int i10, int i11) {
        super(i10, i11);
        this.f10649c = qVar;
        this.f10650d = qVar.f10650d;
    }
}
