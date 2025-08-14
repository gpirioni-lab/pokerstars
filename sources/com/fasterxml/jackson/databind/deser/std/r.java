package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import r6.a;

@a
public class r extends n<TokenBuffer> {
    private static final long serialVersionUID = 1;

    public r() {
        super((Class<?>) TokenBuffer.class);
    }

    /* access modifiers changed from: protected */
    public TokenBuffer D(JsonParser jsonParser) {
        return new TokenBuffer(jsonParser);
    }

    /* renamed from: E */
    public TokenBuffer d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return D(jsonParser).P1(jsonParser, deserializationContext);
    }
}
