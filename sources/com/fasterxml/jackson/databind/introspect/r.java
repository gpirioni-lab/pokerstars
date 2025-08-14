package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

public class r extends d {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final Class<?> f10131c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f10132d;

    /* renamed from: e  reason: collision with root package name */
    protected final String f10133e;

    public r(q qVar, Class<?> cls, String str, JavaType javaType) {
        super(qVar, (AnnotationMap) null);
        this.f10131c = cls;
        this.f10132d = javaType;
        this.f10133e = str;
    }

    public String d() {
        return this.f10133e;
    }

    public Class<?> e() {
        return this.f10132d.p();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!ClassUtil.F(obj, getClass())) {
            return false;
        }
        r rVar = (r) obj;
        if (rVar.f10131c != this.f10131c || !rVar.f10133e.equals(this.f10133e)) {
            return false;
        }
        return true;
    }

    public JavaType f() {
        return this.f10132d;
    }

    public int hashCode() {
        return this.f10133e.hashCode();
    }

    public Class<?> k() {
        return this.f10131c;
    }

    public Member m() {
        return null;
    }

    public Object n(Object obj) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot get virtual property '" + this.f10133e + "'");
    }

    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        throw new IllegalArgumentException("Cannot set virtual property '" + this.f10133e + "'");
    }

    public a p(AnnotationMap annotationMap) {
        return this;
    }

    /* renamed from: q */
    public Field b() {
        return null;
    }

    public String toString() {
        return "[virtual " + l() + "]";
    }
}
