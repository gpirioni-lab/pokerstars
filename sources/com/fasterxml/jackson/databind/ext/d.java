package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.std.q;
import java.io.IOException;
import java.nio.file.Path;
import q6.b;

public class d extends q<Path> {
    private static final long serialVersionUID = 1;

    public d() {
        super(Path.class);
    }

    /* renamed from: u */
    public void f(Path path, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.B1(path.toUri().toString());
    }

    /* renamed from: v */
    public void g(Path path, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.f(path, Path.class, h.VALUE_STRING));
        f(path, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }
}
