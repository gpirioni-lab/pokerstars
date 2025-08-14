package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import java.util.List;

public abstract class e {
    public List<BeanPropertyWriter> a(SerializationConfig serializationConfig, b bVar, List<BeanPropertyWriter> list) {
        return list;
    }

    public h<?> b(SerializationConfig serializationConfig, ArrayType arrayType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> c(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> d(SerializationConfig serializationConfig, CollectionType collectionType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> e(SerializationConfig serializationConfig, JavaType javaType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> f(SerializationConfig serializationConfig, JavaType javaType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> g(SerializationConfig serializationConfig, MapLikeType mapLikeType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> h(SerializationConfig serializationConfig, MapType mapType, b bVar, h<?> hVar) {
        return hVar;
    }

    public h<?> i(SerializationConfig serializationConfig, b bVar, h<?> hVar) {
        return hVar;
    }

    public List<BeanPropertyWriter> j(SerializationConfig serializationConfig, b bVar, List<BeanPropertyWriter> list) {
        return list;
    }

    public d k(SerializationConfig serializationConfig, b bVar, d dVar) {
        return dVar;
    }
}
