package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

public abstract class a extends JsonNode {
    protected a() {
    }

    public JsonParser.b b() {
        return null;
    }

    public abstract void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f;
}
