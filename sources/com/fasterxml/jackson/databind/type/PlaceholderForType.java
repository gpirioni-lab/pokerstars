package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;

public class PlaceholderForType extends TypeBase {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected final int f10473l;

    /* renamed from: m  reason: collision with root package name */
    protected JavaType f10474m;

    public PlaceholderForType(int i10) {
        super(Object.class, c.h(), TypeFactory.q(), (JavaType[]) null, 1, (Object) null, (Object) null, false);
        this.f10473l = i10;
    }

    private <T> T _unsupported() {
        throw new UnsupportedOperationException("Operation should not be attempted on " + getClass().getName());
    }

    public boolean C() {
        return false;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return (JavaType) _unsupported();
    }

    public JavaType O(JavaType javaType) {
        return (JavaType) _unsupported();
    }

    public JavaType P(Object obj) {
        return (JavaType) _unsupported();
    }

    public JavaType Q(Object obj) {
        return (JavaType) _unsupported();
    }

    public JavaType S() {
        return (JavaType) _unsupported();
    }

    public JavaType T(Object obj) {
        return (JavaType) _unsupported();
    }

    public JavaType U(Object obj) {
        return (JavaType) _unsupported();
    }

    /* access modifiers changed from: protected */
    public String V() {
        return toString();
    }

    public JavaType W() {
        return this.f10474m;
    }

    public void X(JavaType javaType) {
        this.f10474m = javaType;
    }

    public StringBuilder Y(StringBuilder sb2) {
        sb2.append('$');
        sb2.append(this.f10473l + 1);
        return sb2;
    }

    /* access modifiers changed from: protected */
    public JavaType _narrow(Class<?> cls) {
        return (JavaType) _unsupported();
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public StringBuilder m(StringBuilder sb2) {
        return Y(sb2);
    }

    public String toString() {
        return Y(new StringBuilder()).toString();
    }
}
