package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import java.io.IOException;

public class v extends c.b {
    private static final long serialVersionUID = 1;

    /* renamed from: f  reason: collision with root package name */
    protected final Object f9786f;

    public v(n nVar, JavaType javaType, d dVar, Object obj) {
        super(nVar, javaType, (n) null, dVar, m.f10172i);
        this.f9786f = obj;
    }

    public Object e(DeserializationContext deserializationContext, Object obj) throws JsonMappingException {
        return deserializationContext.t(this.f9786f, this, obj);
    }

    public void f(DeserializationContext deserializationContext, Object obj) throws IOException {
        this.f9506e.o(obj, e(deserializationContext, obj));
    }
}
