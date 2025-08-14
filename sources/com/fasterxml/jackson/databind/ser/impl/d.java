package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.core.io.e;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.n;

public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final JavaType f10327a;

    /* renamed from: b  reason: collision with root package name */
    public final k f10328b;

    /* renamed from: c  reason: collision with root package name */
    public final d0<?> f10329c;

    /* renamed from: d  reason: collision with root package name */
    public final h<Object> f10330d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f10331e;

    protected d(JavaType javaType, k kVar, d0<?> d0Var, h<?> hVar, boolean z10) {
        this.f10327a = javaType;
        this.f10328b = kVar;
        this.f10329c = d0Var;
        this.f10330d = hVar;
        this.f10331e = z10;
    }

    public static d a(JavaType javaType, n nVar, d0<?> d0Var, boolean z10) {
        String str;
        e eVar = null;
        if (nVar == null) {
            str = null;
        } else {
            str = nVar.c();
        }
        if (str != null) {
            eVar = new e(str);
        }
        return new d(javaType, eVar, d0Var, (h<?>) null, z10);
    }

    public d b(boolean z10) {
        if (z10 == this.f10331e) {
            return this;
        }
        return new d(this.f10327a, this.f10328b, this.f10329c, this.f10330d, z10);
    }

    public d c(h<?> hVar) {
        return new d(this.f10327a, this.f10328b, this.f10329c, hVar, this.f10331e);
    }
}
