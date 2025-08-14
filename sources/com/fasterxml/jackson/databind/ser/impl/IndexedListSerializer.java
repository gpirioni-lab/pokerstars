package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase;
import java.io.IOException;
import java.util.List;
import r6.a;

@a
public final class IndexedListSerializer extends AsArraySerializerBase<List<?>> {
    private static final long serialVersionUID = 1;

    public IndexedListSerializer(JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super((Class<?>) List.class, javaType, z10, typeSerializer, hVar);
    }

    /* renamed from: A */
    public final void f(List<?> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int size = list.size();
        if (size != 1 || ((this.f10367f != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10367f != Boolean.TRUE)) {
            jsonGenerator.x1(size);
            w(list, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(list, jsonGenerator, serializerProvider);
    }

    /* renamed from: B */
    public void w(List<?> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        h<Object> hVar2 = this.f10369h;
        if (hVar2 != null) {
            C(list, jsonGenerator, serializerProvider, hVar2);
        } else if (this.f10368g != null) {
            D(list, jsonGenerator, serializerProvider);
        } else {
            int size = list.size();
            if (size != 0) {
                try {
                    f fVar = this.f10370i;
                    for (int i10 = 0; i10 < size; i10++) {
                        Object obj = list.get(i10);
                        if (obj == null) {
                            serializerProvider.p(jsonGenerator);
                        } else {
                            Class<?> cls = obj.getClass();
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
                            m10.f(obj, jsonGenerator, serializerProvider);
                        }
                    }
                } catch (Exception e10) {
                    s(serializerProvider, e10, list, 0);
                }
            }
        }
    }

    public void C(List<?> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<Object> hVar) throws IOException {
        int size = list.size();
        if (size != 0) {
            TypeSerializer typeSerializer = this.f10368g;
            for (int i10 = 0; i10 < size; i10++) {
                Object obj = list.get(i10);
                if (obj == null) {
                    try {
                        serializerProvider.p(jsonGenerator);
                    } catch (Exception e10) {
                        s(serializerProvider, e10, list, i10);
                    }
                } else if (typeSerializer == null) {
                    hVar.f(obj, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    public void D(List<?> list, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        h<Object> hVar;
        int size = list.size();
        if (size != 0) {
            try {
                TypeSerializer typeSerializer = this.f10368g;
                f fVar = this.f10370i;
                for (int i10 = 0; i10 < size; i10++) {
                    Object obj = list.get(i10);
                    if (obj == null) {
                        serializerProvider.p(jsonGenerator);
                    } else {
                        Class<?> cls = obj.getClass();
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
                        m10.g(obj, jsonGenerator, serializerProvider, typeSerializer);
                    }
                }
            } catch (Exception e10) {
                s(serializerProvider, e10, list, 0);
            }
        }
    }

    /* renamed from: E */
    public IndexedListSerializer x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        return new IndexedListSerializer(this, cVar, typeSerializer, hVar, bool);
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new IndexedListSerializer(this, this.f10365d, typeSerializer, this.f10369h, this.f10367f);
    }

    /* renamed from: y */
    public boolean u(List<?> list) {
        return list.size() == 1;
    }

    /* renamed from: z */
    public boolean d(SerializerProvider serializerProvider, List<?> list) {
        return list.isEmpty();
    }

    public IndexedListSerializer(IndexedListSerializer indexedListSerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((AsArraySerializerBase<?>) indexedListSerializer, cVar, typeSerializer, hVar, bool);
    }
}
