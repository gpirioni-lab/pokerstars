package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.type.c;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.List;
import q6.a;

public abstract class JavaType extends a implements Serializable, Type {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Class<?> f9407a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f9408b;

    /* renamed from: c  reason: collision with root package name */
    protected final Object f9409c;

    /* renamed from: d  reason: collision with root package name */
    protected final Object f9410d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f9411e;

    protected JavaType(Class<?> cls, int i10, Object obj, Object obj2, boolean z10) {
        this.f9407a = cls;
        this.f9408b = cls.getName().hashCode() + i10;
        this.f9409c = obj;
        this.f9410d = obj2;
        this.f9411e = z10;
    }

    public boolean A() {
        return false;
    }

    public boolean B() {
        if ((this.f9407a.getModifiers() & 1536) == 0) {
            return true;
        }
        return this.f9407a.isPrimitive();
    }

    public abstract boolean C();

    public final boolean D() {
        return this.f9407a.isEnum();
    }

    public final boolean E() {
        return Modifier.isFinal(this.f9407a.getModifiers());
    }

    public final boolean F() {
        return this.f9407a.isInterface();
    }

    public final boolean G() {
        return this.f9407a == Object.class;
    }

    public boolean H() {
        return false;
    }

    public final boolean I() {
        return this.f9407a.isPrimitive();
    }

    public boolean J() {
        return Throwable.class.isAssignableFrom(this.f9407a);
    }

    public final boolean K(Class<?> cls) {
        Class<?> cls2 = this.f9407a;
        return cls2 == cls || cls.isAssignableFrom(cls2);
    }

    public final boolean L(Class<?> cls) {
        Class<?> cls2 = this.f9407a;
        return cls2 == cls || cls2.isAssignableFrom(cls);
    }

    public abstract JavaType M(Class<?> cls, c cVar, JavaType javaType, JavaType[] javaTypeArr);

    public final boolean N() {
        return this.f9411e;
    }

    public abstract JavaType O(JavaType javaType);

    public abstract JavaType P(Object obj);

    public abstract JavaType Q(Object obj);

    public JavaType R(JavaType javaType) {
        JavaType javaType2;
        Object s10 = javaType.s();
        if (s10 != this.f9410d) {
            javaType2 = T(s10);
        } else {
            javaType2 = this;
        }
        Object t10 = javaType.t();
        if (t10 != this.f9409c) {
            return javaType2.U(t10);
        }
        return javaType2;
    }

    public abstract JavaType S();

    public abstract JavaType T(Object obj);

    public abstract JavaType U(Object obj);

    /* access modifiers changed from: protected */
    @Deprecated
    public abstract JavaType _narrow(Class<?> cls);

    public abstract boolean equals(Object obj);

    public abstract JavaType f(int i10);

    public abstract int g();

    public JavaType h(int i10) {
        JavaType f10 = f(i10);
        if (f10 == null) {
            return TypeFactory.q();
        }
        return f10;
    }

    public final int hashCode() {
        return this.f9408b;
    }

    public abstract JavaType i(Class<?> cls);

    public abstract c j();

    public JavaType k() {
        return null;
    }

    public String l() {
        StringBuilder sb2 = new StringBuilder(40);
        m(sb2);
        return sb2.toString();
    }

    public abstract StringBuilder m(StringBuilder sb2);

    public abstract List<JavaType> n();

    public JavaType o() {
        return null;
    }

    public final Class<?> p() {
        return this.f9407a;
    }

    /* renamed from: q */
    public JavaType a() {
        return null;
    }

    public abstract JavaType r();

    public <T> T s() {
        return this.f9410d;
    }

    public <T> T t() {
        return this.f9409c;
    }

    public abstract String toString();

    public boolean u() {
        return true;
    }

    public boolean v() {
        return g() > 0;
    }

    public boolean w() {
        return (this.f9410d == null && this.f9409c == null) ? false : true;
    }

    public final boolean x(Class<?> cls) {
        return this.f9407a == cls;
    }

    public boolean y() {
        return Modifier.isAbstract(this.f9407a.getModifiers());
    }

    public boolean z() {
        return false;
    }
}
