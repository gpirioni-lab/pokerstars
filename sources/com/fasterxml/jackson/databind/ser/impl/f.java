package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import java.util.Arrays;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    protected final boolean f10333a;

    private static final class a extends f {

        /* renamed from: b  reason: collision with root package name */
        private final Class<?> f10334b;

        /* renamed from: c  reason: collision with root package name */
        private final Class<?> f10335c;

        /* renamed from: d  reason: collision with root package name */
        private final h<Object> f10336d;

        /* renamed from: e  reason: collision with root package name */
        private final h<Object> f10337e;

        public a(f fVar, Class<?> cls, h<Object> hVar, Class<?> cls2, h<Object> hVar2) {
            super(fVar);
            this.f10334b = cls;
            this.f10336d = hVar;
            this.f10335c = cls2;
            this.f10337e = hVar2;
        }

        public f l(Class<?> cls, h<Object> hVar) {
            return new c(this, new C0132f[]{new C0132f(this.f10334b, this.f10336d), new C0132f(this.f10335c, this.f10337e), new C0132f(cls, hVar)});
        }

        public h<Object> m(Class<?> cls) {
            if (cls == this.f10334b) {
                return this.f10336d;
            }
            if (cls == this.f10335c) {
                return this.f10337e;
            }
            return null;
        }
    }

    private static final class b extends f {

        /* renamed from: b  reason: collision with root package name */
        public static final b f10338b = new b(false);

        /* renamed from: c  reason: collision with root package name */
        public static final b f10339c = new b(true);

        protected b(boolean z10) {
            super(z10);
        }

        public f l(Class<?> cls, h<Object> hVar) {
            return new e(this, cls, hVar);
        }

        public h<Object> m(Class<?> cls) {
            return null;
        }
    }

    private static final class c extends f {

        /* renamed from: b  reason: collision with root package name */
        private final C0132f[] f10340b;

        public c(f fVar, C0132f[] fVarArr) {
            super(fVar);
            this.f10340b = fVarArr;
        }

        public f l(Class<?> cls, h<Object> hVar) {
            C0132f[] fVarArr = this.f10340b;
            int length = fVarArr.length;
            if (length != 8) {
                C0132f[] fVarArr2 = (C0132f[]) Arrays.copyOf(fVarArr, length + 1);
                fVarArr2[length] = new C0132f(cls, hVar);
                return new c(this, fVarArr2);
            } else if (this.f10333a) {
                return new e(this, cls, hVar);
            } else {
                return this;
            }
        }

        public h<Object> m(Class<?> cls) {
            for (C0132f fVar : this.f10340b) {
                if (fVar.f10345a == cls) {
                    return fVar.f10346b;
                }
            }
            return null;
        }
    }

    public static final class d {

        /* renamed from: a  reason: collision with root package name */
        public final h<Object> f10341a;

        /* renamed from: b  reason: collision with root package name */
        public final f f10342b;

        public d(h<Object> hVar, f fVar) {
            this.f10341a = hVar;
            this.f10342b = fVar;
        }
    }

    private static final class e extends f {

        /* renamed from: b  reason: collision with root package name */
        private final Class<?> f10343b;

        /* renamed from: c  reason: collision with root package name */
        private final h<Object> f10344c;

        public e(f fVar, Class<?> cls, h<Object> hVar) {
            super(fVar);
            this.f10343b = cls;
            this.f10344c = hVar;
        }

        public f l(Class<?> cls, h<Object> hVar) {
            return new a(this, this.f10343b, this.f10344c, cls, hVar);
        }

        public h<Object> m(Class<?> cls) {
            if (cls == this.f10343b) {
                return this.f10344c;
            }
            return null;
        }
    }

    /* renamed from: com.fasterxml.jackson.databind.ser.impl.f$f  reason: collision with other inner class name */
    private static final class C0132f {

        /* renamed from: a  reason: collision with root package name */
        public final Class<?> f10345a;

        /* renamed from: b  reason: collision with root package name */
        public final h<Object> f10346b;

        public C0132f(Class<?> cls, h<Object> hVar) {
            this.f10345a = cls;
            this.f10346b = hVar;
        }
    }

    protected f(boolean z10) {
        this.f10333a = z10;
    }

    public static f c() {
        return b.f10338b;
    }

    public static f d() {
        return b.f10339c;
    }

    public final d a(JavaType javaType, h<Object> hVar) {
        return new d(hVar, l(javaType.p(), hVar));
    }

    public final d b(Class<?> cls, h<Object> hVar) {
        return new d(hVar, l(cls, hVar));
    }

    public final d e(Class<?> cls, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        h<Object> s10 = serializerProvider.s(cls, cVar);
        return new d(s10, l(cls, s10));
    }

    public final d f(JavaType javaType, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        h<Object> w10 = serializerProvider.w(javaType, cVar);
        return new d(w10, l(javaType.p(), w10));
    }

    public final d g(Class<?> cls, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        h<Object> x10 = serializerProvider.x(cls, cVar);
        return new d(x10, l(cls, x10));
    }

    public final d h(JavaType javaType, SerializerProvider serializerProvider) throws JsonMappingException {
        h<Object> y10 = serializerProvider.y(javaType, false, (com.fasterxml.jackson.databind.c) null);
        return new d(y10, l(javaType.p(), y10));
    }

    public final d i(Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        h<Object> z10 = serializerProvider.z(cls, false, (com.fasterxml.jackson.databind.c) null);
        return new d(z10, l(cls, z10));
    }

    public final d j(JavaType javaType, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        h<Object> B = serializerProvider.B(javaType, cVar);
        return new d(B, l(javaType.p(), B));
    }

    public final d k(Class<?> cls, SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        h<Object> D = serializerProvider.D(cls, cVar);
        return new d(D, l(cls, D));
    }

    public abstract f l(Class<?> cls, h<Object> hVar);

    public abstract h<Object> m(Class<?> cls);

    protected f(f fVar) {
        this.f10333a = fVar.f10333a;
    }
}
