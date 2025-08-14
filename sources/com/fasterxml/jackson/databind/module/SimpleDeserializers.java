package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.g;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.ReferenceType;
import com.fasterxml.jackson.databind.type.a;
import java.io.Serializable;
import java.util.HashMap;

public class SimpleDeserializers implements g, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<a, f<?>> f10183a = null;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f10184b = false;

    private final f<?> _find(JavaType javaType) {
        HashMap<a, f<?>> hashMap = this.f10183a;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(new a(javaType.p()));
    }

    public f<?> a(ReferenceType referenceType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(referenceType);
    }

    public f<?> b(Class<?> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        HashMap<a, f<?>> hashMap = this.f10183a;
        if (hashMap == null) {
            return null;
        }
        f<?> fVar = hashMap.get(new a(cls));
        if (fVar != null || !this.f10184b || !cls.isEnum()) {
            return fVar;
        }
        return this.f10183a.get(new a(Enum.class));
    }

    public f<?> c(MapLikeType mapLikeType, DeserializationConfig deserializationConfig, b bVar, i iVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(mapLikeType);
    }

    public f<?> d(JavaType javaType, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        return _find(javaType);
    }

    public f<?> e(Class<? extends JsonNode> cls, DeserializationConfig deserializationConfig, b bVar) throws JsonMappingException {
        HashMap<a, f<?>> hashMap = this.f10183a;
        if (hashMap == null) {
            return null;
        }
        return hashMap.get(new a(cls));
    }

    public f<?> f(CollectionLikeType collectionLikeType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(collectionLikeType);
    }

    public f<?> g(CollectionType collectionType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(collectionType);
    }

    public f<?> h(ArrayType arrayType, DeserializationConfig deserializationConfig, b bVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(arrayType);
    }

    public f<?> i(MapType mapType, DeserializationConfig deserializationConfig, b bVar, i iVar, c cVar, f<?> fVar) throws JsonMappingException {
        return _find(mapType);
    }
}
