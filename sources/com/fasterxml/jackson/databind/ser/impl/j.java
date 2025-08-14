package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.std.StdSerializer;
import java.io.IOException;

public class j extends StdSerializer<Object> {
    public j() {
        super(Object.class);
    }

    public boolean d(SerializerProvider serializerProvider, Object obj) {
        return true;
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (serializerProvider.U(q.FAIL_ON_EMPTY_BEANS)) {
            u(serializerProvider, obj);
        }
        jsonGenerator.y1();
        jsonGenerator.a1();
    }

    public final void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (serializerProvider.U(q.FAIL_ON_EMPTY_BEANS)) {
            u(serializerProvider, obj);
        }
        typeSerializer.h(jsonGenerator, typeSerializer.g(jsonGenerator, typeSerializer.d(obj, h.START_OBJECT)));
    }

    /* access modifiers changed from: protected */
    public void u(SerializerProvider serializerProvider, Object obj) throws JsonMappingException {
        serializerProvider.j(c(), String.format("No serializer found for class %s and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)", new Object[]{obj.getClass().getName()}));
    }

    public j(Class<?> cls) {
        super(cls, false);
    }
}
