package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

public interface g {

    public static class a implements g {
    }

    f<?> a(ReferenceType referenceType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException;

    f<?> b(Class<?> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException;

    f<?> c(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, b bVar, i iVar, c cVar, f<?> fVar) throws JsonMappingException;

    f<?> d(JavaType javaType, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException;

    f<?> e(Class<? extends JsonNode> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException;

    f<?> f(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException;

    f<?> g(CollectionType collectionType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException;

    f<?> h(ArrayType arrayType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException;

    f<?> i(MapType mapType, DeserializationConfig deserializationConfig, b bVar, i iVar, c cVar, f<?> fVar) throws JsonMappingException;
}
