package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonPointer;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import q6.b;

public abstract class ValueNode extends a {
    protected ValueNode() {
    }

    /* access modifiers changed from: protected */
    public JsonNode _at(JsonPointer jsonPointer) {
        return l.G();
    }

    public abstract h c();

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(this, c()));
        e(jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    public <T extends JsonNode> T k() {
        return this;
    }

    public final JsonNode q(int i10) {
        return null;
    }

    public final JsonNode r(String str) {
        return null;
    }

    public final boolean t(String str) {
        return false;
    }

    public String toString() {
        return g();
    }
}
