package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.c0;
import com.fasterxml.jackson.databind.introspect.d;
import java.io.Serializable;

public class m implements Serializable {

    /* renamed from: h  reason: collision with root package name */
    public static final m f10171h = new m(Boolean.TRUE, (String) null, (Integer) null, (String) null, (a) null, (c0) null, (c0) null);

    /* renamed from: i  reason: collision with root package name */
    public static final m f10172i = new m(Boolean.FALSE, (String) null, (Integer) null, (String) null, (a) null, (c0) null, (c0) null);

    /* renamed from: j  reason: collision with root package name */
    public static final m f10173j = new m((Boolean) null, (String) null, (Integer) null, (String) null, (a) null, (c0) null, (c0) null);
    private static final long serialVersionUID = -1;

    /* renamed from: a  reason: collision with root package name */
    protected final Boolean f10174a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f10175b;

    /* renamed from: c  reason: collision with root package name */
    protected final Integer f10176c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f10177d;

    /* renamed from: e  reason: collision with root package name */
    protected final transient a f10178e;

    /* renamed from: f  reason: collision with root package name */
    protected c0 f10179f;

    /* renamed from: g  reason: collision with root package name */
    protected c0 f10180g;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final d f10181a;

        /* renamed from: b  reason: collision with root package name */
        public final boolean f10182b;

        protected a(d dVar, boolean z10) {
            this.f10181a = dVar;
            this.f10182b = z10;
        }

        public static a a(d dVar) {
            return new a(dVar, true);
        }

        public static a b(d dVar) {
            return new a(dVar, false);
        }

        public static a c(d dVar) {
            return new a(dVar, false);
        }
    }

    protected m(Boolean bool, String str, Integer num, String str2, a aVar, c0 c0Var, c0 c0Var2) {
        this.f10174a = bool;
        this.f10175b = str;
        this.f10176c = num;
        this.f10177d = (str2 == null || str2.isEmpty()) ? null : str2;
        this.f10178e = aVar;
        this.f10179f = c0Var;
        this.f10180g = c0Var2;
    }

    public static m a(Boolean bool, String str, Integer num, String str2) {
        if (str != null || num != null || str2 != null) {
            return new m(bool, str, num, str2, (a) null, (c0) null, (c0) null);
        }
        if (bool == null) {
            return f10173j;
        }
        if (bool.booleanValue()) {
            return f10171h;
        }
        return f10172i;
    }

    public c0 b() {
        return this.f10180g;
    }

    public a c() {
        return this.f10178e;
    }

    public c0 d() {
        return this.f10179f;
    }

    public boolean e() {
        Boolean bool = this.f10174a;
        return bool != null && bool.booleanValue();
    }

    public m f(String str) {
        return new m(this.f10174a, str, this.f10176c, this.f10177d, this.f10178e, this.f10179f, this.f10180g);
    }

    public m g(a aVar) {
        return new m(this.f10174a, this.f10175b, this.f10176c, this.f10177d, aVar, this.f10179f, this.f10180g);
    }

    public m h(c0 c0Var, c0 c0Var2) {
        return new m(this.f10174a, this.f10175b, this.f10176c, this.f10177d, this.f10178e, c0Var, c0Var2);
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        if (this.f10175b != null || this.f10176c != null || this.f10177d != null || this.f10178e != null || this.f10179f != null || this.f10180g != null) {
            return this;
        }
        Boolean bool = this.f10174a;
        if (bool == null) {
            return f10173j;
        }
        if (bool.booleanValue()) {
            return f10171h;
        }
        return f10172i;
    }
}
