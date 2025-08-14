package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import r6.a;

@a
public final class r extends q<Object> {
    private static final long serialVersionUID = 1;

    public r() {
        super(String.class, false);
    }

    public boolean d(SerializerProvider serializerProvider, Object obj) {
        if (((String) obj).length() == 0) {
            return true;
        }
        return false;
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1((String) obj);
    }

    public final void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.B1((String) obj);
    }
}
