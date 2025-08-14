package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.n;
import java.io.Serializable;
import s6.d;

public class k implements i, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final n f9753a;

    /* renamed from: b  reason: collision with root package name */
    protected final JavaType f9754b;

    protected k(n nVar, JavaType javaType) {
        this.f9753a = nVar;
        this.f9754b = javaType;
    }

    public static k a(c cVar) {
        return new k(cVar.d(), cVar.getType());
    }

    public static k c(JavaType javaType) {
        return new k((n) null, javaType);
    }

    public Object b(DeserializationContext deserializationContext) throws JsonMappingException {
        throw d.t(deserializationContext, this.f9753a, this.f9754b);
    }
}
