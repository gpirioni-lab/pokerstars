package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.n;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.b;

public class a extends VirtualBeanPropertyWriter {
    private static final long serialVersionUID = 1;

    /* renamed from: v  reason: collision with root package name */
    protected final String f10324v;

    protected a(String str, j jVar, b bVar, JavaType javaType) {
        this(str, jVar, bVar, javaType, jVar.n());
    }

    public static a B(String str, j jVar, b bVar, JavaType javaType) {
        return new a(str, jVar, bVar, javaType);
    }

    public VirtualBeanPropertyWriter A(e<?> eVar, AnnotatedClass annotatedClass, j jVar, JavaType javaType) {
        throw new IllegalStateException("Should not be called on this type");
    }

    /* access modifiers changed from: protected */
    public Object z(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws Exception {
        return serializerProvider.G(this.f10324v);
    }

    protected a(String str, j jVar, b bVar, JavaType javaType, n.b bVar2) {
        super(jVar, bVar, javaType, (h<?>) null, (TypeSerializer) null, (JavaType) null, bVar2, (Class<?>[]) null);
        this.f10324v = str;
    }
}
