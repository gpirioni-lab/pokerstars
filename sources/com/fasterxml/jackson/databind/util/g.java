package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import java.io.IOException;

public class g extends ValueInstantiator {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f10623a;

    public g(Object obj) {
        this.f10623a = obj;
    }

    public Class<?> B() {
        return this.f10623a.getClass();
    }

    public boolean h() {
        return true;
    }

    public boolean j() {
        return true;
    }

    public Object s(DeserializationContext deserializationContext) throws IOException {
        return this.f10623a;
    }
}
