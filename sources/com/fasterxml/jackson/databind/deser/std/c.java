package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.f;
import java.util.concurrent.atomic.AtomicReference;

public class c extends k<AtomicReference<Object>> {
    private static final long serialVersionUID = 1;

    public c(JavaType javaType, ValueInstantiator valueInstantiator, com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) {
        super(javaType, valueInstantiator, cVar, fVar);
    }

    /* renamed from: H */
    public AtomicReference<Object> b(DeserializationContext deserializationContext) {
        return new AtomicReference<>();
    }

    /* renamed from: I */
    public Object D(AtomicReference<Object> atomicReference) {
        return atomicReference.get();
    }

    /* renamed from: J */
    public AtomicReference<Object> E(Object obj) {
        return new AtomicReference<>(obj);
    }

    /* renamed from: K */
    public AtomicReference<Object> F(AtomicReference<Object> atomicReference, Object obj) {
        atomicReference.set(obj);
        return atomicReference;
    }

    /* renamed from: L */
    public c G(com.fasterxml.jackson.databind.jsontype.c cVar, f<?> fVar) {
        return new c(this.f9945d, this.f9946e, cVar, fVar);
    }

    public Object i(DeserializationContext deserializationContext) {
        return new AtomicReference();
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }
}
