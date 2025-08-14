package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;

public class p extends g0 {
    private static final long serialVersionUID = 1;

    public p(Class<?> cls) {
        super(cls);
    }

    public d0<Object> b(Class<?> cls) {
        return cls == this.f9004a ? this : new p(cls);
    }

    public Object c(Object obj) {
        throw new UnsupportedOperationException();
    }

    public d0.a f(Object obj) {
        if (obj == null) {
            return null;
        }
        return new d0.a(getClass(), this.f9004a, obj);
    }

    public d0<Object> h(Object obj) {
        return this;
    }
}
