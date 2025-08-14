package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.io.IOException;
import java.util.Iterator;
import r6.a;

@a
public class IteratorSerializer extends AsArraySerializerBase<Iterator<?>> {
    public IteratorSerializer(JavaType javaType, boolean z10, TypeSerializer typeSerializer) {
        super((Class<?>) Iterator.class, javaType, z10, typeSerializer, (h<Object>) null);
    }

    /* renamed from: A */
    public final void f(Iterator<?> it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.w1();
        w(it, jsonGenerator, serializerProvider);
        jsonGenerator.Z0();
    }

    /* renamed from: B */
    public void w(Iterator<?> it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (it.hasNext()) {
            h<Object> hVar = this.f10369h;
            if (hVar == null) {
                _serializeDynamicContents(it, jsonGenerator, serializerProvider);
                return;
            }
            TypeSerializer typeSerializer = this.f10368g;
            do {
                Object next = it.next();
                if (next == null) {
                    serializerProvider.p(jsonGenerator);
                } else if (typeSerializer == null) {
                    hVar.f(next, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
            } while (it.hasNext());
        }
    }

    /* renamed from: C */
    public IteratorSerializer x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        return new IteratorSerializer(this, cVar, typeSerializer, hVar, bool);
    }

    /* access modifiers changed from: protected */
    public void _serializeDynamicContents(Iterator<?> it, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        TypeSerializer typeSerializer = this.f10368g;
        f fVar = this.f10370i;
        do {
            Object next = it.next();
            if (next == null) {
                serializerProvider.p(jsonGenerator);
            } else {
                Class<?> cls = next.getClass();
                h<Object> m10 = fVar.m(cls);
                if (m10 == null) {
                    if (this.f10364c.v()) {
                        hVar = _findAndAddDynamic(fVar, serializerProvider.a(this.f10364c, cls), serializerProvider);
                    } else {
                        hVar = _findAndAddDynamic(fVar, cls, serializerProvider);
                    }
                    m10 = hVar;
                    fVar = this.f10370i;
                }
                if (typeSerializer == null) {
                    m10.f(next, jsonGenerator, serializerProvider);
                } else {
                    m10.g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        } while (it.hasNext());
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new IteratorSerializer(this, this.f10365d, typeSerializer, this.f10369h, this.f10367f);
    }

    /* renamed from: y */
    public boolean u(Iterator<?> it) {
        return false;
    }

    /* renamed from: z */
    public boolean d(SerializerProvider serializerProvider, Iterator<?> it) {
        return !it.hasNext();
    }

    public IteratorSerializer(IteratorSerializer iteratorSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((AsArraySerializerBase<?>) iteratorSerializer, cVar, typeSerializer, hVar, bool);
    }
}
