package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;

public class RawValue implements g {

    /* renamed from: a  reason: collision with root package name */
    protected Object f10570a;

    public RawValue(String str) {
        this.f10570a = str;
    }

    /* access modifiers changed from: protected */
    public void _serialize(JsonGenerator jsonGenerator) throws IOException {
        Object obj = this.f10570a;
        if (obj instanceof k) {
            jsonGenerator.u1((k) obj);
        } else {
            jsonGenerator.v1(String.valueOf(obj));
        }
    }

    public void a(JsonGenerator jsonGenerator) throws IOException {
        Object obj = this.f10570a;
        if (obj instanceof g) {
            jsonGenerator.writeObject(obj);
        } else {
            _serialize(jsonGenerator);
        }
    }

    public void d(JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        Object obj = this.f10570a;
        if (obj instanceof g) {
            ((g) obj).d(jsonGenerator, serializerProvider, typeSerializer);
        } else if (obj instanceof k) {
            e(jsonGenerator, serializerProvider);
        }
    }

    public void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object obj = this.f10570a;
        if (obj instanceof g) {
            ((g) obj).e(jsonGenerator, serializerProvider);
        } else {
            _serialize(jsonGenerator);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof RawValue)) {
            return false;
        }
        Object obj2 = this.f10570a;
        Object obj3 = ((RawValue) obj).f10570a;
        if (obj2 == obj3) {
            return true;
        }
        if (obj2 == null || !obj2.equals(obj3)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.f10570a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return String.format("[RawValue of type %s]", new Object[]{ClassUtil.d(this.f10570a)});
    }
}
