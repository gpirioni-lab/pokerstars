package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;

public final class g extends d {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final h f10097c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f10098d;

    /* renamed from: e  reason: collision with root package name */
    protected final int f10099e;

    public g(h hVar, JavaType javaType, q qVar, AnnotationMap annotationMap, int i10) {
        super(qVar, annotationMap);
        this.f10097c = hVar;
        this.f10098d = javaType;
        this.f10099e = i10;
    }

    public AnnotatedElement b() {
        return null;
    }

    public String d() {
        return "";
    }

    public Class<?> e() {
        return this.f10098d.p();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.F(obj, g.class)) {
            return false;
        }
        g gVar = (g) obj;
        if (!gVar.f10097c.equals(this.f10097c) || gVar.f10099e != this.f10099e) {
            return false;
        }
        return true;
    }

    public JavaType f() {
        return this.f10098d;
    }

    public int hashCode() {
        return this.f10097c.hashCode() + this.f10099e;
    }

    public Class<?> k() {
        return this.f10097c.k();
    }

    public Member m() {
        return this.f10097c.m();
    }

    public Object n(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor parameter of " + k().getName());
    }

    public void o(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor parameter of " + k().getName());
    }

    public int q() {
        return this.f10099e;
    }

    public h r() {
        return this.f10097c;
    }

    /* renamed from: s */
    public g p(AnnotationMap annotationMap) {
        if (annotationMap == this.f10089b) {
            return this;
        }
        return this.f10097c.y(this.f10099e, annotationMap);
    }

    public String toString() {
        return "[parameter #" + q() + ", annotations: " + this.f10089b + "]";
    }
}
