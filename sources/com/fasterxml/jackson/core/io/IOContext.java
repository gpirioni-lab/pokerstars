package com.fasterxml.jackson.core.io;

import com.fasterxml.jackson.core.c;
import com.fasterxml.jackson.core.util.a;
import com.fasterxml.jackson.core.util.l;

public class IOContext {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f9121a;

    /* renamed from: b  reason: collision with root package name */
    protected c f9122b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f9123c;

    /* renamed from: d  reason: collision with root package name */
    protected final a f9124d;

    /* renamed from: e  reason: collision with root package name */
    protected byte[] f9125e;

    /* renamed from: f  reason: collision with root package name */
    protected byte[] f9126f;

    /* renamed from: g  reason: collision with root package name */
    protected byte[] f9127g;

    /* renamed from: h  reason: collision with root package name */
    protected char[] f9128h;

    /* renamed from: i  reason: collision with root package name */
    protected char[] f9129i;

    /* renamed from: j  reason: collision with root package name */
    protected char[] f9130j;

    public IOContext(a aVar, Object obj, boolean z10) {
        this.f9124d = aVar;
        this.f9121a = obj;
        this.f9123c = z10;
    }

    private IllegalArgumentException s() {
        return new IllegalArgumentException("Trying to release buffer smaller than original");
    }

    /* access modifiers changed from: protected */
    public final void _verifyAlloc(Object obj) {
        if (obj != null) {
            throw new IllegalStateException("Trying to call same allocXxx() method second time");
        }
    }

    /* access modifiers changed from: protected */
    public final void _verifyRelease(byte[] bArr, byte[] bArr2) {
        if (bArr != bArr2 && bArr.length < bArr2.length) {
            throw s();
        }
    }

    public byte[] a() {
        _verifyAlloc(this.f9127g);
        byte[] a10 = this.f9124d.a(3);
        this.f9127g = a10;
        return a10;
    }

    public char[] b() {
        _verifyAlloc(this.f9129i);
        char[] c10 = this.f9124d.c(1);
        this.f9129i = c10;
        return c10;
    }

    public char[] c(int i10) {
        _verifyAlloc(this.f9130j);
        char[] d10 = this.f9124d.d(3, i10);
        this.f9130j = d10;
        return d10;
    }

    public byte[] d() {
        _verifyAlloc(this.f9125e);
        byte[] a10 = this.f9124d.a(0);
        this.f9125e = a10;
        return a10;
    }

    public char[] e() {
        _verifyAlloc(this.f9128h);
        char[] c10 = this.f9124d.c(0);
        this.f9128h = c10;
        return c10;
    }

    public char[] f(int i10) {
        _verifyAlloc(this.f9128h);
        char[] d10 = this.f9124d.d(0, i10);
        this.f9128h = d10;
        return d10;
    }

    public byte[] g() {
        _verifyAlloc(this.f9126f);
        byte[] a10 = this.f9124d.a(1);
        this.f9126f = a10;
        return a10;
    }

    public l h() {
        return new l(this.f9124d);
    }

    public c i() {
        return this.f9122b;
    }

    public Object j() {
        return this.f9121a;
    }

    public boolean k() {
        return this.f9123c;
    }

    public void l(byte[] bArr) {
        if (bArr != null) {
            _verifyRelease(bArr, this.f9127g);
            this.f9127g = null;
            this.f9124d.i(3, bArr);
        }
    }

    public void m(char[] cArr) {
        if (cArr != null) {
            _verifyRelease(cArr, this.f9129i);
            this.f9129i = null;
            this.f9124d.j(1, cArr);
        }
    }

    public void n(char[] cArr) {
        if (cArr != null) {
            _verifyRelease(cArr, this.f9130j);
            this.f9130j = null;
            this.f9124d.j(3, cArr);
        }
    }

    public void o(byte[] bArr) {
        if (bArr != null) {
            _verifyRelease(bArr, this.f9125e);
            this.f9125e = null;
            this.f9124d.i(0, bArr);
        }
    }

    public void p(char[] cArr) {
        if (cArr != null) {
            _verifyRelease(cArr, this.f9128h);
            this.f9128h = null;
            this.f9124d.j(0, cArr);
        }
    }

    public void q(byte[] bArr) {
        if (bArr != null) {
            _verifyRelease(bArr, this.f9126f);
            this.f9126f = null;
            this.f9124d.i(1, bArr);
        }
    }

    public void r(c cVar) {
        this.f9122b = cVar;
    }

    /* access modifiers changed from: protected */
    public final void _verifyRelease(char[] cArr, char[] cArr2) {
        if (cArr != cArr2 && cArr.length < cArr2.length) {
            throw s();
        }
    }
}
