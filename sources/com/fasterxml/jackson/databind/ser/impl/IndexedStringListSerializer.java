package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase;
import java.io.IOException;
import java.util.List;
import q6.b;
import r6.a;

@a
public final class IndexedStringListSerializer extends StaticListSerializerBase<List<String>> {

    /* renamed from: d  reason: collision with root package name */
    public static final IndexedStringListSerializer f10302d = new IndexedStringListSerializer();
    private static final long serialVersionUID = 1;

    protected IndexedStringListSerializer() {
        super(List.class);
    }

    private final void x(List<String> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, int i10) throws IOException {
        jsonGenerator.V(list);
        int i11 = 0;
        while (i11 < i10) {
            try {
                String str = list.get(i11);
                if (str == null) {
                    serializerProvider.p(jsonGenerator);
                } else {
                    jsonGenerator.B1(str);
                }
                i11++;
            } catch (Exception e10) {
                s(serializerProvider, e10, list, i11);
                return;
            }
        }
    }

    public h<?> _withResolved(c cVar, Boolean bool) {
        return new IndexedStringListSerializer(this, bool);
    }

    /* renamed from: w */
    public void f(List<String> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = list.size();
        if (size != 1 || ((this.f10426c != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10426c != Boolean.TRUE)) {
            jsonGenerator.x1(size);
            x(list, jsonGenerator, serializerProvider, size);
            jsonGenerator.Z0();
            return;
        }
        x(list, jsonGenerator, serializerProvider, 1);
    }

    /* renamed from: y */
    public void v(List<String> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(list, com.fasterxml.jackson.core.h.START_ARRAY));
        x(list, jsonGenerator, serializerProvider, list.size());
        typeSerializer.h(jsonGenerator, g10);
    }

    public IndexedStringListSerializer(IndexedStringListSerializer indexedStringListSerializer, Boolean bool) {
        super(indexedStringListSerializer, bool);
    }
}
