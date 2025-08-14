package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;

public abstract class k {
    public abstract h<Object> a(SerializationConfig serializationConfig, JavaType javaType, h<Object> hVar) throws JsonMappingException;

    public abstract h<Object> b(SerializerProvider serializerProvider, JavaType javaType) throws JsonMappingException;

    public abstract TypeSerializer c(SerializationConfig serializationConfig, JavaType javaType) throws JsonMappingException;
}
