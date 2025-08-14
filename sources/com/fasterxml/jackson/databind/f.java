package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Collection;

public abstract class f<T> implements i {

    public static abstract class a extends f<Object> {
        private a() {
        }
    }

    public T b(DeserializationContext deserializationContext) throws JsonMappingException {
        return k();
    }

    public abstract T d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException, com.fasterxml.jackson.core.f;

    public T e(JsonParser jsonParser, DeserializationContext deserializationContext, T t10) throws IOException {
        if (deserializationContext.a0(j.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return d(jsonParser, deserializationContext);
        }
        throw new UnsupportedOperationException("Cannot update object of type " + t10.getClass().getName() + " (by deserializer of type " + getClass().getName() + ")");
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.c(jsonParser, deserializationContext);
    }

    public SettableBeanProperty g(String str) {
        throw new IllegalArgumentException("Cannot handle managed/back reference '" + str + "': type: value deserializer of type " + getClass().getName() + " does not support them");
    }

    public com.fasterxml.jackson.databind.util.a h() {
        return com.fasterxml.jackson.databind.util.a.DYNAMIC;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return b(deserializationContext);
    }

    public Collection<Object> j() {
        return null;
    }

    @Deprecated
    public T k() {
        return null;
    }

    public l l() {
        return null;
    }

    public Class<?> m() {
        return null;
    }

    public boolean n() {
        return false;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return null;
    }

    public f<T> p(m mVar) {
        return this;
    }
}
