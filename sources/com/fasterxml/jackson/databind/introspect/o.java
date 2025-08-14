package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.annotation.k0;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;

public class o {

    /* renamed from: f  reason: collision with root package name */
    private static final o f10121f = new o(n.f10199e, Object.class, (Class<? extends d0<?>>) null, false, (Class<? extends h0>) null);

    /* renamed from: a  reason: collision with root package name */
    protected final n f10122a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<? extends d0<?>> f10123b;

    /* renamed from: c  reason: collision with root package name */
    protected final Class<? extends h0> f10124c;

    /* renamed from: d  reason: collision with root package name */
    protected final Class<?> f10125d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f10126e;

    public o(n nVar, Class<?> cls, Class<? extends d0<?>> cls2, Class<? extends h0> cls3) {
        this(nVar, cls, cls2, false, cls3);
    }

    public static o a() {
        return f10121f;
    }

    public boolean b() {
        return this.f10126e;
    }

    public Class<? extends d0<?>> c() {
        return this.f10123b;
    }

    public n d() {
        return this.f10122a;
    }

    public Class<? extends h0> e() {
        return this.f10124c;
    }

    public Class<?> f() {
        return this.f10125d;
    }

    public o g(boolean z10) {
        if (this.f10126e == z10) {
            return this;
        }
        return new o(this.f10122a, this.f10125d, this.f10123b, z10, this.f10124c);
    }

    public String toString() {
        return "ObjectIdInfo: propName=" + this.f10122a + ", scope=" + ClassUtil.Q(this.f10125d) + ", generatorType=" + ClassUtil.Q(this.f10123b) + ", alwaysAsId=" + this.f10126e;
    }

    protected o(n nVar, Class<?> cls, Class<? extends d0<?>> cls2, boolean z10, Class<? extends h0> cls3) {
        this.f10122a = nVar;
        this.f10125d = cls;
        this.f10123b = cls2;
        this.f10126e = z10;
        this.f10124c = cls3 == null ? k0.class : cls3;
    }
}
