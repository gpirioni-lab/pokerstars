package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.cfg.e;

public abstract class k {

    public interface a {
        Class<?> a(Class<?> cls);
    }

    protected k() {
    }

    public abstract b a(e<?> eVar, JavaType javaType, a aVar);

    public abstract b b(DeserializationConfig deserializationConfig, JavaType javaType, a aVar);

    public abstract b c(DeserializationConfig deserializationConfig, JavaType javaType, a aVar);

    public abstract b d(DeserializationConfig deserializationConfig, JavaType javaType, a aVar);

    public abstract b e(SerializationConfig serializationConfig, JavaType javaType, a aVar);
}
