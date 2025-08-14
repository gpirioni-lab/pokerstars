package com.fasterxml.jackson.databind.type;

import com.fasterxml.jackson.databind.JavaType;
import java.lang.reflect.Array;

public final class ArrayType extends TypeBase {
    private static final long serialVersionUID = 1;

    /* renamed from: l  reason: collision with root package name */
    protected final JavaType f10468l;

    /* renamed from: m  reason: collision with root package name */
    protected final Object f10469m;

    protected ArrayType(JavaType javaType, c cVar, Object obj, Object obj2, Object obj3, boolean z10) {
        super(obj.getClass(), cVar, (JavaType) null, (JavaType[]) null, javaType.hashCode(), obj2, obj3, z10);
        this.f10468l = javaType;
        this.f10469m = obj;
    }

    public static ArrayType W(JavaType javaType, c cVar) {
        return X(javaType, cVar, (Object) null, (Object) null);
    }

    public static ArrayType X(JavaType javaType, c cVar, Object obj, Object obj2) {
        return new ArrayType(javaType, cVar, Array.newInstance(javaType.p(), 0), obj, obj2, false);
    }

    private JavaType _reportUnsupported() {
        throw new UnsupportedOperationException("Cannot narrow or widen array types");
    }

    public boolean B() {
        return true;
    }

    public boolean C() {
        return true;
    }

    public JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr) {
        return null;
    }

    public JavaType O(JavaType javaType) {
        return new ArrayType(javaType, this.f10482h, Array.newInstance(javaType.p(), 0), this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: Y */
    public ArrayType P(Object obj) {
        if (obj == this.f10468l.s()) {
            return this;
        }
        return new ArrayType(this.f10468l.T(obj), this.f10482h, this.f10469m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* renamed from: Z */
    public ArrayType Q(Object obj) {
        if (obj == this.f10468l.t()) {
            return this;
        }
        return new ArrayType(this.f10468l.U(obj), this.f10482h, this.f10469m, this.f9409c, this.f9410d, this.f9411e);
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public JavaType _narrow(Class<?> cls) {
        return _reportUnsupported();
    }

    /* renamed from: a0 */
    public ArrayType S() {
        if (this.f9411e) {
            return this;
        }
        return new ArrayType(this.f10468l.S(), this.f10482h, this.f10469m, this.f9409c, this.f9410d, true);
    }

    /* renamed from: b0 */
    public ArrayType T(Object obj) {
        if (obj == this.f9410d) {
            return this;
        }
        return new ArrayType(this.f10468l, this.f10482h, this.f10469m, this.f9409c, obj, this.f9411e);
    }

    /* renamed from: c0 */
    public ArrayType U(Object obj) {
        if (obj == this.f9409c) {
            return this;
        }
        return new ArrayType(this.f10468l, this.f10482h, this.f10469m, obj, this.f9410d, this.f9411e);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == ArrayType.class) {
            return this.f10468l.equals(((ArrayType) obj).f10468l);
        }
        return false;
    }

    public JavaType k() {
        return this.f10468l;
    }

    public StringBuilder m(StringBuilder sb2) {
        sb2.append('[');
        return this.f10468l.m(sb2);
    }

    public String toString() {
        return "[array type, component type: " + this.f10468l + "]";
    }

    public boolean v() {
        return this.f10468l.v();
    }

    public boolean w() {
        return super.w() || this.f10468l.w();
    }

    public boolean y() {
        return false;
    }

    public boolean z() {
        return true;
    }
}
