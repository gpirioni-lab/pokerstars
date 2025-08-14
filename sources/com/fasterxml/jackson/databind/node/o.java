package com.fasterxml.jackson.databind.node;

import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.core.io.a;
import com.fasterxml.jackson.core.util.ByteArrayBuilder;
import com.fasterxml.jackson.databind.SerializerProvider;
import java.io.IOException;
import s6.c;

public class o extends ValueNode {

    /* renamed from: b  reason: collision with root package name */
    static final o f10239b = new o("");

    /* renamed from: a  reason: collision with root package name */
    protected final String f10240a;

    public o(String str) {
        this.f10240a = str;
    }

    protected static void G(StringBuilder sb2, String str) {
        sb2.append('\"');
        a.a(sb2, str);
        sb2.append('\"');
    }

    public static o I(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return f10239b;
        }
        return new o(str);
    }

    public String F() {
        return this.f10240a;
    }

    public byte[] H(Base64Variant base64Variant) throws IOException {
        String trim = this.f10240a.trim();
        ByteArrayBuilder byteArrayBuilder = new ByteArrayBuilder(((trim.length() * 3) << 2) + 4);
        try {
            base64Variant.a(trim, byteArrayBuilder);
            return byteArrayBuilder.L();
        } catch (IllegalArgumentException e10) {
            throw c.t((JsonParser) null, String.format("Cannot access contents of TextNode as binary due to broken Base64 encoding: %s", new Object[]{e10.getMessage()}), trim, byte[].class);
        }
    }

    public h c() {
        return h.VALUE_STRING;
    }

    public final void e(JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        String str = this.f10240a;
        if (str == null) {
            jsonGenerator.e1();
        } else {
            jsonGenerator.B1(str);
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof o)) {
            return ((o) obj).f10240a.equals(this.f10240a);
        }
        return false;
    }

    public String g() {
        return this.f10240a;
    }

    public int hashCode() {
        return this.f10240a.hashCode();
    }

    public byte[] i() throws IOException {
        return H(com.fasterxml.jackson.core.a.a());
    }

    public j s() {
        return j.STRING;
    }

    public String toString() {
        int length = this.f10240a.length();
        StringBuilder sb2 = new StringBuilder(length + 2 + (length >> 4));
        G(sb2, this.f10240a);
        return sb2.toString();
    }
}
