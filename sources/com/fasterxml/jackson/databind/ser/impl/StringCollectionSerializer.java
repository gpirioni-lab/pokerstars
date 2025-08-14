package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase;
import java.io.IOException;
import java.util.Collection;
import q6.b;
import r6.a;

@a
public class StringCollectionSerializer extends StaticListSerializerBase<Collection<String>> {

    /* renamed from: d  reason: collision with root package name */
    public static final StringCollectionSerializer f10322d = new StringCollectionSerializer();

    protected StringCollectionSerializer() {
        super(Collection.class);
    }

    private final void x(Collection<String> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int i10 = 0;
        try {
            for (String next : collection) {
                if (next == null) {
                    serializerProvider.p(jsonGenerator);
                } else {
                    jsonGenerator.B1(next);
                }
                i10++;
            }
        } catch (Exception e10) {
            s(serializerProvider, e10, collection, 0);
        }
    }

    public h<?> _withResolved(c cVar, Boolean bool) {
        return new StringCollectionSerializer(this, bool);
    }

    /* renamed from: v */
    public void g(Collection<String> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.V(collection);
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(collection, com.fasterxml.jackson.core.h.START_ARRAY));
        x(collection, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    /* renamed from: w */
    public void f(Collection<String> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.V(collection);
        int size = collection.size();
        if (size != 1 || ((this.f10426c != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10426c != Boolean.TRUE)) {
            jsonGenerator.x1(size);
            x(collection, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        x(collection, jsonGenerator, serializerProvider);
    }

    protected StringCollectionSerializer(StringCollectionSerializer stringCollectionSerializer, Boolean bool) {
        super(stringCollectionSerializer, bool);
    }
}
