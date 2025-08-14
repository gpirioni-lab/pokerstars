package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import java.io.Serializable;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public final class DeserializerCache implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final ConcurrentHashMap<JavaType, f<Object>> f9642a = new ConcurrentHashMap<>(64, 0.75f, 4);

    /* renamed from: b  reason: collision with root package name */
    protected final HashMap<JavaType, f<Object>> f9643b = new HashMap<>(8);

    private boolean _hasCustomHandlers(JavaType javaType) {
        if (!javaType.C()) {
            return false;
        }
        JavaType k10 = javaType.k();
        if (k10 != null && (k10.t() != null || k10.s() != null)) {
            return true;
        }
        if (!javaType.H() || javaType.o().t() == null) {
            return false;
        }
        return true;
    }

    private Class<?> _verifyAsClass(Object obj, String str, Class<?> cls) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Class) {
            Class<?> cls2 = (Class) obj;
            if (cls2 == cls || ClassUtil.H(cls2)) {
                return null;
            }
            return cls2;
        }
        throw new IllegalStateException("AnnotationIntrospector." + str + "() returned value of type " + obj.getClass().getName() + ": expected type JsonSerializer or Class<JsonSerializer> instead");
    }

    private JavaType f(DeserializationContext deserializationContext, a aVar, JavaType javaType) throws JsonMappingException {
        Object c10;
        JavaType o10;
        Object q10;
        i b02;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null) {
            return javaType;
        }
        if (!(!javaType.H() || (o10 = javaType.o()) == null || o10.t() != null || (q10 = z10.q(aVar)) == null || (b02 = deserializationContext.b0(aVar, q10)) == null)) {
            javaType = ((MapLikeType) javaType).a0(b02);
            javaType.o();
        }
        JavaType k10 = javaType.k();
        if (!(k10 == null || k10.t() != null || (c10 = z10.c(aVar)) == null)) {
            f<Object> fVar = null;
            if (c10 instanceof f) {
                f fVar2 = (f) c10;
            } else {
                Class<?> _verifyAsClass = _verifyAsClass(c10, "findContentDeserializer", f.a.class);
                if (_verifyAsClass != null) {
                    fVar = deserializationContext.p(aVar, _verifyAsClass);
                }
            }
            if (fVar != null) {
                javaType = javaType.Q(fVar);
            }
        }
        return z10.m0(deserializationContext.d(), aVar, javaType);
    }

    /* access modifiers changed from: protected */
    public f<Object> _createAndCache2(DeserializationContext deserializationContext, f fVar, JavaType javaType) throws JsonMappingException {
        boolean z10;
        try {
            f<Object> _createDeserializer = _createDeserializer(deserializationContext, fVar, javaType);
            if (_createDeserializer == null) {
                return null;
            }
            if (_hasCustomHandlers(javaType) || !_createDeserializer.n()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (_createDeserializer instanceof j) {
                this.f9643b.put(javaType, _createDeserializer);
                ((j) _createDeserializer).c(deserializationContext);
                this.f9643b.remove(javaType);
            }
            if (z10) {
                this.f9642a.put(javaType, _createDeserializer);
            }
            return _createDeserializer;
        } catch (IllegalArgumentException e10) {
            throw JsonMappingException.j(deserializationContext, ClassUtil.k(e10), e10);
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0033, code lost:
        return r4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.f<java.lang.Object> _createAndCacheValueDeserializer(com.fasterxml.jackson.databind.DeserializationContext r4, com.fasterxml.jackson.databind.deser.f r5, com.fasterxml.jackson.databind.JavaType r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r3 = this;
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r0 = r3.f9643b
            monitor-enter(r0)
            com.fasterxml.jackson.databind.f r1 = r3._findCachedDeserializer(r6)     // Catch:{ all -> 0x0045 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            return r1
        L_0x000b:
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r1 = r3.f9643b     // Catch:{ all -> 0x0045 }
            int r1 = r1.size()     // Catch:{ all -> 0x0045 }
            if (r1 <= 0) goto L_0x001f
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r2 = r3.f9643b     // Catch:{ all -> 0x0045 }
            java.lang.Object r2 = r2.get(r6)     // Catch:{ all -> 0x0045 }
            com.fasterxml.jackson.databind.f r2 = (com.fasterxml.jackson.databind.f) r2     // Catch:{ all -> 0x0045 }
            if (r2 == 0) goto L_0x001f
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            return r2
        L_0x001f:
            com.fasterxml.jackson.databind.f r4 = r3._createAndCache2(r4, r5, r6)     // Catch:{ all -> 0x0034 }
            if (r1 != 0) goto L_0x0032
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r5 = r3.f9643b     // Catch:{ all -> 0x0045 }
            int r5 = r5.size()     // Catch:{ all -> 0x0045 }
            if (r5 <= 0) goto L_0x0032
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r5 = r3.f9643b     // Catch:{ all -> 0x0045 }
            r5.clear()     // Catch:{ all -> 0x0045 }
        L_0x0032:
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            return r4
        L_0x0034:
            r4 = move-exception
            if (r1 != 0) goto L_0x0044
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r5 = r3.f9643b     // Catch:{ all -> 0x0045 }
            int r5 = r5.size()     // Catch:{ all -> 0x0045 }
            if (r5 <= 0) goto L_0x0044
            java.util.HashMap<com.fasterxml.jackson.databind.JavaType, com.fasterxml.jackson.databind.f<java.lang.Object>> r5 = r3.f9643b     // Catch:{ all -> 0x0045 }
            r5.clear()     // Catch:{ all -> 0x0045 }
        L_0x0044:
            throw r4     // Catch:{ all -> 0x0045 }
        L_0x0045:
            r4 = move-exception
            monitor-exit(r0)     // Catch:{ all -> 0x0045 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.DeserializerCache._createAndCacheValueDeserializer(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.deser.f, com.fasterxml.jackson.databind.JavaType):com.fasterxml.jackson.databind.f");
    }

    /* access modifiers changed from: protected */
    public f<Object> _createDeserializer(DeserializationContext deserializationContext, f fVar, JavaType javaType) throws JsonMappingException {
        DeserializationConfig C = deserializationContext.d();
        if (javaType.y() || javaType.H() || javaType.A()) {
            javaType = fVar.m(C, javaType);
        }
        b Z = C.Z(javaType);
        f<Object> c10 = c(deserializationContext, Z.u());
        if (c10 != null) {
            return c10;
        }
        JavaType f10 = f(deserializationContext, Z.u(), javaType);
        if (f10 != javaType) {
            Z = C.Z(f10);
            javaType = f10;
        }
        Class<?> m10 = Z.m();
        if (m10 != null) {
            return fVar.c(deserializationContext, javaType, Z, m10);
        }
        h<Object, Object> f11 = Z.f();
        if (f11 == null) {
            return _createDeserializer2(deserializationContext, fVar, javaType, Z);
        }
        JavaType a10 = f11.a(deserializationContext.e());
        if (!a10.x(javaType.p())) {
            Z = C.Z(a10);
        }
        return new StdDelegatingDeserializer(f11, a10, _createDeserializer2(deserializationContext, fVar, a10, Z));
    }

    /* access modifiers changed from: protected */
    public f<?> _createDeserializer2(DeserializationContext deserializationContext, f fVar, JavaType javaType, b bVar) throws JsonMappingException {
        JsonFormat.Value g10;
        JsonFormat.Value g11;
        DeserializationConfig C = deserializationContext.d();
        if (javaType.D()) {
            return fVar.f(deserializationContext, javaType, bVar);
        }
        if (javaType.C()) {
            if (javaType.z()) {
                return fVar.a(deserializationContext, (ArrayType) javaType, bVar);
            }
            if (javaType.H() && ((g11 = bVar.g((JsonFormat.Value) null)) == null || g11.f() != JsonFormat.c.OBJECT)) {
                MapLikeType mapLikeType = (MapLikeType) javaType;
                if (mapLikeType.W()) {
                    return fVar.h(deserializationContext, (MapType) mapLikeType, bVar);
                }
                return fVar.i(deserializationContext, mapLikeType, bVar);
            } else if (javaType.A() && ((g10 = bVar.g((JsonFormat.Value) null)) == null || g10.f() != JsonFormat.c.OBJECT)) {
                CollectionLikeType collectionLikeType = (CollectionLikeType) javaType;
                if (collectionLikeType.W()) {
                    return fVar.d(deserializationContext, (CollectionType) collectionLikeType, bVar);
                }
                return fVar.e(deserializationContext, collectionLikeType, bVar);
            }
        }
        if (javaType.b()) {
            return fVar.j(deserializationContext, (ReferenceType) javaType, bVar);
        }
        if (JsonNode.class.isAssignableFrom(javaType.p())) {
            return fVar.k(C, javaType, bVar);
        }
        return fVar.b(deserializationContext, javaType, bVar);
    }

    /* access modifiers changed from: protected */
    public f<Object> _findCachedDeserializer(JavaType javaType) {
        if (javaType == null) {
            throw new IllegalArgumentException("Null JavaType passed");
        } else if (_hasCustomHandlers(javaType)) {
            return null;
        } else {
            return this.f9642a.get(javaType);
        }
    }

    /* access modifiers changed from: protected */
    public i _handleUnknownKeyDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        return (i) deserializationContext.i(javaType, "Cannot find a (Map) Key deserializer for type " + javaType);
    }

    /* access modifiers changed from: protected */
    public f<Object> _handleUnknownValueDeserializer(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException {
        if (!ClassUtil.I(javaType.p())) {
            return (f) deserializationContext.i(javaType, "Cannot find a Value deserializer for abstract type " + javaType);
        }
        return (f) deserializationContext.i(javaType, "Cannot find a Value deserializer for type " + javaType);
    }

    /* access modifiers changed from: protected */
    public h<Object, Object> a(DeserializationContext deserializationContext, a aVar) throws JsonMappingException {
        Object i10 = deserializationContext.z().i(aVar);
        if (i10 == null) {
            return null;
        }
        return deserializationContext.c(aVar, i10);
    }

    /* access modifiers changed from: protected */
    public f<Object> b(DeserializationContext deserializationContext, a aVar, f<Object> fVar) throws JsonMappingException {
        h<Object, Object> a10 = a(deserializationContext, aVar);
        if (a10 == null) {
            return fVar;
        }
        return new StdDelegatingDeserializer(a10, a10.a(deserializationContext.e()), fVar);
    }

    /* access modifiers changed from: protected */
    public f<Object> c(DeserializationContext deserializationContext, a aVar) throws JsonMappingException {
        Object j10 = deserializationContext.z().j(aVar);
        if (j10 == null) {
            return null;
        }
        return b(deserializationContext, aVar, deserializationContext.p(aVar, j10));
    }

    public i d(DeserializationContext deserializationContext, f fVar, JavaType javaType) throws JsonMappingException {
        i g10 = fVar.g(deserializationContext, javaType);
        if (g10 == null) {
            return _handleUnknownKeyDeserializer(deserializationContext, javaType);
        }
        if (g10 instanceof j) {
            ((j) g10).c(deserializationContext);
        }
        return g10;
    }

    public f<Object> e(DeserializationContext deserializationContext, f fVar, JavaType javaType) throws JsonMappingException {
        f<Object> _findCachedDeserializer = _findCachedDeserializer(javaType);
        if (_findCachedDeserializer != null) {
            return _findCachedDeserializer;
        }
        f<Object> _createAndCacheValueDeserializer = _createAndCacheValueDeserializer(deserializationContext, fVar, javaType);
        if (_createAndCacheValueDeserializer == null) {
            return _handleUnknownValueDeserializer(deserializationContext, javaType);
        }
        return _createAndCacheValueDeserializer;
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        this.f9643b.clear();
        return this;
    }
}
