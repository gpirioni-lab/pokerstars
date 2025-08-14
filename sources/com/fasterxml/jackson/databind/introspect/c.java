package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;

public final class c extends d {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final transient Field f10084c;

    /* renamed from: d  reason: collision with root package name */
    protected a f10085d;

    private static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected Class<?> f10086a;

        /* renamed from: b  reason: collision with root package name */
        protected String f10087b;

        public a(Field field) {
            this.f10086a = field.getDeclaringClass();
            this.f10087b = field.getName();
        }
    }

    public c(q qVar, Field field, AnnotationMap annotationMap) {
        super(qVar, annotationMap);
        this.f10084c = field;
    }

    public String d() {
        return this.f10084c.getName();
    }

    public Class<?> e() {
        return this.f10084c.getType();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ClassUtil.F(obj, c.class) && ((c) obj).f10084c == this.f10084c;
    }

    public JavaType f() {
        return this.f10088a.a(this.f10084c.getGenericType());
    }

    public int hashCode() {
        return this.f10084c.getName().hashCode();
    }

    public Class<?> k() {
        return this.f10084c.getDeclaringClass();
    }

    public Member m() {
        return this.f10084c;
    }

    public Object n(Object obj) throws IllegalArgumentException {
        try {
            return this.f10084c.get(obj);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Failed to getValue() for field " + l() + ": " + e10.getMessage(), e10);
        }
    }

    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        try {
            this.f10084c.set(obj, obj2);
        } catch (IllegalAccessException e10) {
            throw new IllegalArgumentException("Failed to setValue() for field " + l() + ": " + e10.getMessage(), e10);
        }
    }

    /* renamed from: q */
    public Field b() {
        return this.f10084c;
    }

    public int r() {
        return this.f10084c.getModifiers();
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        a aVar = this.f10085d;
        Class<?> cls = aVar.f10086a;
        try {
            Field declaredField = cls.getDeclaredField(aVar.f10087b);
            if (!declaredField.isAccessible()) {
                ClassUtil.c(declaredField, false);
            }
            return new c((q) null, declaredField, (AnnotationMap) null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + this.f10085d.f10087b + "' from Class '" + cls.getName());
        }
    }

    public boolean s() {
        return Modifier.isTransient(r());
    }

    /* renamed from: t */
    public c p(AnnotationMap annotationMap) {
        return new c(this.f10088a, this.f10084c, annotationMap);
    }

    public String toString() {
        return "[field " + l() + "]";
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        return new c(new a(this.f10084c));
    }

    protected c(a aVar) {
        super((q) null, (AnnotationMap) null);
        this.f10084c = null;
        this.f10085d = aVar;
    }
}
