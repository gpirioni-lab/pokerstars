package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.g;
import com.fasterxml.jackson.databind.util.RawValue;
import java.io.IOException;

public class POJONode extends ValueNode {

    /* renamed from: a  reason: collision with root package name */
    protected final Object f10209a;

    public POJONode(Object obj) {
        this.f10209a = obj;
    }

    public Object G() {
        return this.f10209a;
    }

    /* access modifiers changed from: protected */
    public boolean _pojoEquals(POJONode pOJONode) {
        Object obj = this.f10209a;
        if (obj != null) {
            return obj.equals(pOJONode.f10209a);
        }
        if (pOJONode.f10209a == null) {
            return true;
        }
        return false;
    }

    public h c() {
        return h.VALUE_EMBEDDED_OBJECT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        Object obj = this.f10209a;
        if (obj == null) {
            serializerProvider.p(jsonGenerator);
        } else if (obj instanceof g) {
            ((g) obj).e(jsonGenerator, serializerProvider);
        } else {
            serializerProvider.q(obj, jsonGenerator);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof POJONode)) {
            return _pojoEquals((POJONode) obj);
        }
        return false;
    }

    public String g() {
        Object obj = this.f10209a;
        return obj == null ? "null" : obj.toString();
    }

    public int hashCode() {
        return this.f10209a.hashCode();
    }

    public byte[] i() throws IOException {
        Object obj = this.f10209a;
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        return super.i();
    }

    public j s() {
        return j.POJO;
    }

    public String toString() {
        Object obj = this.f10209a;
        if (obj instanceof byte[]) {
            return String.format("(binary value of %d bytes)", new Object[]{Integer.valueOf(((byte[]) obj).length)});
        } else if (!(obj instanceof RawValue)) {
            return String.valueOf(obj);
        } else {
            return String.format("(raw value '%s')", new Object[]{((RawValue) obj).toString()});
        }
    }
}
