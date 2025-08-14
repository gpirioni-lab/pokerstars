package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.q;
import com.fasterxml.jackson.databind.ser.impl.f;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.j;
import java.io.IOException;
import java.util.Calendar;
import java.util.Date;
import java.util.UUID;

public abstract class StdKeySerializers {

    /* renamed from: a  reason: collision with root package name */
    protected static final h<Object> f10437a = new p();

    /* renamed from: b  reason: collision with root package name */
    protected static final h<Object> f10438b = new c();

    public static class Dynamic extends StdSerializer<Object> {

        /* renamed from: c  reason: collision with root package name */
        protected transient f f10439c = f.c();

        public Dynamic() {
            super(String.class, false);
        }

        /* access modifiers changed from: protected */
        public h<Object> _findAndAddDynamic(f fVar, Class<?> cls, SerializerProvider serializerProvider) throws JsonMappingException {
            if (cls == Object.class) {
                a aVar = new a(8, cls);
                this.f10439c = fVar.l(cls, aVar);
                return aVar;
            }
            f.d e10 = fVar.e(cls, serializerProvider, (com.fasterxml.jackson.databind.c) null);
            f fVar2 = e10.f10342b;
            if (fVar != fVar2) {
                this.f10439c = fVar2;
            }
            return e10.f10341a;
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            Class<?> cls = obj.getClass();
            f fVar = this.f10439c;
            h<Object> m10 = fVar.m(cls);
            if (m10 == null) {
                m10 = _findAndAddDynamic(fVar, cls, serializerProvider);
            }
            m10.f(obj, jsonGenerator, serializerProvider);
        }

        /* access modifiers changed from: package-private */
        public Object readResolve() {
            this.f10439c = f.c();
            return this;
        }
    }

    public static class a extends StdSerializer<Object> {

        /* renamed from: c  reason: collision with root package name */
        protected final int f10440c;

        public a(int i10, Class<?> cls) {
            super(cls, false);
            this.f10440c = i10;
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            String str;
            switch (this.f10440c) {
                case 1:
                    serializerProvider.n((Date) obj, jsonGenerator);
                    return;
                case 2:
                    serializerProvider.m(((Calendar) obj).getTimeInMillis(), jsonGenerator);
                    return;
                case 3:
                    jsonGenerator.d1(((Class) obj).getName());
                    return;
                case 4:
                    if (serializerProvider.U(q.WRITE_ENUMS_USING_TO_STRING)) {
                        str = obj.toString();
                    } else {
                        Enum enumR = (Enum) obj;
                        if (serializerProvider.U(q.WRITE_ENUMS_USING_INDEX)) {
                            str = String.valueOf(enumR.ordinal());
                        } else {
                            str = enumR.name();
                        }
                    }
                    jsonGenerator.d1(str);
                    return;
                case 5:
                case 6:
                    jsonGenerator.b1(((Number) obj).longValue());
                    return;
                case 7:
                    jsonGenerator.d1(serializerProvider.d().h().e((byte[]) obj));
                    return;
                default:
                    jsonGenerator.d1(obj.toString());
                    return;
            }
        }
    }

    public static class b extends StdSerializer<Object> {

        /* renamed from: c  reason: collision with root package name */
        protected final j f10441c;

        protected b(Class<?> cls, j jVar) {
            super(cls, false);
            this.f10441c = jVar;
        }

        public static b u(Class<?> cls, j jVar) {
            return new b(cls, jVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            if (serializerProvider.U(q.WRITE_ENUMS_USING_TO_STRING)) {
                jsonGenerator.d1(obj.toString());
                return;
            }
            Enum enumR = (Enum) obj;
            if (serializerProvider.U(q.WRITE_ENUMS_USING_INDEX)) {
                jsonGenerator.d1(String.valueOf(enumR.ordinal()));
            } else {
                jsonGenerator.c1(this.f10441c.c(enumR));
            }
        }
    }

    public static class c extends StdSerializer<Object> {
        public c() {
            super(String.class, false);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.d1((String) obj);
        }
    }

    public static h<Object> a(SerializationConfig serializationConfig, Class<?> cls) {
        if (cls != null) {
            if (cls == Enum.class) {
                return new Dynamic();
            }
            if (cls.isEnum()) {
                return b.u(cls, j.a(serializationConfig, cls));
            }
        }
        return new a(8, cls);
    }

    public static h<Object> b(SerializationConfig serializationConfig, Class<?> cls, boolean z10) {
        if (cls == null || cls == Object.class) {
            return new Dynamic();
        }
        if (cls == String.class) {
            return f10438b;
        }
        if (cls.isPrimitive()) {
            cls = ClassUtil.h0(cls);
        }
        if (cls == Integer.class) {
            return new a(5, cls);
        }
        if (cls == Long.class) {
            return new a(6, cls);
        }
        if (cls.isPrimitive() || Number.class.isAssignableFrom(cls)) {
            return new a(8, cls);
        }
        if (cls == Class.class) {
            return new a(3, cls);
        }
        if (Date.class.isAssignableFrom(cls)) {
            return new a(1, cls);
        }
        if (Calendar.class.isAssignableFrom(cls)) {
            return new a(2, cls);
        }
        if (cls == UUID.class) {
            return new a(8, cls);
        }
        if (cls == byte[].class) {
            return new a(7, cls);
        }
        if (z10) {
            return new a(8, cls);
        }
        return null;
    }
}
