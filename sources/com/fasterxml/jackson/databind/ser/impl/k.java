package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Set;

public class k extends BeanSerializerBase {
    private static final long serialVersionUID = 1;

    /* renamed from: m  reason: collision with root package name */
    protected final m f10358m;

    public k(BeanSerializerBase beanSerializerBase, m mVar) {
        super(beanSerializerBase, mVar);
        this.f10358m = mVar;
    }

    /* access modifiers changed from: protected */
    public BeanSerializerBase A(Set<String> set) {
        return new k(this, set);
    }

    public BeanSerializerBase B(d dVar) {
        return new k(this, dVar);
    }

    public boolean e() {
        return true;
    }

    public final void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.V(obj);
        if (this.f10379i != null) {
            _serializeWithObjectId(obj, jsonGenerator, serializerProvider, false);
        } else if (this.f10377g != null) {
            y(obj, jsonGenerator, serializerProvider);
        } else {
            x(obj, jsonGenerator, serializerProvider);
        }
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (serializerProvider.U(q.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            serializerProvider.j(c(), "Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
        }
        jsonGenerator.V(obj);
        if (this.f10379i != null) {
            _serializeWithObjectId(obj, jsonGenerator, serializerProvider, typeSerializer);
        } else if (this.f10377g != null) {
            y(obj, jsonGenerator, serializerProvider);
        } else {
            x(obj, jsonGenerator, serializerProvider);
        }
    }

    public h<Object> h(m mVar) {
        return new k((BeanSerializerBase) this, mVar);
    }

    public String toString() {
        return "UnwrappingBeanSerializer for " + c().getName();
    }

    /* access modifiers changed from: protected */
    public BeanSerializerBase u() {
        return this;
    }

    public BeanSerializerBase z(Object obj) {
        return new k(this, this.f10379i, obj);
    }

    public k(k kVar, d dVar) {
        super((BeanSerializerBase) kVar, dVar);
        this.f10358m = kVar.f10358m;
    }

    public k(k kVar, d dVar, Object obj) {
        super((BeanSerializerBase) kVar, dVar, obj);
        this.f10358m = kVar.f10358m;
    }

    protected k(k kVar, Set<String> set) {
        super((BeanSerializerBase) kVar, set);
        this.f10358m = kVar.f10358m;
    }
}
