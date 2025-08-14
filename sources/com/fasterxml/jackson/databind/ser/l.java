package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

public interface l {

    public static class a implements l {
        public h<?> a(SerializationConfig serializationConfig, ReferenceType referenceType, b bVar, TypeSerializer typeSerializer, h<Object> hVar) {
            return c(serializationConfig, referenceType, bVar);
        }

        public h<?> c(SerializationConfig serializationConfig, JavaType javaType, b bVar) {
            throw null;
        }
    }

    h<?> a(SerializationConfig serializationConfig, ReferenceType referenceType, b bVar, TypeSerializer typeSerializer, h<Object> hVar);

    h<?> b(SerializationConfig serializationConfig, MapLikeType mapLikeType, b bVar, h<Object> hVar, TypeSerializer typeSerializer, h<Object> hVar2);

    h<?> c(SerializationConfig serializationConfig, JavaType javaType, b bVar);

    h<?> d(SerializationConfig serializationConfig, MapType mapType, b bVar, h<Object> hVar, TypeSerializer typeSerializer, h<Object> hVar2);

    h<?> e(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, b bVar, TypeSerializer typeSerializer, h<Object> hVar);

    h<?> f(SerializationConfig serializationConfig, ArrayType arrayType, b bVar, TypeSerializer typeSerializer, h<Object> hVar);

    h<?> g(SerializationConfig serializationConfig, CollectionType collectionType, b bVar, TypeSerializer typeSerializer, h<Object> hVar);
}
