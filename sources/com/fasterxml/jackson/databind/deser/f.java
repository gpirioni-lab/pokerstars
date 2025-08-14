package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;

public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    protected static final g[] f9671a = new g[0];

    public abstract com.fasterxml.jackson.databind.f<?> a(DeserializationContext deserializationContext, ArrayType arrayType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<Object> b(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<Object> c(DeserializationContext deserializationContext, JavaType javaType, b bVar, Class<?> cls) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> d(DeserializationContext deserializationContext, CollectionType collectionType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> e(DeserializationContext deserializationContext, CollectionLikeType collectionLikeType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> f(DeserializationContext deserializationContext, JavaType javaType, b bVar) throws JsonMappingException;

    public abstract i g(DeserializationContext deserializationContext, JavaType javaType) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> h(DeserializationContext deserializationContext, MapType mapType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> i(DeserializationContext deserializationContext, MapLikeType mapLikeType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> j(DeserializationContext deserializationContext, ReferenceType referenceType, b bVar) throws JsonMappingException;

    public abstract com.fasterxml.jackson.databind.f<?> k(DeserializationConfig deserializationConfig, JavaType javaType, b bVar) throws JsonMappingException;

    public abstract c l(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException;

    public abstract JavaType m(DeserializationConfig deserializationConfig, JavaType javaType) throws JsonMappingException;
}
