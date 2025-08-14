package com.fasterxml.jackson.core.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.b;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.j;
import com.fasterxml.jackson.core.k;
import java.io.IOException;

public class f extends JsonGenerator {

    /* renamed from: b  reason: collision with root package name */
    protected JsonGenerator f9359b;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f9360c;

    public j D() {
        return this.f9359b.D();
    }

    public JsonGenerator E(int i10, int i11) {
        this.f9359b.E(i10, i11);
        return this;
    }

    public JsonGenerator L(int i10, int i11) {
        this.f9359b.L(i10, i11);
        return this;
    }

    public void V(Object obj) {
        this.f9359b.V(obj);
    }

    @Deprecated
    public JsonGenerator W(int i10) {
        this.f9359b.W(i10);
        return this;
    }

    public JsonGenerator Y(j jVar) {
        this.f9359b.Y(jVar);
        return this;
    }

    public void Y0(Object obj) throws IOException {
        this.f9359b.Y0(obj);
    }

    public boolean a() {
        return this.f9359b.a();
    }

    public JsonGenerator a0(k kVar) {
        this.f9359b.a0(kVar);
        return this;
    }

    public boolean b() {
        return this.f9359b.b();
    }

    public void b0(b bVar) {
        this.f9359b.b0(bVar);
    }

    public void b1(long j10) throws IOException {
        this.f9359b.b1(j10);
    }

    public void c0(double[] dArr, int i10, int i11) throws IOException {
        this.f9359b.c0(dArr, i10, i11);
    }

    public void close() throws IOException {
        this.f9359b.close();
    }

    public boolean d() {
        return this.f9359b.d();
    }

    public void e1() throws IOException {
        throw null;
    }

    public void f0(int[] iArr, int i10, int i11) throws IOException {
        this.f9359b.f0(iArr, i10, i11);
    }

    public void flush() throws IOException {
        this.f9359b.flush();
    }

    public boolean g() {
        return this.f9359b.g();
    }

    public void g0(long[] jArr, int i10, int i11) throws IOException {
        this.f9359b.g0(jArr, i10, i11);
    }

    public JsonGenerator m(JsonGenerator.b bVar) {
        this.f9359b.m(bVar);
        return this;
    }

    public i p() {
        return this.f9359b.p();
    }

    public int u() {
        return this.f9359b.u();
    }

    public void writeObject(Object obj) throws IOException {
        if (this.f9360c) {
            this.f9359b.writeObject(obj);
        } else if (obj == null) {
            e1();
        } else {
            i p10 = p();
            if (p10 != null) {
                p10.a(this, obj);
            } else {
                _writeSimpleObject(obj);
            }
        }
    }
}
