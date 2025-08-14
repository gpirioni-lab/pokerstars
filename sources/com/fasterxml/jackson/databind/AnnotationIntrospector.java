package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonSetter;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.annotation.q;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.n;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.m;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import r6.e;
import r6.f;

public abstract class AnnotationIntrospector implements Serializable {

    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private final C0130a f9387a;

        /* renamed from: b  reason: collision with root package name */
        private final String f9388b;

        /* renamed from: com.fasterxml.jackson.databind.AnnotationIntrospector$a$a  reason: collision with other inner class name */
        public enum C0130a {
            MANAGED_REFERENCE,
            BACK_REFERENCE
        }

        public a(C0130a aVar, String str) {
            this.f9387a = aVar;
            this.f9388b = str;
        }

        public static a a(String str) {
            return new a(C0130a.BACK_REFERENCE, str);
        }

        public static a e(String str) {
            return new a(C0130a.MANAGED_REFERENCE, str);
        }

        public String b() {
            return this.f9388b;
        }

        public boolean c() {
            return this.f9387a == C0130a.BACK_REFERENCE;
        }

        public boolean d() {
            return this.f9387a == C0130a.MANAGED_REFERENCE;
        }
    }

    public static AnnotationIntrospector l0() {
        return n.f10120a;
    }

    public e.a A(AnnotatedClass annotatedClass) {
        return null;
    }

    public q.a B(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public List<n> C(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> D(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        return null;
    }

    public String E(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public String F(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public JsonIgnoreProperties.Value G(com.fasterxml.jackson.databind.introspect.a aVar) {
        return JsonIgnoreProperties.Value.b();
    }

    public n.b H(com.fasterxml.jackson.databind.introspect.a aVar) {
        return n.b.c();
    }

    public Integer I(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> J(com.fasterxml.jackson.databind.cfg.e<?> eVar, d dVar, JavaType javaType) {
        return null;
    }

    public a K(d dVar) {
        return null;
    }

    public n L(AnnotatedClass annotatedClass) {
        return null;
    }

    public Object M(d dVar) {
        return null;
    }

    public Object N(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public String[] O(AnnotatedClass annotatedClass) {
        return null;
    }

    public Boolean P(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public f.b Q(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Object R(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public JsonSetter.Value S(com.fasterxml.jackson.databind.introspect.a aVar) {
        return JsonSetter.Value.b();
    }

    public List<com.fasterxml.jackson.databind.jsontype.a> T(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public String U(AnnotatedClass annotatedClass) {
        return null;
    }

    public com.fasterxml.jackson.databind.jsontype.e<?> V(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, JavaType javaType) {
        return null;
    }

    public m W(d dVar) {
        return null;
    }

    public Object X(AnnotatedClass annotatedClass) {
        return null;
    }

    public Class<?>[] Y(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public n Z(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    /* access modifiers changed from: protected */
    public <A extends Annotation> A _findAnnotation(com.fasterxml.jackson.databind.introspect.a aVar, Class<A> cls) {
        return aVar.c(cls);
    }

    /* access modifiers changed from: protected */
    public boolean _hasAnnotation(com.fasterxml.jackson.databind.introspect.a aVar, Class<? extends Annotation> cls) {
        return aVar.g(cls);
    }

    /* access modifiers changed from: protected */
    public boolean _hasOneOf(com.fasterxml.jackson.databind.introspect.a aVar, Class<? extends Annotation>[] clsArr) {
        return aVar.h(clsArr);
    }

    public void a(com.fasterxml.jackson.databind.cfg.e<?> eVar, AnnotatedClass annotatedClass, List<BeanPropertyWriter> list) {
    }

    public Boolean a0(com.fasterxml.jackson.databind.introspect.a aVar) {
        if (!(aVar instanceof com.fasterxml.jackson.databind.introspect.e) || !b0((com.fasterxml.jackson.databind.introspect.e) aVar)) {
            return null;
        }
        return Boolean.TRUE;
    }

    public VisibilityChecker<?> b(AnnotatedClass annotatedClass, VisibilityChecker<?> visibilityChecker) {
        return visibilityChecker;
    }

    @Deprecated
    public boolean b0(com.fasterxml.jackson.databind.introspect.e eVar) {
        return false;
    }

    public Object c(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Boolean c0(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Object d(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Boolean d0(com.fasterxml.jackson.databind.introspect.a aVar) {
        if (!(aVar instanceof com.fasterxml.jackson.databind.introspect.e) || !e0((com.fasterxml.jackson.databind.introspect.e) aVar)) {
            return null;
        }
        return Boolean.TRUE;
    }

    public f.a e(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.a aVar) {
        if (!f0(aVar)) {
            return null;
        }
        f.a f10 = f(aVar);
        if (f10 == null) {
            return f.a.DEFAULT;
        }
        return f10;
    }

    @Deprecated
    public boolean e0(com.fasterxml.jackson.databind.introspect.e eVar) {
        return false;
    }

    @Deprecated
    public f.a f(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    @Deprecated
    public boolean f0(com.fasterxml.jackson.databind.introspect.a aVar) {
        return false;
    }

    public Enum<?> g(Class<Enum<?>> cls) {
        return null;
    }

    public boolean g0(d dVar) {
        return false;
    }

    public Object h(d dVar) {
        return null;
    }

    public Boolean h0(d dVar) {
        return null;
    }

    public Object i(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public boolean i0(Annotation annotation) {
        return false;
    }

    public Object j(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Boolean j0(AnnotatedClass annotatedClass) {
        return null;
    }

    public String[] k(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        return strArr;
    }

    public Boolean k0(d dVar) {
        return null;
    }

    public Object l(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public JsonFormat.Value m(com.fasterxml.jackson.databind.introspect.a aVar) {
        return JsonFormat.Value.a();
    }

    public JavaType m0(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.a aVar, JavaType javaType) throws JsonMappingException {
        return javaType;
    }

    public String n(d dVar) {
        return null;
    }

    public JavaType n0(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.a aVar, JavaType javaType) throws JsonMappingException {
        return javaType;
    }

    public JacksonInject.Value o(d dVar) {
        Object p10 = p(dVar);
        if (p10 != null) {
            return JacksonInject.Value.b(p10);
        }
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.e o0(com.fasterxml.jackson.databind.cfg.e<?> eVar, com.fasterxml.jackson.databind.introspect.e eVar2, com.fasterxml.jackson.databind.introspect.e eVar3) {
        return null;
    }

    @Deprecated
    public Object p(d dVar) {
        return null;
    }

    public Object q(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Object r(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Boolean s(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public n t(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public n u(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public Object v(AnnotatedClass annotatedClass) {
        return null;
    }

    public Object w(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public o x(com.fasterxml.jackson.databind.introspect.a aVar) {
        return null;
    }

    public o y(com.fasterxml.jackson.databind.introspect.a aVar, o oVar) {
        return oVar;
    }

    public Class<?> z(AnnotatedClass annotatedClass) {
        return null;
    }
}
