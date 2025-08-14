package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.ser.impl.b;
import com.fasterxml.jackson.databind.ser.impl.d;
import com.fasterxml.jackson.databind.ser.impl.k;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Set;

public class c extends BeanSerializerBase {
    private static final long serialVersionUID = 29;

    public c(JavaType javaType, d dVar, BeanPropertyWriter[] beanPropertyWriterArr, BeanPropertyWriter[] beanPropertyWriterArr2) {
        super(javaType, dVar, beanPropertyWriterArr, beanPropertyWriterArr2);
    }

    public static c C(JavaType javaType) {
        return new c(javaType, (d) null, BeanSerializerBase.f10372l, (BeanPropertyWriter[]) null);
    }

    /* access modifiers changed from: protected */
    public BeanSerializerBase A(Set<String> set) {
        return new c(this, set);
    }

    public BeanSerializerBase B(d dVar) {
        return new c(this, dVar, this.f10377g);
    }

    public final void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (this.f10379i != null) {
            jsonGenerator.V(obj);
            _serializeWithObjectId(obj, jsonGenerator, serializerProvider, true);
            return;
        }
        jsonGenerator.z1(obj);
        if (this.f10377g != null) {
            y(obj, jsonGenerator, serializerProvider);
        } else {
            x(obj, jsonGenerator, serializerProvider);
        }
        jsonGenerator.a1();
    }

    public h<Object> h(m mVar) {
        return new k((BeanSerializerBase) this, mVar);
    }

    public String toString() {
        return "BeanSerializer for " + c().getName();
    }

    /* access modifiers changed from: protected */
    public BeanSerializerBase u() {
        if (this.f10379i == null && this.f10376f == null && this.f10377g == null) {
            return new b(this);
        }
        return this;
    }

    public BeanSerializerBase z(Object obj) {
        return new c(this, this.f10379i, obj);
    }

    protected c(BeanSerializerBase beanSerializerBase, d dVar, Object obj) {
        super(beanSerializerBase, dVar, obj);
    }

    protected c(BeanSerializerBase beanSerializerBase, Set<String> set) {
        super(beanSerializerBase, set);
    }
}
