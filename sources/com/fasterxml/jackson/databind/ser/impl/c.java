package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;

public class c extends StdSerializer<Object> {

    /* renamed from: c  reason: collision with root package name */
    protected final String f10326c;

    public c(String str) {
        super(Object.class);
        this.f10326c = str;
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        serializerProvider.a0(this.f10326c, new Object[0]);
    }
}
