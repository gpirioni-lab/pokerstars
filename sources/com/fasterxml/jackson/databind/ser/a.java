package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.util.Map;

public class a {

    /* renamed from: a  reason: collision with root package name */
    protected final c f10285a;

    /* renamed from: b  reason: collision with root package name */
    protected final d f10286b;

    /* renamed from: c  reason: collision with root package name */
    protected h<Object> f10287c;

    /* renamed from: d  reason: collision with root package name */
    protected MapSerializer f10288d;

    public a(c cVar, d dVar, h<?> hVar) {
        this.f10286b = dVar;
        this.f10285a = cVar;
        this.f10287c = hVar;
        if (hVar instanceof MapSerializer) {
            this.f10288d = (MapSerializer) hVar;
        }
    }

    public void a(SerializationConfig serializationConfig) {
        this.f10286b.i(serializationConfig.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public void b(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h hVar) throws Exception {
        Object n10 = this.f10286b.n(obj);
        if (n10 != null) {
            if (!(n10 instanceof Map)) {
                serializerProvider.i(this.f10285a.getType(), String.format("Value returned by 'any-getter' (%s()) not java.util.Map but %s", new Object[]{this.f10286b.d(), n10.getClass().getName()}));
            }
            MapSerializer mapSerializer = this.f10288d;
            if (mapSerializer != null) {
                mapSerializer.C(serializerProvider, jsonGenerator, obj, (Map) n10, hVar, (Object) null);
                return;
            }
            this.f10287c.f(n10, jsonGenerator, serializerProvider);
        }
    }

    public void c(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object n10 = this.f10286b.n(obj);
        if (n10 != null) {
            if (!(n10 instanceof Map)) {
                serializerProvider.i(this.f10285a.getType(), String.format("Value returned by 'any-getter' %s() not java.util.Map but %s", new Object[]{this.f10286b.d(), n10.getClass().getName()}));
            }
            MapSerializer mapSerializer = this.f10288d;
            if (mapSerializer != null) {
                mapSerializer.A((Map) n10, jsonGenerator, serializerProvider);
            } else {
                this.f10287c.f(n10, jsonGenerator, serializerProvider);
            }
        }
    }

    public void d(SerializerProvider serializerProvider) throws JsonMappingException {
        h<Object> hVar = this.f10287c;
        if (hVar instanceof f) {
            h<?> P = serializerProvider.P(hVar, this.f10285a);
            this.f10287c = P;
            if (P instanceof MapSerializer) {
                this.f10288d = (MapSerializer) P;
            }
        }
    }
}
