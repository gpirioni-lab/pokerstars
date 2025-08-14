package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;

public abstract class h<T> {

    public static abstract class a extends h<Object> {
    }

    public Class<T> c() {
        return null;
    }

    public boolean d(SerializerProvider serializerProvider, T t10) {
        return t10 == null;
    }

    public boolean e() {
        return false;
    }

    public abstract void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException;

    public void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        Class<?> c10 = c();
        if (c10 == null) {
            c10 = t10.getClass();
        }
        serializerProvider.j(c10, String.format("Type id handling not implemented for type %s (by serializer of type %s)", new Object[]{c10.getName(), getClass().getName()}));
    }

    public h<T> h(m mVar) {
        return this;
    }

    public boolean i() {
        return false;
    }
}
