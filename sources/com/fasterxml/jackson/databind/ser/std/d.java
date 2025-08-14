package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

public class d extends q<Class<?>> {
    public d() {
        super(Class.class, false);
    }

    /* renamed from: u */
    public void f(Class<?> cls, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(cls.getName());
    }
}
