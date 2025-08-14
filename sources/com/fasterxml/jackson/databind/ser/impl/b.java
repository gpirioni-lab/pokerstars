package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.std.BeanSerializerBase;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Set;

public class b extends BeanSerializerBase {
    private static final long serialVersionUID = 1;

    /* renamed from: m  reason: collision with root package name */
    protected final BeanSerializerBase f10325m;

    public b(BeanSerializerBase beanSerializerBase) {
        super(beanSerializerBase, (d) null);
        this.f10325m = beanSerializerBase;
    }

    private boolean C(SerializerProvider serializerProvider) {
        BeanPropertyWriter[] beanPropertyWriterArr;
        if (this.f10375e == null || serializerProvider.E() == null) {
            beanPropertyWriterArr = this.f10374d;
        } else {
            beanPropertyWriterArr = this.f10375e;
        }
        if (beanPropertyWriterArr.length == 1) {
            return true;
        }
        return false;
    }

    public BeanSerializerBase B(d dVar) {
        return this.f10325m.B(dVar);
    }

    /* access modifiers changed from: protected */
    public final void D(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        BeanPropertyWriter[] beanPropertyWriterArr;
        String str = "[anySetter]";
        if (this.f10375e == null || serializerProvider.E() == null) {
            beanPropertyWriterArr = this.f10374d;
        } else {
            beanPropertyWriterArr = this.f10375e;
        }
        try {
            for (BeanPropertyWriter beanPropertyWriter : beanPropertyWriterArr) {
                if (beanPropertyWriter == null) {
                    jsonGenerator.e1();
                } else {
                    beanPropertyWriter.r(obj, jsonGenerator, serializerProvider);
                }
            }
        } catch (Exception e10) {
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            t(serializerProvider, e10, obj, str);
        } catch (StackOverflowError e11) {
            JsonMappingException f10 = JsonMappingException.f(jsonGenerator, "Infinite recursion (StackOverflowError)", e11);
            if (0 != beanPropertyWriterArr.length) {
                str = beanPropertyWriterArr[0].getName();
            }
            f10.l(new JsonMappingException.a(obj, str));
            throw f10;
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: E */
    public b A(Set<String> set) {
        return new b(this, set);
    }

    public boolean e() {
        return false;
    }

    public final void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (!serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) || !C(serializerProvider)) {
            jsonGenerator.w1();
            jsonGenerator.V(obj);
            D(obj, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        D(obj, jsonGenerator, serializerProvider);
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        if (this.f10379i != null) {
            _serializeWithObjectId(obj, jsonGenerator, serializerProvider, typeSerializer);
            return;
        }
        jsonGenerator.V(obj);
        q6.b _typeIdDef = _typeIdDef(typeSerializer, obj, h.START_ARRAY);
        typeSerializer.g(jsonGenerator, _typeIdDef);
        D(obj, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, _typeIdDef);
    }

    public com.fasterxml.jackson.databind.h<Object> h(m mVar) {
        return this.f10325m.h(mVar);
    }

    public String toString() {
        return "BeanAsArraySerializer for " + c().getName();
    }

    /* access modifiers changed from: protected */
    public BeanSerializerBase u() {
        return this;
    }

    public BeanSerializerBase z(Object obj) {
        return new b(this, this.f10379i, obj);
    }

    protected b(BeanSerializerBase beanSerializerBase, Set<String> set) {
        super(beanSerializerBase, set);
        this.f10325m = beanSerializerBase;
    }

    protected b(BeanSerializerBase beanSerializerBase, d dVar, Object obj) {
        super(beanSerializerBase, dVar, obj);
        this.f10325m = beanSerializerBase;
    }
}
