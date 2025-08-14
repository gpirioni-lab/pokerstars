package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.c;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collections;
import java.util.Iterator;

public class p extends j {

    /* renamed from: b  reason: collision with root package name */
    protected final AnnotationIntrospector f10644b;

    /* renamed from: c  reason: collision with root package name */
    protected final d f10645c;

    /* renamed from: d  reason: collision with root package name */
    protected final m f10646d;

    /* renamed from: e  reason: collision with root package name */
    protected final n f10647e;

    /* renamed from: f  reason: collision with root package name */
    protected final n.b f10648f;

    protected p(AnnotationIntrospector annotationIntrospector, d dVar, com.fasterxml.jackson.databind.n nVar, m mVar, n.b bVar) {
        this.f10644b = annotationIntrospector;
        this.f10645c = dVar;
        this.f10647e = nVar;
        this.f10646d = mVar == null ? m.f10172i : mVar;
        this.f10648f = bVar;
    }

    public static p L(e<?> eVar, d dVar, com.fasterxml.jackson.databind.n nVar) {
        return N(eVar, dVar, nVar, (m) null, j.f10113a);
    }

    public static p M(e<?> eVar, d dVar, com.fasterxml.jackson.databind.n nVar, m mVar, n.a aVar) {
        n.b bVar;
        if (aVar == null || aVar == n.a.USE_DEFAULTS) {
            bVar = j.f10113a;
        } else {
            bVar = n.b.a(aVar, (n.a) null);
        }
        return new p(eVar.g(), dVar, nVar, mVar, bVar);
    }

    public static p N(e<?> eVar, d dVar, com.fasterxml.jackson.databind.n nVar, m mVar, n.b bVar) {
        return new p(eVar.g(), dVar, nVar, mVar, bVar);
    }

    public JavaType A() {
        d dVar = this.f10645c;
        if (dVar == null) {
            return TypeFactory.q();
        }
        return dVar.f();
    }

    public Class<?> B() {
        d dVar = this.f10645c;
        if (dVar == null) {
            return Object.class;
        }
        return dVar.e();
    }

    public com.fasterxml.jackson.databind.introspect.e C() {
        d dVar = this.f10645c;
        if (!(dVar instanceof com.fasterxml.jackson.databind.introspect.e) || ((com.fasterxml.jackson.databind.introspect.e) dVar).v() != 1) {
            return null;
        }
        return (com.fasterxml.jackson.databind.introspect.e) this.f10645c;
    }

    public com.fasterxml.jackson.databind.n D() {
        d dVar;
        AnnotationIntrospector annotationIntrospector = this.f10644b;
        if (annotationIntrospector == null || (dVar = this.f10645c) == null) {
            return null;
        }
        return annotationIntrospector.Z(dVar);
    }

    public boolean E() {
        return this.f10645c instanceof g;
    }

    public boolean F() {
        return this.f10645c instanceof c;
    }

    public boolean G(com.fasterxml.jackson.databind.n nVar) {
        return this.f10647e.equals(nVar);
    }

    public boolean H() {
        return C() != null;
    }

    public boolean I() {
        return false;
    }

    public boolean J() {
        return false;
    }

    public com.fasterxml.jackson.databind.n d() {
        return this.f10647e;
    }

    public m getMetadata() {
        return this.f10646d;
    }

    public String getName() {
        return this.f10647e.c();
    }

    public n.b n() {
        return this.f10648f;
    }

    public g t() {
        d dVar = this.f10645c;
        if (dVar instanceof g) {
            return (g) dVar;
        }
        return null;
    }

    public Iterator<g> u() {
        g t10 = t();
        if (t10 == null) {
            return ClassUtil.j();
        }
        return Collections.singleton(t10).iterator();
    }

    public c v() {
        d dVar = this.f10645c;
        if (dVar instanceof c) {
            return (c) dVar;
        }
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.e w() {
        d dVar = this.f10645c;
        if (!(dVar instanceof com.fasterxml.jackson.databind.introspect.e) || ((com.fasterxml.jackson.databind.introspect.e) dVar).v() != 0) {
            return null;
        }
        return (com.fasterxml.jackson.databind.introspect.e) this.f10645c;
    }

    public d z() {
        return this.f10645c;
    }
}
