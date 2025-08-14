package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.c;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;

public final class t extends f<Object> implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final c f9783a;

    /* renamed from: b  reason: collision with root package name */
    protected final f<Object> f9784b;

    public t(c cVar, f<?> fVar) {
        this.f9783a = cVar;
        this.f9784b = fVar;
    }

    public Object b(DeserializationContext deserializationContext) throws JsonMappingException {
        return this.f9784b.b(deserializationContext);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return this.f9784b.f(jsonParser, deserializationContext, this.f9783a);
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        return this.f9784b.e(jsonParser, deserializationContext, obj);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        throw new IllegalStateException("Type-wrapped deserializer's deserializeWithType should never get called");
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return this.f9784b.i(deserializationContext);
    }

    public Collection<Object> j() {
        return this.f9784b.j();
    }

    public Class<?> m() {
        return this.f9784b.m();
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return this.f9784b.o(deserializationConfig);
    }
}
