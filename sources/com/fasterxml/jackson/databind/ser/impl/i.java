package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import java.io.IOException;

public final class i extends h<Object> implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final TypeSerializer f10356a;

    /* renamed from: b  reason: collision with root package name */
    protected final h<Object> f10357b;

    public i(TypeSerializer typeSerializer, h<?> hVar) {
        this.f10356a = typeSerializer;
        this.f10357b = hVar;
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        h hVar = this.f10357b;
        if (hVar instanceof f) {
            hVar = serializerProvider.Q(hVar, cVar);
        }
        if (hVar == this.f10357b) {
            return this;
        }
        return new i(this.f10356a, hVar);
    }

    public Class<Object> c() {
        return Object.class;
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        this.f10357b.g(obj, jsonGenerator, serializerProvider, this.f10356a);
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        this.f10357b.g(obj, jsonGenerator, serializerProvider, typeSerializer);
    }

    public TypeSerializer j() {
        return this.f10356a;
    }
}
