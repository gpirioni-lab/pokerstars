package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.util.b;

public abstract class VirtualBeanPropertyWriter extends BeanPropertyWriter {
    private static final long serialVersionUID = 1;

    protected VirtualBeanPropertyWriter() {
    }

    protected static boolean _suppressNulls(n.b bVar) {
        n.a h10;
        if (bVar == null || (h10 = bVar.h()) == n.a.ALWAYS || h10 == n.a.USE_DEFAULTS) {
            return false;
        }
        return true;
    }

    protected static Object _suppressableValue(n.b bVar) {
        if (bVar == null) {
            return Boolean.FALSE;
        }
        n.a h10 = bVar.h();
        if (h10 == n.a.ALWAYS || h10 == n.a.NON_NULL || h10 == n.a.USE_DEFAULTS) {
            return null;
        }
        return BeanPropertyWriter.f10253u;
    }

    public abstract VirtualBeanPropertyWriter A(e<?> eVar, AnnotatedClass annotatedClass, j jVar, JavaType javaType);

    public void r(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object z10 = z(obj, jsonGenerator, serializerProvider);
        if (z10 == null) {
            h<Object> hVar = this.f10264n;
            if (hVar != null) {
                hVar.f(null, jsonGenerator, serializerProvider);
            } else {
                jsonGenerator.e1();
            }
        } else {
            h<Object> hVar2 = this.f10263m;
            if (hVar2 == null) {
                Class<?> cls = z10.getClass();
                f fVar = this.f10266p;
                h<Object> m10 = fVar.m(cls);
                if (m10 == null) {
                    hVar2 = _findAndAddDynamic(fVar, cls, serializerProvider);
                } else {
                    hVar2 = m10;
                }
            }
            Object obj2 = this.f10268r;
            if (obj2 != null) {
                if (BeanPropertyWriter.f10253u == obj2) {
                    if (hVar2.d(serializerProvider, z10)) {
                        u(obj, jsonGenerator, serializerProvider);
                        return;
                    }
                } else if (obj2.equals(z10)) {
                    u(obj, jsonGenerator, serializerProvider);
                    return;
                }
            }
            if (z10 != obj || !_handleSelfReference(obj, jsonGenerator, serializerProvider, hVar2)) {
                TypeSerializer typeSerializer = this.f10265o;
                if (typeSerializer == null) {
                    hVar2.f(z10, jsonGenerator, serializerProvider);
                } else {
                    hVar2.g(z10, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    public void s(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object z10 = z(obj, jsonGenerator, serializerProvider);
        if (z10 != null) {
            h<Object> hVar = this.f10263m;
            if (hVar == null) {
                Class<?> cls = z10.getClass();
                f fVar = this.f10266p;
                h<Object> m10 = fVar.m(cls);
                if (m10 == null) {
                    hVar = _findAndAddDynamic(fVar, cls, serializerProvider);
                } else {
                    hVar = m10;
                }
            }
            Object obj2 = this.f10268r;
            if (obj2 != null) {
                if (BeanPropertyWriter.f10253u == obj2) {
                    if (hVar.d(serializerProvider, z10)) {
                        return;
                    }
                } else if (obj2.equals(z10)) {
                    return;
                }
            }
            if (z10 != obj || !_handleSelfReference(obj, jsonGenerator, serializerProvider, hVar)) {
                jsonGenerator.c1(this.f10254d);
                TypeSerializer typeSerializer = this.f10265o;
                if (typeSerializer == null) {
                    hVar.f(z10, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(z10, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        } else if (this.f10264n != null) {
            jsonGenerator.c1(this.f10254d);
            this.f10264n.f(null, jsonGenerator, serializerProvider);
        }
    }

    /* access modifiers changed from: protected */
    public abstract Object z(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception;

    protected VirtualBeanPropertyWriter(j jVar, b bVar, JavaType javaType, h<?> hVar, TypeSerializer typeSerializer, JavaType javaType2, n.b bVar2, Class<?>[] clsArr) {
        super(jVar, jVar.z(), bVar, javaType, hVar, typeSerializer, javaType2, _suppressNulls(bVar2), _suppressableValue(bVar2), clsArr);
    }
}
