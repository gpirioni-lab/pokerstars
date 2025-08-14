package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.ser.impl.g;
import com.fasterxml.jackson.databind.util.r;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

public final class SerializerCache {

    /* renamed from: a  reason: collision with root package name */
    private final HashMap<r, h<Object>> f10283a = new HashMap<>(64);

    /* renamed from: b  reason: collision with root package name */
    private final AtomicReference<g> f10284b = new AtomicReference<>();

    private final synchronized g _makeReadOnlyLookupMap() {
        g gVar;
        gVar = this.f10284b.get();
        if (gVar == null) {
            gVar = g.b(this.f10283a);
            this.f10284b.set(gVar);
        }
        return gVar;
    }

    public void a(JavaType javaType, h<Object> hVar, SerializerProvider serializerProvider) throws JsonMappingException {
        synchronized (this) {
            if (this.f10283a.put(new r(javaType, false), hVar) == null) {
                this.f10284b.set((Object) null);
            }
            if (hVar instanceof j) {
                ((j) hVar).a(serializerProvider);
            }
        }
    }

    public void b(Class<?> cls, JavaType javaType, h<Object> hVar, SerializerProvider serializerProvider) throws JsonMappingException {
        synchronized (this) {
            h<Object> put = this.f10283a.put(new r(cls, false), hVar);
            h<Object> put2 = this.f10283a.put(new r(javaType, false), hVar);
            if (put == null || put2 == null) {
                this.f10284b.set((Object) null);
            }
            if (hVar instanceof j) {
                ((j) hVar).a(serializerProvider);
            }
        }
    }

    public void c(JavaType javaType, h<Object> hVar) {
        synchronized (this) {
            if (this.f10283a.put(new r(javaType, true), hVar) == null) {
                this.f10284b.set((Object) null);
            }
        }
    }

    public void d(Class<?> cls, h<Object> hVar) {
        synchronized (this) {
            if (this.f10283a.put(new r(cls, true), hVar) == null) {
                this.f10284b.set((Object) null);
            }
        }
    }

    public g e() {
        g gVar = this.f10284b.get();
        if (gVar != null) {
            return gVar;
        }
        return _makeReadOnlyLookupMap();
    }

    public h<Object> f(JavaType javaType) {
        h<Object> hVar;
        synchronized (this) {
            hVar = this.f10283a.get(new r(javaType, true));
        }
        return hVar;
    }

    public h<Object> g(Class<?> cls) {
        h<Object> hVar;
        synchronized (this) {
            hVar = this.f10283a.get(new r(cls, true));
        }
        return hVar;
    }

    public h<Object> h(JavaType javaType) {
        h<Object> hVar;
        synchronized (this) {
            hVar = this.f10283a.get(new r(javaType, false));
        }
        return hVar;
    }

    public h<Object> i(Class<?> cls) {
        h<Object> hVar;
        synchronized (this) {
            hVar = this.f10283a.get(new r(cls, false));
        }
        return hVar;
    }
}
