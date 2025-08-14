package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.jsontype.e;
import java.util.Collection;

public interface e<T extends e<T>> {
    T a(boolean z10);

    c b(DeserializationConfig deserializationConfig, JavaType javaType, Collection<a> collection);

    T c(x.b bVar, d dVar);

    T d(String str);

    T e(Class<?> cls);

    TypeSerializer f(SerializationConfig serializationConfig, JavaType javaType, Collection<a> collection);

    T g(x.a aVar);

    Class<?> h();
}
