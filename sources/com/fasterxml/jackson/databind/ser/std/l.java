package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import q6.b;

public class l<T> extends StdSerializer<T> {
    public l(Class<?> cls) {
        super(cls, false);
    }

    public void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.v1(t10.toString());
    }

    public void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(t10, h.VALUE_EMBEDDED_OBJECT));
        f(t10, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }
}
