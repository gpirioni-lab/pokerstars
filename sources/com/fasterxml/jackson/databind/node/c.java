package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.a;
import com.fasterxml.jackson.core.f;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import java.util.Arrays;

public class c extends ValueNode {

    /* renamed from: b  reason: collision with root package name */
    static final c f10220b = new c(new byte[0]);

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f10221a;

    public c(byte[] bArr) {
        this.f10221a = bArr;
    }

    public static c G(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return f10220b;
        }
        return new c(bArr);
    }

    public h c() {
        return h.VALUE_EMBEDDED_OBJECT;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException, f {
        Base64Variant h10 = serializerProvider.d().h();
        byte[] bArr = this.f10221a;
        jsonGenerator.z0(h10, bArr, 0, bArr.length);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof c)) {
            return Arrays.equals(((c) obj).f10221a, this.f10221a);
        }
        return false;
    }

    public String g() {
        return a.a().f(this.f10221a, false);
    }

    public int hashCode() {
        byte[] bArr = this.f10221a;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    public byte[] i() {
        return this.f10221a;
    }

    public j s() {
        return j.BINARY;
    }

    public String toString() {
        return a.a().f(this.f10221a, true);
    }
}
