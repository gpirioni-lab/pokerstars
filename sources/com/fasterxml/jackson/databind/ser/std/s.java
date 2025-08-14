package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.util.TimeZone;
import q6.b;

public class s extends q<TimeZone> {
    public s() {
        super(TimeZone.class);
    }

    /* renamed from: u */
    public void f(TimeZone timeZone, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(timeZone.getID());
    }

    /* renamed from: v */
    public void g(TimeZone timeZone, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.f(timeZone, TimeZone.class, h.VALUE_STRING));
        f(timeZone, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }
}
