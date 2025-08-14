package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.f;
import java.io.IOException;

public class b extends f<Object> {

    /* renamed from: a  reason: collision with root package name */
    private final Error f9734a;

    public b(NoClassDefFoundError noClassDefFoundError) {
        this.f9734a = noClassDefFoundError;
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        throw this.f9734a;
    }
}
