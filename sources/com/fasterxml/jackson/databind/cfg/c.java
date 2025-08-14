package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.databind.deser.a;
import com.fasterxml.jackson.databind.deser.g;
import com.fasterxml.jackson.databind.deser.h;
import com.fasterxml.jackson.databind.deser.m;
import java.io.Serializable;

public class c implements Serializable {

    /* renamed from: f  reason: collision with root package name */
    protected static final g[] f9545f = new g[0];

    /* renamed from: g  reason: collision with root package name */
    protected static final a[] f9546g = new a[0];

    /* renamed from: h  reason: collision with root package name */
    protected static final com.fasterxml.jackson.databind.a[] f9547h = new com.fasterxml.jackson.databind.a[0];

    /* renamed from: i  reason: collision with root package name */
    protected static final m[] f9548i = new m[0];

    /* renamed from: j  reason: collision with root package name */
    protected static final h[] f9549j = {new com.fasterxml.jackson.databind.deser.std.m()};
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final g[] f9550a;

    /* renamed from: b  reason: collision with root package name */
    protected final h[] f9551b;

    /* renamed from: c  reason: collision with root package name */
    protected final a[] f9552c;

    /* renamed from: d  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.a[] f9553d;

    /* renamed from: e  reason: collision with root package name */
    protected final m[] f9554e;

    public c() {
        this((g[]) null, (h[]) null, (a[]) null, (com.fasterxml.jackson.databind.a[]) null, (m[]) null);
    }

    public Iterable<com.fasterxml.jackson.databind.a> a() {
        return new com.fasterxml.jackson.databind.util.c(this.f9553d);
    }

    public Iterable<a> b() {
        return new com.fasterxml.jackson.databind.util.c(this.f9552c);
    }

    public Iterable<g> c() {
        return new com.fasterxml.jackson.databind.util.c(this.f9550a);
    }

    public boolean d() {
        return this.f9553d.length > 0;
    }

    public boolean e() {
        return this.f9552c.length > 0;
    }

    public boolean f() {
        return this.f9551b.length > 0;
    }

    public boolean g() {
        return this.f9554e.length > 0;
    }

    public Iterable<h> h() {
        return new com.fasterxml.jackson.databind.util.c(this.f9551b);
    }

    public Iterable<m> i() {
        return new com.fasterxml.jackson.databind.util.c(this.f9554e);
    }

    protected c(g[] gVarArr, h[] hVarArr, a[] aVarArr, com.fasterxml.jackson.databind.a[] aVarArr2, m[] mVarArr) {
        this.f9550a = gVarArr == null ? f9545f : gVarArr;
        this.f9551b = hVarArr == null ? f9549j : hVarArr;
        this.f9552c = aVarArr == null ? f9546g : aVarArr;
        this.f9553d = aVarArr2 == null ? f9547h : aVarArr2;
        this.f9554e = mVarArr == null ? f9548i : mVarArr;
    }
}
