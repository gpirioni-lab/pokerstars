package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.net.InetAddress;
import q6.b;

public class f extends q<InetAddress> implements com.fasterxml.jackson.databind.ser.f {

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f10447c;

    public f() {
        this(false);
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0025 A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r2, com.fasterxml.jackson.databind.c r3) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r1 = this;
            java.lang.Class r0 = r1.c()
            com.fasterxml.jackson.annotation.JsonFormat$Value r2 = r1.n(r2, r3, r0)
            if (r2 == 0) goto L_0x001a
            com.fasterxml.jackson.annotation.JsonFormat$c r2 = r2.f()
            boolean r3 = r2.isNumeric()
            if (r3 != 0) goto L_0x0018
            com.fasterxml.jackson.annotation.JsonFormat$c r3 = com.fasterxml.jackson.annotation.JsonFormat.c.ARRAY
            if (r2 != r3) goto L_0x001a
        L_0x0018:
            r2 = 1
            goto L_0x001b
        L_0x001a:
            r2 = 0
        L_0x001b:
            boolean r3 = r1.f10447c
            if (r2 == r3) goto L_0x0025
            com.fasterxml.jackson.databind.ser.std.f r3 = new com.fasterxml.jackson.databind.ser.std.f
            r3.<init>(r2)
            return r3
        L_0x0025:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.f.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    /* renamed from: u */
    public void f(InetAddress inetAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        String str;
        if (this.f10447c) {
            str = inetAddress.getHostAddress();
        } else {
            str = inetAddress.toString().trim();
            int indexOf = str.indexOf(47);
            if (indexOf >= 0) {
                if (indexOf == 0) {
                    str = str.substring(1);
                } else {
                    str = str.substring(0, indexOf);
                }
            }
        }
        jsonGenerator.B1(str);
    }

    /* renamed from: v */
    public void g(InetAddress inetAddress, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.f(inetAddress, InetAddress.class, h.VALUE_STRING));
        f(inetAddress, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    public f(boolean z10) {
        super(InetAddress.class);
        this.f10447c = z10;
    }
}
