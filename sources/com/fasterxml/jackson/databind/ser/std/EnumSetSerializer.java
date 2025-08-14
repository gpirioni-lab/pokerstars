package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import java.io.IOException;
import java.util.EnumSet;
import java.util.Iterator;

public class EnumSetSerializer extends AsArraySerializerBase<EnumSet<? extends Enum<?>>> {
    public EnumSetSerializer(JavaType javaType) {
        super((Class<?>) EnumSet.class, javaType, true, (TypeSerializer) null, (h<Object>) null);
    }

    /* renamed from: A */
    public final void f(EnumSet<? extends Enum<?>> enumSet, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = enumSet.size();
        if (size != 1 || ((this.f10367f != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10367f != Boolean.TRUE)) {
            jsonGenerator.x1(size);
            w(enumSet, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(enumSet, jsonGenerator, serializerProvider);
    }

    /* renamed from: B */
    public void w(EnumSet<? extends Enum<?>> enumSet, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar = this.f10369h;
        Iterator<? extends Enum<?>> it = enumSet.iterator();
        while (it.hasNext()) {
            Enum enumR = (Enum) it.next();
            if (hVar == null) {
                hVar = serializerProvider.D(enumR.getDeclaringClass(), this.f10365d);
            }
            hVar.f(enumR, jsonGenerator, serializerProvider);
        }
    }

    /* renamed from: C */
    public EnumSetSerializer x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        return new EnumSetSerializer(this, cVar, typeSerializer, hVar, bool);
    }

    public EnumSetSerializer _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return this;
    }

    /* renamed from: y */
    public boolean u(EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.size() == 1;
    }

    /* renamed from: z */
    public boolean d(SerializerProvider serializerProvider, EnumSet<? extends Enum<?>> enumSet) {
        return enumSet.isEmpty();
    }

    public EnumSetSerializer(EnumSetSerializer enumSetSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((AsArraySerializerBase<?>) enumSetSerializer, cVar, typeSerializer, hVar, bool);
    }
}
