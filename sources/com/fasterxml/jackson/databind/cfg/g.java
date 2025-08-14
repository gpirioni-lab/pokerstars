package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.ser.e;
import com.fasterxml.jackson.databind.ser.l;
import com.fasterxml.jackson.databind.util.c;
import java.io.Serializable;

public final class g implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    protected static final l[] f9560d = new l[0];

    /* renamed from: e  reason: collision with root package name */
    protected static final e[] f9561e = new e[0];
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final l[] f9562a;

    /* renamed from: b  reason: collision with root package name */
    protected final l[] f9563b;

    /* renamed from: c  reason: collision with root package name */
    protected final e[] f9564c;

    public g() {
        this((l[]) null, (l[]) null, (e[]) null);
    }

    public boolean a() {
        return this.f9563b.length > 0;
    }

    public boolean b() {
        return this.f9564c.length > 0;
    }

    public Iterable<l> c() {
        return new c(this.f9563b);
    }

    public Iterable<e> d() {
        return new c(this.f9564c);
    }

    public Iterable<l> e() {
        return new c(this.f9562a);
    }

    protected g(l[] lVarArr, l[] lVarArr2, e[] eVarArr) {
        this.f9562a = lVarArr == null ? f9560d : lVarArr;
        this.f9563b = lVarArr2 == null ? f9560d : lVarArr2;
        this.f9564c = eVarArr == null ? f9561e : eVarArr;
    }
}
