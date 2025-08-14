package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

public class SettableAnyProperty implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final c f9644a;

    /* renamed from: b  reason: collision with root package name */
    protected final d f9645b;

    /* renamed from: c  reason: collision with root package name */
    final boolean f9646c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9647d;

    /* renamed from: e  reason: collision with root package name */
    protected f<Object> f9648e;

    /* renamed from: f  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.jsontype.c f9649f;

    /* renamed from: g  reason: collision with root package name */
    protected final i f9650g;

    private static class a extends r.a {

        /* renamed from: c  reason: collision with root package name */
        private final SettableAnyProperty f9651c;

        /* renamed from: d  reason: collision with root package name */
        private final Object f9652d;

        /* renamed from: e  reason: collision with root package name */
        private final String f9653e;

        public a(SettableAnyProperty settableAnyProperty, k kVar, Class<?> cls, Object obj, String str) {
            super(kVar, cls);
            this.f9651c = settableAnyProperty;
            this.f9652d = obj;
            this.f9653e = str;
        }

        public void c(Object obj, Object obj2) throws IOException {
            if (d(obj)) {
                this.f9651c.h(this.f9652d, this.f9653e, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
        }
    }

    public SettableAnyProperty(c cVar, d dVar, JavaType javaType, i iVar, f<Object> fVar, com.fasterxml.jackson.databind.jsontype.c cVar2) {
        this.f9644a = cVar;
        this.f9645b = dVar;
        this.f9647d = javaType;
        this.f9648e = fVar;
        this.f9649f = cVar2;
        this.f9650g = iVar;
        this.f9646c = dVar instanceof com.fasterxml.jackson.databind.introspect.c;
    }

    private String d() {
        return this.f9645b.k().getName();
    }

    /* access modifiers changed from: protected */
    public void _throwAsIOE(Exception exc, Object obj, Object obj2) throws IOException {
        if (exc instanceof IllegalArgumentException) {
            String d10 = ClassUtil.d(obj2);
            StringBuilder sb2 = new StringBuilder("Problem deserializing \"any\" property '");
            sb2.append(obj);
            sb2.append("' of class " + d() + " (expected type: ");
            sb2.append(this.f9647d);
            sb2.append("; actual type: ");
            sb2.append(d10);
            sb2.append(")");
            String k10 = ClassUtil.k(exc);
            if (k10 != null) {
                sb2.append(", problem: ");
                sb2.append(k10);
            } else {
                sb2.append(" (no error message provided)");
            }
            throw new JsonMappingException((Closeable) null, sb2.toString(), (Throwable) exc);
        }
        ClassUtil.b0(exc);
        ClassUtil.c0(exc);
        Throwable E = ClassUtil.E(exc);
        throw new JsonMappingException((Closeable) null, ClassUtil.k(E), E);
    }

    public Object a(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.W() == h.VALUE_NULL) {
            return this.f9648e.b(deserializationContext);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar = this.f9649f;
        if (cVar != null) {
            return this.f9648e.f(jsonParser, deserializationContext, cVar);
        }
        return this.f9648e.d(jsonParser, deserializationContext);
    }

    public final void b(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        Object obj2;
        try {
            i iVar = this.f9650g;
            if (iVar == null) {
                obj2 = str;
            } else {
                obj2 = iVar.a(str, deserializationContext);
            }
            h(obj, obj2, a(jsonParser, deserializationContext));
        } catch (k e10) {
            if (this.f9648e.l() != null) {
                e10.r().a(new a(this, e10, this.f9647d.p(), obj, str));
                return;
            }
            throw JsonMappingException.h(jsonParser, "Unresolved forward reference but no identity info.", e10);
        }
    }

    public void c(DeserializationConfig deserializationConfig) {
        this.f9645b.i(deserializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public c e() {
        return this.f9644a;
    }

    public JavaType f() {
        return this.f9647d;
    }

    public boolean g() {
        return this.f9648e != null;
    }

    public void h(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            if (this.f9646c) {
                Map map = (Map) ((com.fasterxml.jackson.databind.introspect.c) this.f9645b).n(obj);
                if (map != null) {
                    map.put(obj2, obj3);
                    return;
                }
                return;
            }
            ((e) this.f9645b).z(obj, obj2, obj3);
        } catch (Exception e10) {
            _throwAsIOE(e10, obj2, obj3);
        }
    }

    public SettableAnyProperty i(f<Object> fVar) {
        return new SettableAnyProperty(this.f9644a, this.f9645b, this.f9647d, this.f9650g, fVar, this.f9649f);
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        d dVar = this.f9645b;
        if (dVar != null && dVar.b() != null) {
            return this;
        }
        throw new IllegalArgumentException("Missing method (broken JDK (de)serialization?)");
    }

    public String toString() {
        return "[any property on class " + d() + "]";
    }
}
