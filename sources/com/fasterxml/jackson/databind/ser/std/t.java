package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import q6.b;
import r6.a;

@a
public class t extends StdSerializer<Object> {

    /* renamed from: c  reason: collision with root package name */
    public static final t f10467c = new t();

    public t() {
        super(Object.class);
    }

    public boolean d(SerializerProvider serializerProvider, Object obj) {
        return obj.toString().isEmpty();
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(obj.toString());
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(obj, h.VALUE_STRING));
        f(obj, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    public t(Class<?> cls) {
        super(cls, false);
    }
}
