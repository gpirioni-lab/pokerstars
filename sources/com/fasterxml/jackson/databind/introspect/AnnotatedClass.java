package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.type.c;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.List;

public final class AnnotatedClass extends a implements q {

    /* renamed from: n  reason: collision with root package name */
    private static final a f9965n = new a((b) null, Collections.emptyList(), Collections.emptyList());

    /* renamed from: a  reason: collision with root package name */
    protected final JavaType f9966a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<?> f9967b;

    /* renamed from: c  reason: collision with root package name */
    protected final c f9968c;

    /* renamed from: d  reason: collision with root package name */
    protected final List<JavaType> f9969d;

    /* renamed from: e  reason: collision with root package name */
    protected final AnnotationIntrospector f9970e;

    /* renamed from: f  reason: collision with root package name */
    protected final TypeFactory f9971f;

    /* renamed from: g  reason: collision with root package name */
    protected final k.a f9972g;

    /* renamed from: h  reason: collision with root package name */
    protected final Class<?> f9973h;

    /* renamed from: i  reason: collision with root package name */
    protected final b f9974i;

    /* renamed from: j  reason: collision with root package name */
    protected a f9975j;

    /* renamed from: k  reason: collision with root package name */
    protected f f9976k;

    /* renamed from: l  reason: collision with root package name */
    protected List<c> f9977l;

    /* renamed from: m  reason: collision with root package name */
    protected transient Boolean f9978m;

    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final b f9979a;

        /* renamed from: b  reason: collision with root package name */
        public final List<b> f9980b;

        /* renamed from: c  reason: collision with root package name */
        public final List<e> f9981c;

        public a(b bVar, List<b> list, List<e> list2) {
            this.f9979a = bVar;
            this.f9980b = list;
            this.f9981c = list2;
        }
    }

    AnnotatedClass(JavaType javaType, Class<?> cls, List<JavaType> list, Class<?> cls2, b bVar, c cVar, AnnotationIntrospector annotationIntrospector, k.a aVar, TypeFactory typeFactory) {
        this.f9966a = javaType;
        this.f9967b = cls;
        this.f9969d = list;
        this.f9973h = cls2;
        this.f9974i = bVar;
        this.f9968c = cVar;
        this.f9970e = annotationIntrospector;
        this.f9972g = aVar;
        this.f9971f = typeFactory;
    }

    private final a _creators() {
        a aVar = this.f9975j;
        if (aVar == null) {
            JavaType javaType = this.f9966a;
            if (javaType == null) {
                aVar = f9965n;
            } else {
                aVar = AnnotatedCreatorCollector.j(this.f9970e, this, javaType, this.f9973h);
            }
            this.f9975j = aVar;
        }
        return aVar;
    }

    private final List<c> _fields() {
        List<c> list = this.f9977l;
        if (list == null) {
            JavaType javaType = this.f9966a;
            if (javaType == null) {
                list = Collections.emptyList();
            } else {
                list = AnnotatedFieldCollector.g(this.f9970e, this, this.f9972g, this.f9971f, javaType);
            }
            this.f9977l = list;
        }
        return list;
    }

    private final f _methods() {
        f fVar = this.f9976k;
        if (fVar == null) {
            JavaType javaType = this.f9966a;
            if (javaType == null) {
                fVar = new f();
            } else {
                fVar = AnnotatedMethodCollector.g(this.f9970e, this, this.f9972g, this.f9971f, javaType, this.f9969d, this.f9973h);
            }
            this.f9976k = fVar;
        }
        return fVar;
    }

    public JavaType a(Type type) {
        return this.f9971f.k(type, this.f9968c);
    }

    public <A extends Annotation> A c(Class<A> cls) {
        return this.f9974i.get(cls);
    }

    public String d() {
        return this.f9967b.getName();
    }

    public Class<?> e() {
        return this.f9967b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (ClassUtil.F(obj, AnnotatedClass.class) && ((AnnotatedClass) obj).f9967b == this.f9967b) {
            return true;
        }
        return false;
    }

    public JavaType f() {
        return this.f9966a;
    }

    public boolean g(Class<?> cls) {
        return this.f9974i.a(cls);
    }

    public boolean h(Class<? extends Annotation>[] clsArr) {
        return this.f9974i.b(clsArr);
    }

    public int hashCode() {
        return this.f9967b.getName().hashCode();
    }

    public Iterable<c> i() {
        return _fields();
    }

    public e j(String str, Class<?>[] clsArr) {
        return _methods().b(str, clsArr);
    }

    public Class<?> k() {
        return this.f9967b;
    }

    public b l() {
        return this.f9974i;
    }

    public List<b> m() {
        return _creators().f9980b;
    }

    public b n() {
        return _creators().f9979a;
    }

    public List<e> o() {
        return _creators().f9981c;
    }

    public boolean p() {
        return this.f9974i.size() > 0;
    }

    public boolean q() {
        Boolean bool = this.f9978m;
        if (bool == null) {
            bool = Boolean.valueOf(ClassUtil.M(this.f9967b));
            this.f9978m = bool;
        }
        return bool.booleanValue();
    }

    public Iterable<e> r() {
        return _methods();
    }

    public String toString() {
        return "[AnnotedClass " + this.f9967b.getName() + "]";
    }

    AnnotatedClass(Class<?> cls) {
        this.f9966a = null;
        this.f9967b = cls;
        this.f9969d = Collections.emptyList();
        this.f9973h = null;
        this.f9974i = i.d();
        this.f9968c = c.h();
        this.f9970e = null;
        this.f9972g = null;
        this.f9971f = null;
    }
}
