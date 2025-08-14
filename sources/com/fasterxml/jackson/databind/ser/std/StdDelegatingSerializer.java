package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.h;
import java.io.IOException;

public class StdDelegatingSerializer extends StdSerializer<Object> implements f, j {

    /* renamed from: c  reason: collision with root package name */
    protected final h<Object, ?> f10434c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f10435d;

    /* renamed from: e  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.h<Object> f10436e;

    public StdDelegatingSerializer(h<Object, ?> hVar, JavaType javaType, com.fasterxml.jackson.databind.h<?> hVar2) {
        super(javaType);
        this.f10434c = hVar;
        this.f10435d = javaType;
        this.f10436e = hVar2;
    }

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.h<Object> _findSerializer(Object obj, SerializerProvider serializerProvider) throws JsonMappingException {
        return serializerProvider.C(obj.getClass());
    }

    public void a(SerializerProvider serializerProvider) throws JsonMappingException {
        com.fasterxml.jackson.databind.h<Object> hVar = this.f10436e;
        if (hVar != null && (hVar instanceof j)) {
            ((j) hVar).a(serializerProvider);
        }
    }

    public com.fasterxml.jackson.databind.h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.h hVar = this.f10436e;
        JavaType javaType = this.f10435d;
        if (hVar == null) {
            if (javaType == null) {
                javaType = this.f10434c.b(serializerProvider.e());
            }
            if (!javaType.G()) {
                hVar = serializerProvider.A(javaType);
            }
        }
        if (hVar instanceof f) {
            hVar = serializerProvider.Q(hVar, cVar);
        }
        if (hVar == this.f10436e && javaType == this.f10435d) {
            return this;
        }
        return v(this.f10434c, javaType, hVar);
    }

    public boolean d(SerializerProvider serializerProvider, Object obj) {
        Object u10 = u(obj);
        if (u10 == null) {
            return true;
        }
        com.fasterxml.jackson.databind.h<Object> hVar = this.f10436e;
        if (hVar != null) {
            return hVar.d(serializerProvider, u10);
        }
        if (obj == null) {
            return true;
        }
        return false;
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object u10 = u(obj);
        if (u10 == null) {
            serializerProvider.p(jsonGenerator);
            return;
        }
        com.fasterxml.jackson.databind.h<Object> hVar = this.f10436e;
        if (hVar == null) {
            hVar = _findSerializer(u10, serializerProvider);
        }
        hVar.f(u10, jsonGenerator, serializerProvider);
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        Object u10 = u(obj);
        com.fasterxml.jackson.databind.h<Object> hVar = this.f10436e;
        if (hVar == null) {
            hVar = _findSerializer(obj, serializerProvider);
        }
        hVar.g(u10, jsonGenerator, serializerProvider, typeSerializer);
    }

    /* access modifiers changed from: protected */
    public Object u(Object obj) {
        return this.f10434c.convert(obj);
    }

    /* access modifiers changed from: protected */
    public StdDelegatingSerializer v(h<Object, ?> hVar, JavaType javaType, com.fasterxml.jackson.databind.h<?> hVar2) {
        ClassUtil.g0(StdDelegatingSerializer.class, this, "withDelegate");
        return new StdDelegatingSerializer(hVar, javaType, hVar2);
    }
}
