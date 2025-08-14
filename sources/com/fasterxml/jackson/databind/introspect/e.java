package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

public final class e extends h {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final transient Method f10090d;

    /* renamed from: e  reason: collision with root package name */
    protected Class<?>[] f10091e;

    /* renamed from: f  reason: collision with root package name */
    protected a f10092f;

    private static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected Class<?> f10093a;

        /* renamed from: b  reason: collision with root package name */
        protected String f10094b;

        /* renamed from: c  reason: collision with root package name */
        protected Class<?>[] f10095c;

        public a(Method method) {
            this.f10093a = method.getDeclaringClass();
            this.f10094b = method.getName();
            this.f10095c = method.getParameterTypes();
        }
    }

    public e(q qVar, Method method, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(qVar, annotationMap, annotationMapArr);
        if (method != null) {
            this.f10090d = method;
            return;
        }
        throw new IllegalArgumentException("Cannot construct AnnotatedMethod with null Method");
    }

    /* renamed from: A */
    public Method b() {
        return this.f10090d;
    }

    /* renamed from: B */
    public Method m() {
        return this.f10090d;
    }

    public Class<?>[] C() {
        if (this.f10091e == null) {
            this.f10091e = this.f10090d.getParameterTypes();
        }
        return this.f10091e;
    }

    public Class<?> D() {
        return this.f10090d.getReturnType();
    }

    public boolean E() {
        Class<?> D = D();
        if (D == Void.TYPE || D == Void.class) {
            return false;
        }
        return true;
    }

    /* renamed from: F */
    public e p(AnnotationMap annotationMap) {
        return new e(this.f10088a, this.f10090d, annotationMap, this.f10100c);
    }

    public String d() {
        return this.f10090d.getName();
    }

    public Class<?> e() {
        return this.f10090d.getReturnType();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ClassUtil.F(obj, e.class) && ((e) obj).f10090d == this.f10090d;
    }

    public JavaType f() {
        return this.f10088a.a(this.f10090d.getGenericReturnType());
    }

    public int hashCode() {
        return this.f10090d.getName().hashCode();
    }

    public Class<?> k() {
        return this.f10090d.getDeclaringClass();
    }

    public String l() {
        return String.format("%s(%d params)", new Object[]{super.l(), Integer.valueOf(v())});
    }

    public Object n(Object obj) throws IllegalArgumentException {
        try {
            return this.f10090d.invoke(obj, (Object[]) null);
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new IllegalArgumentException("Failed to getValue() with method " + l() + ": " + e10.getMessage(), e10);
        }
    }

    public void o(Object obj, Object obj2) throws IllegalArgumentException {
        try {
            this.f10090d.invoke(obj, new Object[]{obj2});
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new IllegalArgumentException("Failed to setValue() with method " + l() + ": " + e10.getMessage(), e10);
        }
    }

    public final Object q() throws Exception {
        return this.f10090d.invoke((Object) null, new Object[0]);
    }

    public final Object r(Object[] objArr) throws Exception {
        return this.f10090d.invoke((Object) null, objArr);
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        a aVar = this.f10092f;
        Class<?> cls = aVar.f10093a;
        try {
            Method declaredMethod = cls.getDeclaredMethod(aVar.f10094b, aVar.f10095c);
            if (!declaredMethod.isAccessible()) {
                ClassUtil.c(declaredMethod, false);
            }
            return new e((q) null, declaredMethod, (AnnotationMap) null, (AnnotationMap[]) null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find method '" + this.f10092f.f10094b + "' from Class '" + cls.getName());
        }
    }

    public final Object s(Object obj) throws Exception {
        return this.f10090d.invoke((Object) null, new Object[]{obj});
    }

    public String toString() {
        return "[method " + l() + "]";
    }

    public int v() {
        return C().length;
    }

    public JavaType w(int i10) {
        Type[] genericParameterTypes = this.f10090d.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f10088a.a(genericParameterTypes[i10]);
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        return new e(new a(this.f10090d));
    }

    public Class<?> x(int i10) {
        Class<?>[] C = C();
        if (i10 >= C.length) {
            return null;
        }
        return C[i10];
    }

    public final Object z(Object obj, Object... objArr) throws Exception {
        return this.f10090d.invoke(obj, objArr);
    }

    protected e(a aVar) {
        super((q) null, (AnnotationMap) null, (AnnotationMap[]) null);
        this.f10090d = null;
        this.f10092f = aVar;
    }
}
