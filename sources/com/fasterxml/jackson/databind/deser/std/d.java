package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.util.f;
import java.io.IOException;
import java.nio.ByteBuffer;

public class d extends n<ByteBuffer> {
    private static final long serialVersionUID = 1;

    protected d() {
        super((Class<?>) ByteBuffer.class);
    }

    /* renamed from: D */
    public ByteBuffer d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return ByteBuffer.wrap(jsonParser.u());
    }

    /* renamed from: E */
    public ByteBuffer e(JsonParser jsonParser, DeserializationContext deserializationContext, ByteBuffer byteBuffer) throws IOException {
        f fVar = new f(byteBuffer);
        jsonParser.x1(deserializationContext.B(), fVar);
        fVar.close();
        return byteBuffer;
    }
}
