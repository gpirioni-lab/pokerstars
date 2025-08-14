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
import com.fasterxml.jackson.databind.ser.impl.f;
import java.io.IOException;
import r6.a;

@a
public class ObjectArraySerializer extends ArraySerializerBase<Object[]> {

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f10411e;

    /* renamed from: f  reason: collision with root package name */
    protected final JavaType f10412f;

    /* renamed from: g  reason: collision with root package name */
    protected final TypeSerializer f10413g;

    /* renamed from: h  reason: collision with root package name */
    protected h<Object> f10414h;

    /* renamed from: i  reason: collision with root package name */
    protected f f10415i = f.c();

    public ObjectArraySerializer(JavaType javaType, boolean z10, TypeSerializer typeSerializer, h<Object> hVar) {
        super(Object[].class);
        this.f10412f = javaType;
        this.f10411e = z10;
        this.f10413g = typeSerializer;
        this.f10414h = hVar;
    }

    /* renamed from: A */
    public void w(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        if (r0 != 0) {
            h<Object> hVar = this.f10414h;
            if (hVar != null) {
                B(objArr, jsonGenerator, serializerProvider, hVar);
            } else if (this.f10413g != null) {
                C(objArr, jsonGenerator, serializerProvider);
            } else {
                try {
                    f fVar = this.f10415i;
                    for (Object obj : objArr) {
                        if (obj == null) {
                            serializerProvider.p(jsonGenerator);
                        } else {
                            Class<?> cls = obj.getClass();
                            h<Object> m10 = fVar.m(cls);
                            if (m10 == null) {
                                if (this.f10412f.v()) {
                                    m10 = _findAndAddDynamic(fVar, serializerProvider.a(this.f10412f, cls), serializerProvider);
                                } else {
                                    m10 = _findAndAddDynamic(fVar, cls, serializerProvider);
                                }
                            }
                            m10.f(obj, jsonGenerator, serializerProvider);
                        }
                    }
                } catch (Exception e10) {
                    s(serializerProvider, e10, (Object) null, 0);
                }
            }
        }
    }

    public void B(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, h<Object> hVar) throws IOException {
        int length = objArr.length;
        TypeSerializer typeSerializer = this.f10413g;
        int i10 = 0;
        Object obj = null;
        while (i10 < length) {
            try {
                obj = objArr[i10];
                if (obj == null) {
                    serializerProvider.p(jsonGenerator);
                } else if (typeSerializer == null) {
                    hVar.f(obj, jsonGenerator, serializerProvider);
                } else {
                    hVar.g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
                i10++;
            } catch (Exception e10) {
                s(serializerProvider, e10, obj, i10);
                return;
            }
        }
    }

    public void C(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        TypeSerializer typeSerializer = this.f10413g;
        try {
            f fVar = this.f10415i;
            for (Object obj : objArr) {
                if (obj == null) {
                    serializerProvider.p(jsonGenerator);
                } else {
                    Class<?> cls = obj.getClass();
                    h<Object> m10 = fVar.m(cls);
                    if (m10 == null) {
                        m10 = _findAndAddDynamic(fVar, cls, serializerProvider);
                    }
                    m10.g(obj, jsonGenerator, serializerProvider, typeSerializer);
                }
            }
        } catch (Exception e10) {
            s(serializerProvider, e10, (Object) null, 0);
        }
    }

    public ObjectArraySerializer D(c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        if (this.f10362c == cVar && hVar == this.f10414h && this.f10413g == typeSerializer && this.f10363d == bool) {
            return this;
        }
        return new ObjectArraySerializer(this, cVar, typeSerializer, hVar, bool);
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d k10 = fVar.k(cls, serializerProvider, this.f10362c);
        f fVar2 = k10.f10342b;
        if (fVar != fVar2) {
            this.f10415i = fVar2;
        }
        return k10.f10341a;
    }

    public h<?> _withResolved(c cVar, Boolean bool) {
        return new ObjectArraySerializer(this, cVar, this.f10413g, this.f10414h, bool);
    }

    public ContainerSerializer<?> _withValueTypeSerializer(TypeSerializer typeSerializer) {
        return new ObjectArraySerializer(this.f10412f, this.f10411e, typeSerializer, this.f10414h);
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0033  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r6, com.fasterxml.jackson.databind.c r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r0 = r5.f10413g
            if (r0 == 0) goto L_0x0008
            com.fasterxml.jackson.databind.jsontype.TypeSerializer r0 = r0.a(r7)
        L_0x0008:
            r1 = 0
            if (r7 == 0) goto L_0x0020
            com.fasterxml.jackson.databind.introspect.d r2 = r7.a()
            com.fasterxml.jackson.databind.AnnotationIntrospector r3 = r6.F()
            if (r2 == 0) goto L_0x0020
            java.lang.Object r3 = r3.d(r2)
            if (r3 == 0) goto L_0x0020
            com.fasterxml.jackson.databind.h r2 = r6.c0(r2, r3)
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
            com.fasterxml.jackson.databind.h<java.lang.Object> r2 = r5.f10414h
        L_0x0035:
            com.fasterxml.jackson.databind.h r2 = r5.k(r6, r7, r2)
            if (r2 != 0) goto L_0x004f
            com.fasterxml.jackson.databind.JavaType r3 = r5.f10412f
            if (r3 == 0) goto L_0x004f
            boolean r4 = r5.f10411e
            if (r4 == 0) goto L_0x004f
            boolean r3 = r3.G()
            if (r3 != 0) goto L_0x004f
            com.fasterxml.jackson.databind.JavaType r2 = r5.f10412f
            com.fasterxml.jackson.databind.h r2 = r6.B(r2, r7)
        L_0x004f:
            com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer r6 = r5.D(r7, r0, r2, r1)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    /* renamed from: x */
    public boolean u(Object[] objArr) {
        return objArr.length == 1;
    }

    /* renamed from: y */
    public boolean d(SerializerProvider serializerProvider, Object[] objArr) {
        return objArr.length == 0;
    }

    /* renamed from: z */
    public final void f(Object[] objArr, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        int length = objArr.length;
        if (length != 1 || ((this.f10363d != null || !serializerProvider.U(q.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) && this.f10363d != Boolean.TRUE)) {
            jsonGenerator.x1(length);
            w(objArr, jsonGenerator, serializerProvider);
            jsonGenerator.Z0();
            return;
        }
        w(objArr, jsonGenerator, serializerProvider);
    }

    /* access modifiers changed from: protected */
    public final h<Object> _findAndAddDynamic(f fVar, JavaType javaType, SerializerProvider serializerProvider) throws JsonMappingException {
        f.d j10 = fVar.j(javaType, serializerProvider, this.f10362c);
        f fVar2 = j10.f10342b;
        if (fVar != fVar2) {
            this.f10415i = fVar2;
        }
        return j10.f10341a;
    }

    public ObjectArraySerializer(ObjectArraySerializer objectArraySerializer, c cVar, TypeSerializer typeSerializer, h<?> hVar, Boolean bool) {
        super(objectArraySerializer, cVar, bool);
        this.f10412f = objectArraySerializer.f10412f;
        this.f10413g = typeSerializer;
        this.f10411e = objectArraySerializer.f10411e;
        this.f10414h = hVar;
    }
}
