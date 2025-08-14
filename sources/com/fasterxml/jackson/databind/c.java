package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.n;
import java.io.Serializable;

public interface c extends n {
    public static final JsonFormat.Value N = new JsonFormat.Value();
    public static final n.b U = n.b.c();

    public static class a implements c {
        public d a() {
            return null;
        }

        public JsonFormat.Value c(e<?> eVar, Class<?> cls) {
            return JsonFormat.Value.a();
        }

        public n d() {
            return n.f10199e;
        }

        public n.b g(e<?> eVar, Class<?> cls) {
            return null;
        }

        public m getMetadata() {
            return m.f10173j;
        }

        public String getName() {
            return "";
        }

        public JavaType getType() {
            return TypeFactory.q();
        }
    }

    public static class b implements c, Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        protected final n f9502a;

        /* renamed from: b  reason: collision with root package name */
        protected final JavaType f9503b;

        /* renamed from: c  reason: collision with root package name */
        protected final n f9504c;

        /* renamed from: d  reason: collision with root package name */
        protected final m f9505d;

        /* renamed from: e  reason: collision with root package name */
        protected final d f9506e;

        public b(n nVar, JavaType javaType, n nVar2, d dVar, m mVar) {
            this.f9502a = nVar;
            this.f9503b = javaType;
            this.f9504c = nVar2;
            this.f9505d = mVar;
            this.f9506e = dVar;
        }

        public d a() {
            return this.f9506e;
        }

        public n b() {
            return this.f9504c;
        }

        public JsonFormat.Value c(e<?> eVar, Class<?> cls) {
            d dVar;
            JsonFormat.Value m10;
            JsonFormat.Value o10 = eVar.o(cls);
            AnnotationIntrospector g10 = eVar.g();
            if (g10 == null || (dVar = this.f9506e) == null || (m10 = g10.m(dVar)) == null) {
                return o10;
            }
            return o10.m(m10);
        }

        public n d() {
            return this.f9502a;
        }

        public n.b g(e<?> eVar, Class<?> cls) {
            d dVar;
            n.b H;
            n.b l10 = eVar.l(cls, this.f9503b.p());
            AnnotationIntrospector g10 = eVar.g();
            if (g10 == null || (dVar = this.f9506e) == null || (H = g10.H(dVar)) == null) {
                return l10;
            }
            return l10.m(H);
        }

        public m getMetadata() {
            return this.f9505d;
        }

        public String getName() {
            return this.f9502a.c();
        }

        public JavaType getType() {
            return this.f9503b;
        }
    }

    d a();

    JsonFormat.Value c(e<?> eVar, Class<?> cls);

    n d();

    n.b g(e<?> eVar, Class<?> cls);

    m getMetadata();

    String getName();

    JavaType getType();
}
