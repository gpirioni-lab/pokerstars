package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import java.io.IOException;

@r6.a
public final class a extends q<Object> implements f {
    private static final long serialVersionUID = 1;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f10445c;

    /* renamed from: com.fasterxml.jackson.databind.ser.std.a$a  reason: collision with other inner class name */
    static final class C0133a extends q<Object> implements f {
        private static final long serialVersionUID = 1;

        /* renamed from: c  reason: collision with root package name */
        protected final boolean f10446c;

        /* JADX WARNING: Illegal instructions before constructor call */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public C0133a(boolean r3) {
            /*
                r2 = this;
                if (r3 == 0) goto L_0x0005
                java.lang.Class r0 = java.lang.Boolean.TYPE
                goto L_0x0007
            L_0x0005:
                java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
            L_0x0007:
                r1 = 0
                r2.<init>(r0, r1)
                r2.f10446c = r3
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.a.C0133a.<init>(boolean):void");
        }

        public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
            JsonFormat.Value n10 = n(serializerProvider, cVar, Boolean.class);
            if (n10 == null || n10.f().isNumeric()) {
                return this;
            }
            return new a(this.f10446c);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.h1(Boolean.FALSE.equals(obj) ^ true ? 1 : 0);
        }

        public final void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
            jsonGenerator.X0(Boolean.TRUE.equals(obj));
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(boolean r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L_0x0005
            java.lang.Class r0 = java.lang.Boolean.TYPE
            goto L_0x0007
        L_0x0005:
            java.lang.Class<java.lang.Boolean> r0 = java.lang.Boolean.class
        L_0x0007:
            r1 = 0
            r2.<init>(r0, r1)
            r2.f10445c = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.a.<init>(boolean):void");
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        JsonFormat.Value n10 = n(serializerProvider, cVar, Boolean.class);
        if (n10 == null || !n10.f().isNumeric()) {
            return this;
        }
        return new C0133a(this.f10445c);
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        jsonGenerator.X0(Boolean.TRUE.equals(obj));
    }

    public final void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.X0(Boolean.TRUE.equals(obj));
    }
}
