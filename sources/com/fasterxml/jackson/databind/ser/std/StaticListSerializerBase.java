package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import java.io.IOException;
import java.util.Collection;

public abstract class StaticListSerializerBase<T extends Collection<?>> extends StdSerializer<T> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected final Boolean f10426c;

    protected StaticListSerializerBase(Class<?> cls) {
        super(cls, false);
        this.f10426c = null;
    }

    public abstract h<?> _withResolved(c cVar, Boolean bool);

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.h<?> b(com.fasterxml.jackson.databind.SerializerProvider r6, com.fasterxml.jackson.databind.c r7) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r5 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1 = 0
            if (r7 == 0) goto L_0x001a
            com.fasterxml.jackson.databind.AnnotationIntrospector r2 = r6.F()
            com.fasterxml.jackson.databind.introspect.d r3 = r7.a()
            if (r3 == 0) goto L_0x001a
            java.lang.Object r2 = r2.d(r3)
            if (r2 == 0) goto L_0x001a
            com.fasterxml.jackson.databind.h r2 = r6.c0(r3, r2)
            goto L_0x001b
        L_0x001a:
            r2 = r1
        L_0x001b:
            java.lang.Class r3 = r5.c()
            com.fasterxml.jackson.annotation.JsonFormat$Value r3 = r5.n(r6, r7, r3)
            if (r3 == 0) goto L_0x002c
            com.fasterxml.jackson.annotation.JsonFormat$a r4 = com.fasterxml.jackson.annotation.JsonFormat.a.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED
            java.lang.Boolean r3 = r3.b(r4)
            goto L_0x002d
        L_0x002c:
            r3 = r1
        L_0x002d:
            com.fasterxml.jackson.databind.h r2 = r5.k(r6, r7, r2)
            if (r2 != 0) goto L_0x0037
            com.fasterxml.jackson.databind.h r2 = r6.D(r0, r7)
        L_0x0037:
            boolean r4 = r5.p(r2)
            if (r4 == 0) goto L_0x0047
            java.lang.Boolean r6 = r5.f10426c
            if (r3 != r6) goto L_0x0042
            return r5
        L_0x0042:
            com.fasterxml.jackson.databind.h r6 = r5._withResolved(r7, r3)
            return r6
        L_0x0047:
            com.fasterxml.jackson.databind.ser.std.CollectionSerializer r7 = new com.fasterxml.jackson.databind.ser.std.CollectionSerializer
            com.fasterxml.jackson.databind.JavaType r6 = r6.b(r0)
            r0 = 1
            r7.<init>(r6, r0, r1, r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.ser.std.StaticListSerializerBase.b(com.fasterxml.jackson.databind.SerializerProvider, com.fasterxml.jackson.databind.c):com.fasterxml.jackson.databind.h");
    }

    /* renamed from: u */
    public boolean d(SerializerProvider serializerProvider, T t10) {
        return t10 == null || t10.size() == 0;
    }

    /* renamed from: v */
    public abstract void g(T t10, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException;

    protected StaticListSerializerBase(StaticListSerializerBase<?> staticListSerializerBase, Boolean bool) {
        super((StdSerializer<?>) staticListSerializerBase);
        this.f10426c = bool;
    }
}
