package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.k;
import com.fasterxml.jackson.databind.type.c;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.b;
import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

public class AnnotatedClassResolver {

    /* renamed from: h  reason: collision with root package name */
    private static final b f9982h = i.d();

    /* renamed from: a  reason: collision with root package name */
    private final e<?> f9983a;

    /* renamed from: b  reason: collision with root package name */
    private final AnnotationIntrospector f9984b;

    /* renamed from: c  reason: collision with root package name */
    private final k.a f9985c;

    /* renamed from: d  reason: collision with root package name */
    private final c f9986d;

    /* renamed from: e  reason: collision with root package name */
    private final JavaType f9987e;

    /* renamed from: f  reason: collision with root package name */
    private final Class<?> f9988f;

    /* renamed from: g  reason: collision with root package name */
    private final Class<?> f9989g;

    AnnotatedClassResolver(e<?> eVar, JavaType javaType, k.a aVar) {
        this.f9983a = eVar;
        this.f9987e = javaType;
        Class<?> p10 = javaType.p();
        this.f9988f = p10;
        this.f9985c = aVar;
        this.f9986d = javaType.j();
        this.f9984b = eVar.B() ? eVar.g() : null;
        this.f9989g = eVar.a(p10);
    }

    private i _addAnnotationsIfNotPresent(i iVar, Annotation[] annotationArr) {
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                if (!iVar.f(annotation)) {
                    iVar = iVar.a(annotation);
                    if (this.f9984b.i0(annotation)) {
                        iVar = _addFromBundleIfNotPresent(iVar, annotation);
                    }
                }
            }
        }
        return iVar;
    }

    private i _addClassMixIns(i iVar, Class<?> cls, Class<?> cls2) {
        if (cls2 != null) {
            iVar = _addAnnotationsIfNotPresent(iVar, ClassUtil.l(cls2));
            for (Class<?> l10 : ClassUtil.t(cls2, cls, false)) {
                iVar = _addAnnotationsIfNotPresent(iVar, ClassUtil.l(l10));
            }
        }
        return iVar;
    }

    private i _addFromBundleIfNotPresent(i iVar, Annotation annotation) {
        for (Annotation annotation2 : ClassUtil.l(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !iVar.f(annotation2)) {
                iVar = iVar.a(annotation2);
                if (this.f9984b.i0(annotation2)) {
                    iVar = _addFromBundleIfNotPresent(iVar, annotation2);
                }
            }
        }
        return iVar;
    }

    static AnnotatedClass a(e<?> eVar, Class<?> cls) {
        return new AnnotatedClass(cls);
    }

    static AnnotatedClass b(Class<?> cls) {
        return new AnnotatedClass(cls);
    }

    public static AnnotatedClass c(e<?> eVar, JavaType javaType, k.a aVar) {
        if (!javaType.z() || !j(eVar, javaType.p())) {
            return new AnnotatedClassResolver(eVar, javaType, aVar).e();
        }
        return a(eVar, javaType.p());
    }

    private b d(List<JavaType> list) {
        Class<Object> cls = Object.class;
        if (this.f9984b == null) {
            return f9982h;
        }
        i e10 = i.e();
        Class<?> cls2 = this.f9989g;
        if (cls2 != null) {
            e10 = _addClassMixIns(e10, this.f9988f, cls2);
        }
        i _addAnnotationsIfNotPresent = _addAnnotationsIfNotPresent(e10, ClassUtil.l(this.f9988f));
        for (JavaType next : list) {
            if (this.f9985c != null) {
                Class<?> p10 = next.p();
                _addAnnotationsIfNotPresent = _addClassMixIns(_addAnnotationsIfNotPresent, p10, this.f9985c.a(p10));
            }
            _addAnnotationsIfNotPresent = _addAnnotationsIfNotPresent(_addAnnotationsIfNotPresent, ClassUtil.l(next.p()));
        }
        k.a aVar = this.f9985c;
        if (aVar != null) {
            _addAnnotationsIfNotPresent = _addClassMixIns(_addAnnotationsIfNotPresent, cls, aVar.a(cls));
        }
        return _addAnnotationsIfNotPresent.c();
    }

    public static AnnotatedClass g(e<?> eVar, JavaType javaType, k.a aVar) {
        if (!javaType.z() || !j(eVar, javaType.p())) {
            return new AnnotatedClassResolver(eVar, javaType, aVar).f();
        }
        return a(eVar, javaType.p());
    }

    public static AnnotatedClass h(e<?> eVar, Class<?> cls) {
        return i(eVar, cls, eVar);
    }

    public static AnnotatedClass i(e<?> eVar, Class<?> cls, k.a aVar) {
        if (!cls.isArray() || !j(eVar, cls)) {
            return new AnnotatedClassResolver(eVar, cls, aVar).f();
        }
        return a(eVar, cls);
    }

    private static boolean j(e<?> eVar, Class<?> cls) {
        return eVar == null || eVar.a(cls) == null;
    }

    /* access modifiers changed from: package-private */
    public AnnotatedClass e() {
        List<JavaType> u10 = ClassUtil.u(this.f9987e, (Class<?>) null, false);
        return new AnnotatedClass(this.f9987e, this.f9988f, u10, this.f9989g, d(u10), this.f9986d, this.f9984b, this.f9985c, this.f9983a.y());
    }

    /* access modifiers changed from: package-private */
    public AnnotatedClass f() {
        List emptyList = Collections.emptyList();
        Class<?> cls = this.f9988f;
        Class<?> cls2 = this.f9989g;
        b d10 = d(emptyList);
        c cVar = this.f9986d;
        AnnotationIntrospector annotationIntrospector = this.f9984b;
        e<?> eVar = this.f9983a;
        return new AnnotatedClass((JavaType) null, cls, emptyList, cls2, d10, cVar, annotationIntrospector, eVar, eVar.y());
    }

    AnnotatedClassResolver(e<?> eVar, Class<?> cls, k.a aVar) {
        this.f9983a = eVar;
        AnnotationIntrospector annotationIntrospector = null;
        this.f9987e = null;
        this.f9988f = cls;
        this.f9985c = aVar;
        this.f9986d = c.h();
        if (eVar == null) {
            this.f9984b = null;
            this.f9989g = null;
            return;
        }
        this.f9984b = eVar.B() ? eVar.g() : annotationIntrospector;
        this.f9989g = eVar.a(cls);
    }
}
