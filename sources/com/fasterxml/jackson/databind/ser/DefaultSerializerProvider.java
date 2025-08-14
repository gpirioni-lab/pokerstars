package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.impl.l;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public abstract class DefaultSerializerProvider extends SerializerProvider implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: o  reason: collision with root package name */
    protected transient Map<Object, l> f10272o;

    /* renamed from: p  reason: collision with root package name */
    protected transient ArrayList<d0<?>> f10273p;

    /* renamed from: q  reason: collision with root package name */
    protected transient JsonGenerator f10274q;

    public static final class a extends DefaultSerializerProvider {
        private static final long serialVersionUID = 1;

        public a() {
        }

        /* renamed from: j0 */
        public a e0(SerializationConfig serializationConfig, k kVar) {
            return new a(this, serializationConfig, kVar);
        }

        protected a(SerializerProvider serializerProvider, SerializationConfig serializationConfig, k kVar) {
            super(serializerProvider, serializationConfig, kVar);
        }
    }

    protected DefaultSerializerProvider() {
    }

    private final void _serialize(JsonGenerator jsonGenerator, Object obj, h<Object> hVar, n nVar) throws IOException {
        try {
            jsonGenerator.y1();
            jsonGenerator.c1(nVar.i(this.f9489a));
            hVar.f(obj, jsonGenerator, this);
            jsonGenerator.a1();
        } catch (Exception e10) {
            throw _wrapAsIOE(jsonGenerator, e10);
        }
    }

    private IOException _wrapAsIOE(JsonGenerator jsonGenerator, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String k10 = ClassUtil.k(exc);
        if (k10 == null) {
            k10 = "[no message for " + exc.getClass().getName() + "]";
        }
        return new JsonMappingException((Closeable) jsonGenerator, k10, (Throwable) exc);
    }

    public JsonGenerator L() {
        return this.f10274q;
    }

    public Object R(j jVar, Class<?> cls) {
        if (cls == null) {
            return null;
        }
        this.f9489a.u();
        return ClassUtil.h(cls, this.f9489a.b());
    }

    public boolean S(Object obj) throws JsonMappingException {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals((Object) null);
        } catch (Throwable th2) {
            X(obj.getClass(), String.format("Problem determining whether filter of type '%s' should filter out `null` values: (%s) %s", new Object[]{obj.getClass().getName(), th2.getClass().getName(), ClassUtil.k(th2)}), th2);
            return false;
        }
    }

    /* access modifiers changed from: protected */
    public Map<Object, l> _createObjectIdMap() {
        if (U(q.USE_EQUALITY_FOR_OBJECT_ID)) {
            return new HashMap();
        }
        return new IdentityHashMap();
    }

    /* access modifiers changed from: protected */
    public void _serializeNull(JsonGenerator jsonGenerator) throws IOException {
        try {
            I().f(null, jsonGenerator, this);
        } catch (Exception e10) {
            throw _wrapAsIOE(jsonGenerator, e10);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Class<com.fasterxml.jackson.databind.h$a>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v3, resolved type: com.fasterxml.jackson.databind.h} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<java.lang.Object> c0(com.fasterxml.jackson.databind.introspect.a r5, java.lang.Object r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0004
            return r0
        L_0x0004:
            boolean r1 = r6 instanceof com.fasterxml.jackson.databind.h
            if (r1 == 0) goto L_0x000b
            com.fasterxml.jackson.databind.h r6 = (com.fasterxml.jackson.databind.h) r6
            goto L_0x007c
        L_0x000b:
            boolean r1 = r6 instanceof java.lang.Class
            if (r1 != 0) goto L_0x0034
            com.fasterxml.jackson.databind.JavaType r1 = r5.f()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "AnnotationIntrospector returned serializer definition of type "
            r2.append(r3)
            java.lang.Class r3 = r6.getClass()
            java.lang.String r3 = r3.getName()
            r2.append(r3)
            java.lang.String r3 = "; expected type JsonSerializer or Class<JsonSerializer> instead"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r4.i(r1, r2)
        L_0x0034:
            java.lang.Class r6 = (java.lang.Class) r6
            java.lang.Class<com.fasterxml.jackson.databind.h$a> r1 = com.fasterxml.jackson.databind.h.a.class
            if (r6 == r1) goto L_0x0081
            boolean r1 = com.fasterxml.jackson.databind.util.ClassUtil.H(r6)
            if (r1 == 0) goto L_0x0041
            goto L_0x0081
        L_0x0041:
            java.lang.Class<com.fasterxml.jackson.databind.h> r0 = com.fasterxml.jackson.databind.h.class
            boolean r0 = r0.isAssignableFrom(r6)
            if (r0 != 0) goto L_0x006a
            com.fasterxml.jackson.databind.JavaType r5 = r5.f()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "AnnotationIntrospector returned Class "
            r0.append(r1)
            java.lang.String r1 = r6.getName()
            r0.append(r1)
            java.lang.String r1 = "; expected Class<JsonSerializer>"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r4.i(r5, r0)
        L_0x006a:
            com.fasterxml.jackson.databind.SerializationConfig r5 = r4.f9489a
            r5.u()
            com.fasterxml.jackson.databind.SerializationConfig r5 = r4.f9489a
            boolean r5 = r5.b()
            java.lang.Object r5 = com.fasterxml.jackson.databind.util.ClassUtil.h(r6, r5)
            r6 = r5
            com.fasterxml.jackson.databind.h r6 = (com.fasterxml.jackson.databind.h) r6
        L_0x007c:
            com.fasterxml.jackson.databind.h r5 = r4._handleResolvable(r6)
            return r5
        L_0x0081:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.DefaultSerializerProvider.c0(com.fasterxml.jackson.databind.introspect.a, java.lang.Object):com.fasterxml.jackson.databind.h");
    }

    public abstract DefaultSerializerProvider e0(SerializationConfig serializationConfig, k kVar);

    public void f0(JsonGenerator jsonGenerator, Object obj, JavaType javaType, h<Object> hVar, TypeSerializer typeSerializer) throws IOException {
        boolean z10;
        this.f10274q = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.p().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        if (hVar == null) {
            if (javaType == null || !javaType.C()) {
                hVar = D(obj.getClass(), (c) null);
            } else {
                hVar = B(javaType, (c) null);
            }
        }
        n P = this.f9489a.P();
        if (P == null) {
            z10 = this.f9489a.Y(q.WRAP_ROOT_VALUE);
            if (z10) {
                jsonGenerator.y1();
                jsonGenerator.c1(this.f9489a.H(obj.getClass()).i(this.f9489a));
            }
        } else if (P.h()) {
            z10 = false;
        } else {
            jsonGenerator.y1();
            jsonGenerator.d1(P.c());
            z10 = true;
        }
        try {
            hVar.g(obj, jsonGenerator, this, typeSerializer);
            if (z10) {
                jsonGenerator.a1();
            }
        } catch (Exception e10) {
            throw _wrapAsIOE(jsonGenerator, e10);
        }
    }

    public void g0(JsonGenerator jsonGenerator, Object obj) throws IOException {
        this.f10274q = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        Class<?> cls = obj.getClass();
        h<Object> z10 = z(cls, true, (c) null);
        n P = this.f9489a.P();
        if (P == null) {
            if (this.f9489a.Y(q.WRAP_ROOT_VALUE)) {
                _serialize(jsonGenerator, obj, z10, this.f9489a.H(cls));
                return;
            }
        } else if (!P.h()) {
            _serialize(jsonGenerator, obj, z10, P);
            return;
        }
        _serialize(jsonGenerator, obj, z10);
    }

    public void h0(JsonGenerator jsonGenerator, Object obj, JavaType javaType) throws IOException {
        this.f10274q = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (!javaType.p().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        h<Object> y10 = y(javaType, true, (c) null);
        n P = this.f9489a.P();
        if (P == null) {
            if (this.f9489a.Y(q.WRAP_ROOT_VALUE)) {
                _serialize(jsonGenerator, obj, y10, this.f9489a.G(javaType));
                return;
            }
        } else if (!P.h()) {
            _serialize(jsonGenerator, obj, y10, P);
            return;
        }
        _serialize(jsonGenerator, obj, y10);
    }

    public void i0(JsonGenerator jsonGenerator, Object obj, JavaType javaType, h<Object> hVar) throws IOException {
        n nVar;
        this.f10274q = jsonGenerator;
        if (obj == null) {
            _serializeNull(jsonGenerator);
            return;
        }
        if (javaType != null && !javaType.p().isAssignableFrom(obj.getClass())) {
            _reportIncompatibleRootType(obj, javaType);
        }
        if (hVar == null) {
            hVar = y(javaType, true, (c) null);
        }
        n P = this.f9489a.P();
        if (P == null) {
            if (this.f9489a.Y(q.WRAP_ROOT_VALUE)) {
                if (javaType == null) {
                    nVar = this.f9489a.H(obj.getClass());
                } else {
                    nVar = this.f9489a.G(javaType);
                }
                _serialize(jsonGenerator, obj, hVar, nVar);
                return;
            }
        } else if (!P.h()) {
            _serialize(jsonGenerator, obj, hVar, P);
            return;
        }
        _serialize(jsonGenerator, obj, hVar);
    }

    public l v(Object obj, d0<?> d0Var) {
        Map<Object, l> map = this.f10272o;
        if (map == null) {
            this.f10272o = _createObjectIdMap();
        } else {
            l lVar = map.get(obj);
            if (lVar != null) {
                return lVar;
            }
        }
        d0<?> d0Var2 = null;
        ArrayList<d0<?>> arrayList = this.f10273p;
        if (arrayList != null) {
            int i10 = 0;
            int size = arrayList.size();
            while (true) {
                if (i10 >= size) {
                    break;
                }
                d0<?> d0Var3 = this.f10273p.get(i10);
                if (d0Var3.a(d0Var)) {
                    d0Var2 = d0Var3;
                    break;
                }
                i10++;
            }
        } else {
            this.f10273p = new ArrayList<>(8);
        }
        if (d0Var2 == null) {
            d0Var2 = d0Var.h(this);
            this.f10273p.add(d0Var2);
        }
        l lVar2 = new l(d0Var2);
        this.f10272o.put(obj, lVar2);
        return lVar2;
    }

    protected DefaultSerializerProvider(SerializerProvider serializerProvider, SerializationConfig serializationConfig, k kVar) {
        super(serializerProvider, serializationConfig, kVar);
    }

    private final void _serialize(JsonGenerator jsonGenerator, Object obj, h<Object> hVar) throws IOException {
        try {
            hVar.f(obj, jsonGenerator, this);
        } catch (Exception e10) {
            throw _wrapAsIOE(jsonGenerator, e10);
        }
    }
}
