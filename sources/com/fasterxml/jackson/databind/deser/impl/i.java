package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.f;
import java.io.Serializable;

public class i implements com.fasterxml.jackson.databind.deser.i, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final f<?> f9748a;

    public i(f<?> fVar) {
        this.f9748a = fVar;
    }

    public Object b(DeserializationContext deserializationContext) throws JsonMappingException {
        return this.f9748a.i(deserializationContext);
    }
}
