package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import r6.a;

@a
public class b extends StdSerializer<byte[]> {
    private static final long serialVersionUID = 1;

    public b() {
        super(byte[].class);
    }

    /* renamed from: u */
    public boolean d(SerializerProvider serializerProvider, byte[] bArr) {
        return bArr.length == 0;
    }

    /* renamed from: v */
    public void f(byte[] bArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.z0(serializerProvider.d().h(), bArr, 0, bArr.length);
    }

    /* renamed from: w */
    public void g(byte[] bArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        q6.b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(bArr, h.VALUE_EMBEDDED_OBJECT));
        jsonGenerator.z0(serializerProvider.d().h(), bArr, 0, bArr.length);
        typeSerializer.h(jsonGenerator, g10);
    }
}
