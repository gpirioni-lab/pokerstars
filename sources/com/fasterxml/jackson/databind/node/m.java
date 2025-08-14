package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;

public final class m extends ValueNode {

    /* renamed from: a  reason: collision with root package name */
    public static final m f10238a = new m();

    protected m() {
    }

    public static m G() {
        return f10238a;
    }

    public h c() {
        return h.VALUE_NULL;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        serializerProvider.p(jsonGenerator);
    }

    public boolean equals(Object obj) {
        return obj == this;
    }

    public String g() {
        return "null";
    }

    public int hashCode() {
        return j.NULL.ordinal();
    }

    public j s() {
        return j.NULL;
    }
}
