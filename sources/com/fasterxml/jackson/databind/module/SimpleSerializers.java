package com.fasterxml.jackson.databind.module;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.l;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionLikeType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapLikeType;
import com.fasterxml.jackson.databind.type.MapType;
import com.fasterxml.jackson.databind.type.a;
import java.io.Serializable;
import java.util.HashMap;

public class SimpleSerializers extends l.a implements Serializable {
    private static final long serialVersionUID = 8531646511998456779L;

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<a, h<?>> f10195a = null;

    /* renamed from: b  reason: collision with root package name */
    protected HashMap<a, h<?>> f10196b = null;

    /* renamed from: c  reason: collision with root package name */
    protected boolean f10197c = false;

    /* access modifiers changed from: protected */
    public void _addSerializer(Class<?> cls, h<?> hVar) {
        a aVar = new a(cls);
        if (cls.isInterface()) {
            if (this.f10196b == null) {
                this.f10196b = new HashMap<>();
            }
            this.f10196b.put(aVar, hVar);
            return;
        }
        if (this.f10195a == null) {
            this.f10195a = new HashMap<>();
        }
        this.f10195a.put(aVar, hVar);
        if (cls == Enum.class) {
            this.f10197c = true;
        }
    }

    /* access modifiers changed from: protected */
    public h<?> _findInterfaceMapping(Class<?> cls, a aVar) {
        for (Class cls2 : cls.getInterfaces()) {
            aVar.c(cls2);
            h<?> hVar = this.f10196b.get(aVar);
            if (hVar != null) {
                return hVar;
            }
            h<?> _findInterfaceMapping = _findInterfaceMapping(cls2, aVar);
            if (_findInterfaceMapping != null) {
                return _findInterfaceMapping;
            }
        }
        return null;
    }

    public h<?> b(SerializationConfig serializationConfig, MapLikeType mapLikeType, b bVar, h<Object> hVar, TypeSerializer typeSerializer, h<Object> hVar2) {
        return c(serializationConfig, mapLikeType, bVar);
    }

    public h<?> c(SerializationConfig serializationConfig, JavaType javaType, b bVar) {
        h<?> _findInterfaceMapping;
        h<?> hVar;
        Class p10 = javaType.p();
        a aVar = new a(p10);
        if (p10.isInterface()) {
            HashMap<a, h<?>> hashMap = this.f10196b;
            if (!(hashMap == null || (hVar = hashMap.get(aVar)) == null)) {
                return hVar;
            }
        } else {
            HashMap<a, h<?>> hashMap2 = this.f10195a;
            if (hashMap2 != null) {
                h<?> hVar2 = hashMap2.get(aVar);
                if (hVar2 != null) {
                    return hVar2;
                }
                if (this.f10197c && javaType.D()) {
                    aVar.c(Enum.class);
                    h<?> hVar3 = this.f10195a.get(aVar);
                    if (hVar3 != null) {
                        return hVar3;
                    }
                }
                for (Class cls = p10; cls != null; cls = cls.getSuperclass()) {
                    aVar.c(cls);
                    h<?> hVar4 = this.f10195a.get(aVar);
                    if (hVar4 != null) {
                        return hVar4;
                    }
                }
            }
        }
        if (this.f10196b == null) {
            return null;
        }
        h<?> _findInterfaceMapping2 = _findInterfaceMapping(p10, aVar);
        if (_findInterfaceMapping2 != null) {
            return _findInterfaceMapping2;
        }
        if (p10.isInterface()) {
            return null;
        }
        do {
            p10 = p10.getSuperclass();
            if (p10 == null) {
                return null;
            }
            _findInterfaceMapping = _findInterfaceMapping(p10, aVar);
        } while (_findInterfaceMapping == null);
        return _findInterfaceMapping;
    }

    public h<?> d(SerializationConfig serializationConfig, MapType mapType, b bVar, h<Object> hVar, TypeSerializer typeSerializer, h<Object> hVar2) {
        return c(serializationConfig, mapType, bVar);
    }

    public h<?> e(SerializationConfig serializationConfig, CollectionLikeType collectionLikeType, b bVar, TypeSerializer typeSerializer, h<Object> hVar) {
        return c(serializationConfig, collectionLikeType, bVar);
    }

    public h<?> f(SerializationConfig serializationConfig, ArrayType arrayType, b bVar, TypeSerializer typeSerializer, h<Object> hVar) {
        return c(serializationConfig, arrayType, bVar);
    }

    public h<?> g(SerializationConfig serializationConfig, CollectionType collectionType, b bVar, TypeSerializer typeSerializer, h<Object> hVar) {
        return c(serializationConfig, collectionType, bVar);
    }
}
