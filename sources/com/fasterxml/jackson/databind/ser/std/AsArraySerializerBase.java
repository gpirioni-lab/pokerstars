package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.ContainerSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.impl.f;
import java.io.IOException;
import q6.b;

public abstract class AsArraySerializerBase<T> extends ContainerSerializer<T> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected final JavaType f10364c;

    /* renamed from: d  reason: collision with root package name */
    protected final c f10365d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f10366e;

    /* renamed from: f  reason: collision with root package name */
    protected final Boolean f10367f;

    /* renamed from: g  reason: collision with root package name */
    protected final TypeSerializer f10368g;

    /* renamed from: h  reason: collision with root package name */
    protected final h<Object> f10369h;

    /* renamed from: i  reason: collision with root package name */
    protected com.fasterxml.jackson.databind.ser.impl.f f10370i;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    protected AsArraySerializerBase(Class<?> cls, JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super(cls, false);
        boolean z11 = false;
        this.f10364c = javaType;
        if (z10 || (javaType != null && javaType.E())) {
            z11 = true;
        }
        this.f10366e = z11;
        this.f10368g = typeSerializer;
        this.f10365d = null;
        this.f10369h = hVar;
        this.f10370i = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10367f = null;
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(com.fasterxml.jackson.databind.ser.impl.f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d k10 = fVar.k(cls, serializerProvider, this.f10365d);
        com.fasterxml.jackson.databind.ser.impl.f fVar2 = k10.f10342b;
        if (fVar != fVar2) {
            this.f10370i = fVar2;
        }
        return k10.f10341a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0060 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0061  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r6, com.fasterxml.jackson.databind.c r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r0 = r5.f10368g
            if (r0 == 0) goto L_0x0008
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r0 = r0.a(r7)
        L_0x0008:
            r1 = 0
            if (r7 == 0) goto L_0x0020
            com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r6.F()
            com.fasterxml.jackson.databind.introspect.d r3 = r7.a()
            if (r3 == 0) goto L_0x0020
            java.lang.Object r2 = r2.d(r3)
            if (r2 == 0) goto L_0x0020
            com.fasterxml.jackson.databind.h r2 = r6.c0(r3, r2)
            goto L_0x0021
        L_0x0020:
            r2 = r1
        L_0x0021:
            java.lang.Class r3 = r5.c()
            com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r5.n(r6, r7, r3)
            if (r3 == 0) goto L_0x0031
            com.fasterxml.jackson.annotation.JsonFormat$a r1 = com.fasterxml.jackson.annotation.JsonFormat.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r1 = r3.b(r1)
        L_0x0031:
            if (r2 != 0) goto L_0x0035
            com.fasterxml.jackson.databind.h<java.lang.Object> r2 = r5.f10369h
        L_0x0035:
            com.fasterxml.jackson.databind.h r2 = r5.k(r6, r7, r2)
            if (r2 != 0) goto L_0x004f
            com.fasterxml.jackson.databind.JavaType r3 = r5.f10364c
            if (r3 == 0) goto L_0x004f
            boolean r4 = r5.f10366e
            if (r4 == 0) goto L_0x004f
            boolean r3 = r3.G()
            if (r3 != 0) goto L_0x004f
            com.fasterxml.jackson.databind.JavaType r2 = r5.f10364c
            com.fasterxml.jackson.databind.h r2 = r6.B(r2, r7)
        L_0x004f:
            com.fasterxml.jackson.databind.h<java.lang.Object> r6 = r5.f10369h
            if (r2 != r6) goto L_0x0061
            com.fasterxml.jackson.databind.c r6 = r5.f10365d
            if (r7 != r6) goto L_0x0061
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r6 = r5.f10368g
            if (r6 != r0) goto L_0x0061
            java.lang.Boolean r6 = r5.f10367f
            if (r6 == r1) goto L_0x0060
            goto L_0x0061
        L_0x0060:
            return r5
        L_0x0061:
            com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase r6 = r5.x(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.AsArraySerializerBase.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    public void f(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (!serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) || !u(t10)) {
            jsonGenerator.w1();
            jsonGenerator.V(t10);
            w(t10, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(t10, jsonGenerator, serializerProvider);
    }

    public void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        jsonGenerator.V(t10);
        b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(t10, com.fasterxml.jackson.core.h.START_ARRAY));
        w(t10, jsonGenerator, serializerProvider);
        typeSerializer.h(jsonGenerator, g10);
    }

    /* access modifiers changed from: protected */
    public abstract void w(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException;

    public abstract AsArraySerializerBase<T> x(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool);

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(com.fasterxml.jackson.databind.ser.impl.f fVar, JavaType javaType, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d j10 = fVar.j(javaType, serializerProvider, this.f10365d);
        com.fasterxml.jackson.databind.ser.impl.f fVar2 = j10.f10342b;
        if (fVar != fVar2) {
            this.f10370i = fVar2;
        }
        return j10.f10341a;
    }

    protected AsArraySerializerBase(AsArraySerializerBase<?> asArraySerializerBase, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super((ContainerSerializer<?>) asArraySerializerBase);
        this.f10364c = asArraySerializerBase.f10364c;
        this.f10366e = asArraySerializerBase.f10366e;
        this.f10368g = typeSerializer;
        this.f10365d = cVar;
        this.f10369h = hVar;
        this.f10370i = com.fasterxml.jackson.databind.ser.impl.f.c();
        this.f10367f = bool;
    }
}
