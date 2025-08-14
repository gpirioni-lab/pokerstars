package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.a;
import java.io.IOException;

public abstract class n<T> extends StdDeserializer<T> {
    private static final long serialVersionUID = 1;

    protected n(Class<?> cls) {
        super(cls);
    }

    public T e(JsonParser jsonParser, DeserializationContext deserializationContext, T t10) throws IOException {
        deserializationContext.f0(this);
        return d(jsonParser, deserializationContext);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.f(jsonParser, deserializationContext);
    }

    public a h() {
        return a.CONSTANT;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    protected n(n<?> nVar) {
        super((StdDeserializer<?>) nVar);
    }
}
