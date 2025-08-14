package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Serializable;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Type;

public final class b extends h {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final Constructor<?> f10080d;

    /* renamed from: e  reason: collision with root package name */
    protected a f10081e;

    private static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected Class<?> f10082a;

        /* renamed from: b  reason: collision with root package name */
        protected Class<?>[] f10083b;

        public a(Constructor<?> constructor) {
            this.f10082a = constructor.getDeclaringClass();
            this.f10083b = constructor.getParameterTypes();
        }
    }

    public b(q qVar, Constructor<?> constructor, AnnotationMap annotationMap, AnnotationMap[] annotationMapArr) {
        super(qVar, annotationMap, annotationMapArr);
        if (constructor != null) {
            this.f10080d = constructor;
            return;
        }
        throw new IllegalArgumentException("Null constructor not allowed");
    }

    /* renamed from: A */
    public b p(AnnotationMap annotationMap) {
        return new b(this.f10088a, this.f10080d, annotationMap, this.f10100c);
    }

    public String d() {
        return this.f10080d.getName();
    }

    public Class<?> e() {
        return this.f10080d.getDeclaringClass();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return ClassUtil.F(obj, b.class) && ((b) obj).f10080d == this.f10080d;
    }

    public JavaType f() {
        return this.f10088a.a(e());
    }

    public int hashCode() {
        return this.f10080d.getName().hashCode();
    }

    public Class<?> k() {
        return this.f10080d.getDeclaringClass();
    }

    public Member m() {
        return this.f10080d;
    }

    public Object n(Object obj) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call getValue() on constructor of " + k().getName());
    }

    public void o(Object obj, Object obj2) throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Cannot call setValue() on constructor of " + k().getName());
    }

    public final Object q() throws Exception {
        return this.f10080d.newInstance(new Object[0]);
    }

    public final Object r(Object[] objArr) throws Exception {
        return this.f10080d.newInstance(objArr);
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        a aVar = this.f10081e;
        Class<?> cls = aVar.f10082a;
        try {
            Constructor<?> declaredConstructor = cls.getDeclaredConstructor(aVar.f10083b);
            if (!declaredConstructor.isAccessible()) {
                ClassUtil.c(declaredConstructor, false);
            }
            return new b((q) null, declaredConstructor, (AnnotationMap) null, (AnnotationMap[]) null);
        } catch (Exception unused) {
            throw new IllegalArgumentException("Could not find constructor with " + this.f10081e.f10083b.length + " args from Class '" + cls.getName());
        }
    }

    public final Object s(Object obj) throws Exception {
        return this.f10080d.newInstance(new Object[]{obj});
    }

    public String toString() {
        return "[constructor for " + d() + ", annotations: " + this.f10089b + "]";
    }

    public int v() {
        return this.f10080d.getParameterTypes().length;
    }

    public JavaType w(int i10) {
        Type[] genericParameterTypes = this.f10080d.getGenericParameterTypes();
        if (i10 >= genericParameterTypes.length) {
            return null;
        }
        return this.f10088a.a(genericParameterTypes[i10]);
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        return new b(new a(this.f10080d));
    }

    public Class<?> x(int i10) {
        Class<?>[] parameterTypes = this.f10080d.getParameterTypes();
        if (i10 >= parameterTypes.length) {
            return null;
        }
        return parameterTypes[i10];
    }

    /* renamed from: z */
    public Constructor<?> b() {
        return this.f10080d;
    }

    protected b(a aVar) {
        super((q) null, (AnnotationMap) null, (AnnotationMap[]) null);
        this.f10080d = null;
        this.f10081e = aVar;
    }
}
