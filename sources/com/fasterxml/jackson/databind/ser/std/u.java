package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import q6.b;
import r6.a;

@a
public class u extends StdSerializer<TokenBuffer> {
    public u() {
        super(TokenBuffer.class);
    }

    /* renamed from: u */
    public void f(TokenBuffer tokenBuffer, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        tokenBuffer.T1(jsonGenerator);
    }

    /* renamed from: v */
    public final void g(TokenBuffer tokenBuffer, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(tokenBuffer, h.VALUE_EMBEDDED_OBJECT));
        f(tokenBuffer, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }
}
