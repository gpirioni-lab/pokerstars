package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;

public final class l extends ValueNode {

    /* renamed from: a  reason: collision with root package name */
    private static final l f10237a = new l();

    protected l() {
    }

    public static l G() {
        return f10237a;
    }

    public h c() {
        return h.NOT_AVAILABLE;
    }

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException, f {
        jsonGenerator.e1();
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        jsonGenerator.e1();
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public String g() {
        return "";
    }

    public int hashCode() {
        return j.MISSING.ordinal();
    }

    public <T extends JsonNode> T k() {
        return this;
    }

    public j s() {
        return j.MISSING;
    }

    public String toString() {
        return "";
    }
}
