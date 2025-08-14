package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.impl.f;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

public class CollectionSerializer extends AsArraySerializerBase<Collection<?>> {
    private static final long serialVersionUID = 1;

    public CollectionSerializer(JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super((Class<?>) Collection.class, javaType, z10, typeSerializer, hVar);
    }

    /* renamed from: A */
    public final void f(Collection<?> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = collection.size();
        if (size != 1 || ((this.f10367f != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10367f != Boolean.TRUE)) {
            jsonGenerator.x1(size);
            w(collection, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(collection, jsonGenerator, serializerProvider);
    }

    /* renamed from: B */
    public void w(Collection<?> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        jsonGenerator.V(collection);
        h<Object> hVar2 = this.f10369h;
        if (hVar2 != null) {
            C(collection, jsonGenerator, serializerProvider, hVar2);
            return;
        }
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            f fVar = this.f10370i;
            TypeSerializer typeSerializer = this.f10368g;
            int i10 = 0;
            do {
                try {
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
                    i10++;
                } catch (Exception e10) {
                    s(serializerProvider, e10, collection, i10);
                    return;
                }
            } while (it.hasNext());
        }
    }

    public void C(Collection<?> collection, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<Object> hVar) throws IOException {
        Iterator<?> it = collection.iterator();
        if (it.hasNext()) {
            TypeSerializer typeSerializer = this.f10368g;
            int i10 = 0;
            do {
                Object next = it.next();
                if (next == null) {
                    try {
                        serializerProvider.p(jsonGenerator);
                    } catch (Exception e10) {
                        s(serializerProvider, e10, collection, i10);
                    }
                } else if (typeSerializer == null) {
                    hVar.f(next, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(next, jsonGenerator, serializerProvider, typeSerializer);
                }
                i10++;
            } while (it.hasNext());
        }
    }

    /* renamed from: D */
    public CollectionSerializer x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        return new CollectionSerializer(this, cVar, typeSerializer, hVar, bool);
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new CollectionSerializer(this, this.f10365d, typeSerializer, this.f10369h, this.f10367f);
    }

    /* renamed from: y */
    public boolean u(Collection<?> collection) {
        return collection.size() == 1;
    }

    /* renamed from: z */
    public boolean d(SerializerProvider serializerProvider, Collection<?> collection) {
        return collection.isEmpty();
    }

    public CollectionSerializer(CollectionSerializer collectionSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((AsArraySerializerBase<?>) collectionSerializer, cVar, typeSerializer, hVar, bool);
    }
}
