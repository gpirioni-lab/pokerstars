package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import java.io.IOException;

public class c extends StdDeserializer<Object> {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final String f9735d;

    public c(String str) {
        super((Class<?>) Object.class);
        this.f9735d = str;
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        deserializationContext.k0(this, this.f9735d, new Object[0]);
        return null;
    }
}
