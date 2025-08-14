package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;

public abstract class StdConverter<IN, OUT> implements h<IN, OUT> {
    /* access modifiers changed from: protected */
    public JavaType _findConverterType(TypeFactory typeFactory) {
        JavaType i10 = typeFactory.j(getClass()).i(h.class);
        if (i10 != null && i10.g() >= 2) {
            return i10;
        }
        throw new IllegalStateException("Cannot find OUT type parameter for Converter of type " + getClass().getName());
    }

    public JavaType a(TypeFactory typeFactory) {
        return _findConverterType(typeFactory).f(0);
    }

    public JavaType b(TypeFactory typeFactory) {
        return _findConverterType(typeFactory).f(1);
    }
}
