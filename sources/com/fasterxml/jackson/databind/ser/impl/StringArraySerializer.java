package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.std.ArraySerializerBase;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;
import r6.a;

@a
public class StringArraySerializer extends ArraySerializerBase<String[]> {

    /* renamed from: f  reason: collision with root package name */
    private static final JavaType f10319f = TypeFactory.l().p(String.class);

    /* renamed from: g  reason: collision with root package name */
    public static final StringArraySerializer f10320g = new StringArraySerializer();

    /* renamed from: e  reason: collision with root package name */
    protected final h<Object> f10321e;

    protected StringArraySerializer() {
        super(String[].class);
        this.f10321e = null;
    }

    private void B(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<Object> hVar) throws IOException {
        for (String str : strArr) {
            if (str == null) {
                serializerProvider.p(jsonGenerator);
            } else {
                hVar.f(str, jsonGenerator, serializerProvider);
            }
        }
    }

    /* renamed from: A */
    public void w(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (r0 != 0) {
            h<Object> hVar = this.f10321e;
            if (hVar != null) {
                B(strArr, jsonGenerator, serializerProvider, hVar);
                return;
            }
            for (String str : strArr) {
                if (str == null) {
                    jsonGenerator.e1();
                } else {
                    jsonGenerator.B1(str);
                }
            }
        }
    }

    public h<?> _withResolved(c cVar, Boolean bool) {
        return new StringArraySerializer(this, cVar, this.f10321e, bool);
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return this;
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0041 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0042  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r5, com.fasterxml.jackson.databind.c r6) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r4 = this;
            r0 = 0
            if (r6 == 0) goto L_0x0018
            com.fasterxml.jackson.databind.AnnotationIntrospector r1 = r5.F()
            com.fasterxml.jackson.databind.introspect.d r2 = r6.a()
            if (r2 == 0) goto L_0x0018
            java.lang.Object r1 = r1.d(r2)
            if (r1 == 0) goto L_0x0018
            com.fasterxml.jackson.databind.h r1 = r5.c0(r2, r1)
            goto L_0x0019
        L_0x0018:
            r1 = r0
        L_0x0019:
            java.lang.Class<java.lang.String[]> r2 = java.lang.String[].class
            com.fasterxml.jackson.annotation.JsonFormat$a r3 = com.fasterxml.jackson.annotation.JsonFormat.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r2 = r4.m(r5, r6, r2, r3)
            if (r1 != 0) goto L_0x0025
            com.fasterxml.jackson.databind.h<java.lang.Object> r1 = r4.f10321e
        L_0x0025:
            com.fasterxml.jackson.databind.h r1 = r4.k(r5, r6, r1)
            if (r1 != 0) goto L_0x0031
            java.lang.Class<java.lang.String> r1 = java.lang.String.class
            com.fasterxml.jackson.databind.h r1 = r5.D(r1, r6)
        L_0x0031:
            boolean r5 = r4.p(r1)
            if (r5 == 0) goto L_0x0038
            goto L_0x0039
        L_0x0038:
            r0 = r1
        L_0x0039:
            com.fasterxml.jackson.databind.h<java.lang.Object> r5 = r4.f10321e
            if (r0 != r5) goto L_0x0042
            java.lang.Boolean r5 = r4.f10363d
            if (r2 != r5) goto L_0x0042
            return r4
        L_0x0042:
            com.fasterxml.jackson.databind.ser.impl.StringArraySerializer r5 = new com.fasterxml.jackson.databind.ser.impl.StringArraySerializer
            r5.<init>(r4, r6, r0, r2)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    /* renamed from: x */
    public boolean u(String[] strArr) {
        return strArr.length == 1;
    }

    /* renamed from: y */
    public boolean d(SerializerProvider serializerProvider, String[] strArr) {
        return strArr.length == 0;
    }

    /* renamed from: z */
    public final void f(String[] strArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int length = strArr.length;
        if (length != 1 || ((this.f10363d != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10363d != Boolean.TRUE)) {
            jsonGenerator.x1(length);
            w(strArr, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(strArr, jsonGenerator, serializerProvider);
    }

    public StringArraySerializer(StringArraySerializer stringArraySerializer, c cVar, h<?> hVar, Boolean bool) {
        super(stringArraySerializer, cVar, bool);
        this.f10321e = hVar;
    }
}
