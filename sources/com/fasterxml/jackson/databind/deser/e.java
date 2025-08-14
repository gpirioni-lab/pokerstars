package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.jsontype.d;
import java.io.IOException;

public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f9670a = new Object();

    public Object a(DeserializationContext deserializationContext, Class<?> cls, Object obj, Throwable th2) throws IOException {
        return f9670a;
    }

    @Deprecated
    public Object b(DeserializationContext deserializationContext, Class<?> cls, JsonParser jsonParser, String str) throws IOException {
        return f9670a;
    }

    public Object c(DeserializationContext deserializationContext, Class<?> cls, ValueInstantiator valueInstantiator, JsonParser jsonParser, String str) throws IOException {
        return b(deserializationContext, cls, jsonParser, str);
    }

    public JavaType d(DeserializationContext deserializationContext, JavaType javaType, d dVar, String str) throws IOException {
        return null;
    }

    public Object e(DeserializationContext deserializationContext, Class<?> cls, h hVar, JsonParser jsonParser, String str) throws IOException {
        return f9670a;
    }

    public boolean f(DeserializationContext deserializationContext, JsonParser jsonParser, f<?> fVar, Object obj, String str) throws IOException {
        return false;
    }

    public JavaType g(DeserializationContext deserializationContext, JavaType javaType, String str, d dVar, String str2) throws IOException {
        return null;
    }

    public Object h(DeserializationContext deserializationContext, Class<?> cls, String str, String str2) throws IOException {
        return f9670a;
    }

    public Object i(DeserializationContext deserializationContext, JavaType javaType, Object obj, JsonParser jsonParser) throws IOException {
        return f9670a;
    }

    public Object j(DeserializationContext deserializationContext, Class<?> cls, Number number, String str) throws IOException {
        return f9670a;
    }

    public Object k(DeserializationContext deserializationContext, Class<?> cls, String str, String str2) throws IOException {
        return f9670a;
    }
}
