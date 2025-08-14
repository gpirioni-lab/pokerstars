package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;

public interface g {

    public static abstract class a implements g {
        public boolean f(SerializerProvider serializerProvider) {
            return false;
        }
    }

    void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException;

    void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException;
}
