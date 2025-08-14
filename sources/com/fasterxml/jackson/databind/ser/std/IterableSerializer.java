package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import java.io.IOException;
import java.util.Iterator;
import r6.a;

@a
public class IterableSerializer extends AsArraySerializerBase<Iterable<?>> {
    public IterableSerializer(JavaType javaType, boolean z10, TypeSerializer typeSerializer) {
        super((Class<?>) Iterable.class, javaType, z10, typeSerializer, (h<Object>) null);
    }

    /* renamed from: A */
    public final void f(Iterable<?> iterable, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (((this.f10367f != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10367f != Boolean.TRUE) || !u(iterable)) {
            jsonGenerator.w1();
            w(iterable, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(iterable, jsonGenerator, serializerProvider);
    }

    /* renamed from: B */
    public void w(Iterable<?> iterable, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            TypeSerializer typeSerializer = this.f10368g;
            Class<?> cls = null;
            h<Object> hVar2 = null;
            do {
                Object next = it.next();
                if (next == null) {
                    serializerProvider.p(jsonGenerator);
                } else {
                    h<Object> hVar3 = this.f10369h;
                    if (hVar3 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            hVar2 = serializerProvider.D(cls2, this.f10365d);
                            cls = cls2;
                        }
                        hVar = hVar2;
                    } else {
                        h<Object> hVar4 = hVar3;
                        hVar = hVar2;
                        hVar2 = hVar4;
                    }
                    if (typeSerializer == null) {
                        hVar2.f(next, jsonGenerator, serializerProvider);
                    } else {
                        hVar2.g(next, jsonGenerator, serializerProvider, typeSerializer);
                    }
                    hVar2 = hVar;
                }
            } while (it.hasNext());
        }
    }

    /* renamed from: C */
    public IterableSerializer x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        return new IterableSerializer(this, cVar, typeSerializer, hVar, bool);
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new IterableSerializer(this, this.f10365d, typeSerializer, this.f10369h, this.f10367f);
    }

    /* renamed from: y */
    public boolean u(Iterable<?> iterable) {
        if (iterable == null) {
            return false;
        }
        Iterator<?> it = iterable.iterator();
        if (!it.hasNext()) {
            return false;
        }
        it.next();
        if (!it.hasNext()) {
            return true;
        }
        return false;
    }

    /* renamed from: z */
    public boolean d(SerializerProvider serializerProvider, Iterable<?> iterable) {
        return !iterable.iterator().hasNext();
    }

    public IterableSerializer(IterableSerializer iterableSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((AsArraySerializerBase<?>) iterableSerializer, cVar, typeSerializer, hVar, bool);
    }
}
