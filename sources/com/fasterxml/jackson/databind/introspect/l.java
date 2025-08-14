package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

public abstract class l implements c, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final m f10114a;

    /* renamed from: b  reason: collision with root package name */
    protected transient JsonFormat.Value f10115b;

    /* renamed from: c  reason: collision with root package name */
    protected transient List<n> f10116c;

    protected l(m mVar) {
        this.f10114a = mVar == null ? m.f10173j : mVar;
    }

    public List<n> b(e<?> eVar) {
        List<n> list = this.f10116c;
        if (list == null) {
            AnnotationIntrospector g10 = eVar.g();
            if (g10 != null) {
                list = g10.C(a());
            }
            if (list == null) {
                list = Collections.emptyList();
            }
            this.f10116c = list;
        }
        return list;
    }

    public JsonFormat.Value c(e<?> eVar, Class<?> cls) {
        d a10;
        JsonFormat.Value value = this.f10115b;
        if (value == null) {
            JsonFormat.Value o10 = eVar.o(cls);
            value = null;
            AnnotationIntrospector g10 = eVar.g();
            if (!(g10 == null || (a10 = a()) == null)) {
                value = g10.m(a10);
            }
            if (o10 != null) {
                if (value != null) {
                    o10 = o10.m(value);
                }
                value = o10;
            } else if (value == null) {
                value = c.N;
            }
            this.f10115b = value;
        }
        return value;
    }

    public boolean e() {
        return this.f10114a.e();
    }

    public n.b g(e<?> eVar, Class<?> cls) {
        AnnotationIntrospector g10 = eVar.g();
        d a10 = a();
        if (a10 == null) {
            return eVar.p(cls);
        }
        n.b l10 = eVar.l(cls, a10.e());
        if (g10 == null) {
            return l10;
        }
        n.b H = g10.H(a10);
        if (l10 == null) {
            return H;
        }
        return l10.m(H);
    }

    public m getMetadata() {
        return this.f10114a;
    }

    protected l(l lVar) {
        this.f10114a = lVar.f10114a;
        this.f10115b = lVar.f10115b;
    }
}
