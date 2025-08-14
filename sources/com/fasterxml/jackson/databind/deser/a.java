package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import java.util.List;

public abstract class a {
    public f<?> a(DeserializationConfig deserializationConfig, ArrayType arrayType, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> b(DeserializationConfig deserializationConfig, CollectionType collectionType, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> c(DeserializationConfig deserializationConfig, CollectionLikeType collectionLikeType, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> d(DeserializationConfig deserializationConfig, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> e(DeserializationConfig deserializationConfig, JavaType javaType, b bVar, f<?> fVar) {
        return fVar;
    }

    public i f(DeserializationConfig deserializationConfig, JavaType javaType, i iVar) {
        return iVar;
    }

    public f<?> g(DeserializationConfig deserializationConfig, MapType mapType, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> h(DeserializationConfig deserializationConfig, MapLikeType mapLikeType, b bVar, f<?> fVar) {
        return fVar;
    }

    public f<?> i(DeserializationConfig deserializationConfig, ReferenceType referenceType, b bVar, f<?> fVar) {
        return fVar;
    }

    public BeanDeserializerBuilder j(DeserializationConfig deserializationConfig, b bVar, BeanDeserializerBuilder beanDeserializerBuilder) {
        return beanDeserializerBuilder;
    }

    public List<j> k(DeserializationConfig deserializationConfig, b bVar, List<j> list) {
        return list;
    }
}
