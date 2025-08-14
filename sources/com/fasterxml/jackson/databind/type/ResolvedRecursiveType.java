package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class ResolvedRecursiveType extends TypeBase {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected JavaType f10477l;

    public ResolvedRecursiveType(Class<?> cls, c cVar) {
        super(cls, cVar, (JavaType) null, (JavaType[]) null, 0, (Object) null, (Object) null, false);
    }

    public boolean C() {
        return false;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return null;
    }

    public JavaType O(JavaType javaType) {
        return this;
    }

    public JavaType P(Object obj) {
        return this;
    }

    public JavaType Q(Object obj) {
        return this;
    }

    public JavaType S() {
        return this;
    }

    public JavaType T(Object obj) {
        return this;
    }

    public JavaType U(Object obj) {
        return this;
    }

    public JavaType W() {
        return this.f10477l;
    }

    public void X(JavaType javaType) {
        if (this.f10477l == null) {
            this.f10477l = javaType;
            return;
        }
        throw new IllegalStateException("Trying to re-set self reference; old value = " + this.f10477l + ", new = " + javaType);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return this;
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public StringBuilder m(StringBuilder sb2) {
        return this.f10477l.m(sb2);
    }

    public JavaType r() {
        JavaType javaType = this.f10477l;
        if (javaType != null) {
            return javaType.r();
        }
        return super.r();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("[recursive type; ");
        JavaType javaType = this.f10477l;
        if (javaType == null) {
            sb2.append("UNRESOLVED");
        } else {
            sb2.append(javaType.p().getName());
        }
        return sb2.toString();
    }
}
