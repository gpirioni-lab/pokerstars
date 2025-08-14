package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.io.e;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.util.m;
import java.util.Iterator;
import java.util.Map;

public class UnwrappingBeanPropertyWriter extends BeanPropertyWriter {
    private static final long serialVersionUID = 1;

    /* renamed from: v  reason: collision with root package name */
    protected final m f10323v;

    public UnwrappingBeanPropertyWriter(BeanPropertyWriter beanPropertyWriter, m mVar) {
        super(beanPropertyWriter);
        this.f10323v = mVar;
    }

    /* access modifiers changed from: protected */
    public void _depositSchemaProperty(ObjectNode objectNode, JsonNode jsonNode) {
        JsonNode r10 = jsonNode.r("properties");
        if (r10 != null) {
            Iterator<Map.Entry<String, JsonNode>> o10 = r10.o();
            while (o10.hasNext()) {
                Map.Entry next = o10.next();
                String str = (String) next.getKey();
                m mVar = this.f10323v;
                if (mVar != null) {
                    str = mVar.c(str);
                }
                objectNode.K(str, (JsonNode) next.getValue());
            }
        }
    }

    /* access modifiers changed from: protected */
    public h<Object> _findAndAddDynamic(f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        h<Object> hVar;
        JavaType javaType = this.f10258h;
        if (javaType != null) {
            hVar = serializerProvider.B(serializerProvider.a(javaType, cls), this);
        } else {
            hVar = serializerProvider.D(cls, this);
        }
        m mVar = this.f10323v;
        if (hVar.e() && (hVar instanceof k)) {
            mVar = m.a(mVar, ((k) hVar).f10358m);
        }
        h<Object> h10 = hVar.h(mVar);
        this.f10266p = this.f10266p.l(cls, h10);
        return h10;
    }

    /* access modifiers changed from: protected */
    public UnwrappingBeanPropertyWriter _new(m mVar, e eVar) {
        return new UnwrappingBeanPropertyWriter(this, mVar, eVar);
    }

    public void h(h<Object> hVar) {
        if (hVar != null) {
            m mVar = this.f10323v;
            if (hVar.e() && (hVar instanceof k)) {
                mVar = m.a(mVar, ((k) hVar).f10358m);
            }
            hVar = hVar.h(mVar);
        }
        super.h(hVar);
    }

    public void s(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        Object k10 = k(obj);
        if (k10 != null) {
            h<Object> hVar = this.f10263m;
            if (hVar == null) {
                Class<?> cls = k10.getClass();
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
                    if (hVar.d(serializerProvider, k10)) {
                        return;
                    }
                } else if (obj2.equals(k10)) {
                    return;
                }
            }
            if (k10 != obj || !_handleSelfReference(obj, jsonGenerator, serializerProvider, hVar)) {
                if (!hVar.e()) {
                    jsonGenerator.c1(this.f10254d);
                }
                TypeSerializer typeSerializer = this.f10265o;
                if (typeSerializer == null) {
                    hVar.f(k10, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(k10, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        }
    }

    /* renamed from: z */
    public UnwrappingBeanPropertyWriter q(m mVar) {
        return _new(m.a(mVar, this.f10323v), new e(mVar.c(this.f10254d.getValue())));
    }

    protected UnwrappingBeanPropertyWriter(UnwrappingBeanPropertyWriter unwrappingBeanPropertyWriter, m mVar, e eVar) {
        super((BeanPropertyWriter) unwrappingBeanPropertyWriter, eVar);
        this.f10323v = mVar;
    }
}
