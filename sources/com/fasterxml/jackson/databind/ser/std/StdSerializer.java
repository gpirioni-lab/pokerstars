package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.g;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.Map;
import t6.a;
import t6.b;

public abstract class StdSerializer<T> extends h<T> implements Serializable {

    /* renamed from: b  reason: collision with root package name */
    private static final Object f10442b = new Object();
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Class<T> f10443a;

    protected StdSerializer(Class<T> cls) {
        this.f10443a = cls;
    }

    protected static final boolean _neitherNull(Object obj, Object obj2) {
        return (obj == null || obj2 == null) ? false : true;
    }

    protected static final boolean _nonEmpty(Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }

    public Class<T> c() {
        return this.f10443a;
    }

    public abstract void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException;

    /* access modifiers changed from: protected */
    public h<?> j(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        Object d10;
        if (cVar == null) {
            return null;
        }
        d a10 = cVar.a();
        AnnotationIntrospector F = serializerProvider.F();
        if (a10 == null || (d10 = F.d(a10)) == null) {
            return null;
        }
        return serializerProvider.c0(a10, d10);
    }

    /* access modifiers changed from: protected */
    public h<?> k(SerializerProvider serializerProvider, c cVar, h<?> hVar) throws JsonMappingException {
        Object obj = f10442b;
        Map map = (Map) serializerProvider.G(obj);
        if (map == null) {
            map = new IdentityHashMap();
            serializerProvider.d0(obj, map);
        } else if (map.get(cVar) != null) {
            return hVar;
        }
        map.put(cVar, Boolean.TRUE);
        try {
            h<?> l10 = l(serializerProvider, cVar, hVar);
            if (l10 != null) {
                return serializerProvider.Q(l10, cVar);
            }
            map.remove(cVar);
            return hVar;
        } finally {
            map.remove(cVar);
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public h<?> l(SerializerProvider serializerProvider, c cVar, h<?> hVar) throws JsonMappingException {
        d a10;
        Object M;
        AnnotationIntrospector F = serializerProvider.F();
        if (!_neitherNull(F, cVar) || (a10 = cVar.a()) == null || (M = F.M(a10)) == null) {
            return hVar;
        }
        com.fasterxml.jackson.databind.util.h<Object, Object> c10 = serializerProvider.c(cVar.a(), M);
        JavaType b10 = c10.b(serializerProvider.e());
        h<Object> hVar2 = hVar;
        if (hVar == null) {
            hVar2 = hVar;
            if (!b10.G()) {
                hVar2 = serializerProvider.A(b10);
            }
        }
        return new StdDelegatingSerializer(c10, b10, hVar2);
    }

    /* access modifiers changed from: protected */
    public Boolean m(SerializerProvider serializerProvider, c cVar, Class<?> cls, JsonFormat.a aVar) {
        JsonFormat.Value n10 = n(serializerProvider, cVar, cls);
        if (n10 != null) {
            return n10.b(aVar);
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public JsonFormat.Value n(SerializerProvider serializerProvider, c cVar, Class<?> cls) {
        if (cVar != null) {
            return cVar.c(serializerProvider.d(), cls);
        }
        return serializerProvider.J(cls);
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.ser.h o(SerializerProvider serializerProvider, Object obj, Object obj2) throws JsonMappingException {
        g K = serializerProvider.K();
        if (K == null) {
            Class c10 = c();
            serializerProvider.j(c10, "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
        }
        return K.a(obj, obj2);
    }

    /* access modifiers changed from: protected */
    public boolean p(h<?> hVar) {
        return ClassUtil.K(hVar);
    }

    /* access modifiers changed from: protected */
    public void q(a aVar, JavaType javaType, JsonParser.b bVar, t6.d dVar) throws JsonMappingException {
        b a10 = aVar.a(javaType);
        if (a10 != null) {
            if (bVar != null) {
                a10.b(bVar);
            }
            if (dVar != null) {
                a10.a(dVar);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void r(a aVar, JavaType javaType, t6.d dVar) throws JsonMappingException {
        t6.c b10 = aVar.b(javaType);
        if (b10 != null) {
            b10.a(dVar);
        }
    }

    public void s(SerializerProvider serializerProvider, Throwable th2, Object obj, int i10) throws IOException {
        boolean z10;
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ClassUtil.a0(th2);
        if (serializerProvider == null || serializerProvider.U(q.WRAP_EXCEPTIONS)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (th2 instanceof IOException) {
            if (!z10 || !(th2 instanceof JsonMappingException)) {
                throw ((IOException) th2);
            }
        } else if (!z10) {
            ClassUtil.c0(th2);
        }
        throw JsonMappingException.o(th2, obj, i10);
    }

    public void t(SerializerProvider serializerProvider, Throwable th2, Object obj, String str) throws IOException {
        boolean z10;
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ClassUtil.a0(th2);
        if (serializerProvider == null || serializerProvider.U(q.WRAP_EXCEPTIONS)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (th2 instanceof IOException) {
            if (!z10 || !(th2 instanceof JsonMappingException)) {
                throw ((IOException) th2);
            }
        } else if (!z10) {
            ClassUtil.c0(th2);
        }
        throw JsonMappingException.p(th2, obj, str);
    }

    protected StdSerializer(JavaType javaType) {
        this.f10443a = javaType.p();
    }

    protected StdSerializer(Class<?> cls, boolean z10) {
        this.f10443a = cls;
    }

    protected StdSerializer(StdSerializer<?> stdSerializer) {
        this.f10443a = stdSerializer.f10443a;
    }
}
