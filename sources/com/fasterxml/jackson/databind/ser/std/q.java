package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import q6.b;

public abstract class q<T> extends StdSerializer<T> {
    protected q(Class<T> cls) {
        super(cls);
    }

    public void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(t10, h.VALUE_STRING));
        f(t10, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    protected q(Class<?> cls, boolean z10) {
        super(cls);
    }
}
