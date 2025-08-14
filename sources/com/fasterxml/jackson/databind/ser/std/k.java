package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import java.io.IOException;
import java.util.Map;

public class k {

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f10459a;

        static {
            int[] iArr = new int[JsonFormat.c.values().length];
            f10459a = iArr;
            try {
                iArr[JsonFormat.c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    protected static abstract class b<T> extends q<T> implements com.fasterxml.jackson.databind.ser.f {

        /* renamed from: c  reason: collision with root package name */
        protected final JsonParser.b f10460c;

        /* renamed from: d  reason: collision with root package name */
        protected final String f10461d;

        /* renamed from: e  reason: collision with root package name */
        protected final boolean f10462e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        protected b(Class<?> cls, JsonParser.b bVar, String str) {
            super(cls, false);
            boolean z10 = false;
            this.f10460c = bVar;
            this.f10461d = str;
            this.f10462e = (bVar == JsonParser.b.INT || bVar == JsonParser.b.LONG || bVar == JsonParser.b.BIG_INTEGER) ? true : z10;
        }

        public com.fasterxml.jackson.databind.h<?> b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            JsonFormat.Value n10 = n(serializerProvider, cVar, c());
            if (n10 == null || a.f10459a[n10.f().ordinal()] != 1) {
                return this;
            }
            return t.f10467c;
        }
    }

    @r6.a
    public static final class c extends b<Object> {
        public c(Class<?> cls) {
            super(cls, JsonParser.b.DOUBLE, "number");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.f1(((Double) obj).doubleValue());
        }

        public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
            f(obj, jsonGenerator, serializerProvider);
        }
    }

    @r6.a
    public static final class d extends b<Object> {

        /* renamed from: f  reason: collision with root package name */
        static final d f10463f = new d();

        public d() {
            super(Float.class, JsonParser.b.FLOAT, "number");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.g1(((Float) obj).floatValue());
        }
    }

    @r6.a
    public static final class e extends b<Object> {

        /* renamed from: f  reason: collision with root package name */
        static final e f10464f = new e();

        public e() {
            super(Number.class, JsonParser.b.INT, "integer");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.h1(((Number) obj).intValue());
        }
    }

    @r6.a
    public static final class f extends b<Object> {
        public f(Class<?> cls) {
            super(cls, JsonParser.b.INT, "integer");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.h1(((Integer) obj).intValue());
        }

        public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
            f(obj, jsonGenerator, serializerProvider);
        }
    }

    @r6.a
    public static final class g extends b<Object> {
        public g(Class<?> cls) {
            super(cls, JsonParser.b.LONG, "number");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.i1(((Long) obj).longValue());
        }
    }

    @r6.a
    public static final class h extends b<Object> {

        /* renamed from: f  reason: collision with root package name */
        static final h f10465f = new h();

        public h() {
            super(Short.class, JsonParser.b.INT, "number");
        }

        public /* bridge */ /* synthetic */ com.fasterxml.jackson.databind.h b(SerializerProvider serializerProvider, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
            return super.b(serializerProvider, cVar);
        }

        public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
            jsonGenerator.m1(((Short) obj).shortValue());
        }
    }

    public static void a(Map<String, com.fasterxml.jackson.databind.h<?>> map) {
        Class<Double> cls = Double.class;
        Class<Long> cls2 = Long.class;
        Class<Integer> cls3 = Integer.class;
        map.put(cls3.getName(), new f(cls3));
        Class cls4 = Integer.TYPE;
        map.put(cls4.getName(), new f(cls4));
        map.put(cls2.getName(), new g(cls2));
        Class cls5 = Long.TYPE;
        map.put(cls5.getName(), new g(cls5));
        String name = Byte.class.getName();
        e eVar = e.f10464f;
        map.put(name, eVar);
        map.put(Byte.TYPE.getName(), eVar);
        String name2 = Short.class.getName();
        h hVar = h.f10465f;
        map.put(name2, hVar);
        map.put(Short.TYPE.getName(), hVar);
        map.put(cls.getName(), new c(cls));
        map.put(Double.TYPE.getName(), new c(Double.TYPE));
        String name3 = Float.class.getName();
        d dVar = d.f10463f;
        map.put(name3, dVar);
        map.put(Float.TYPE.getName(), dVar);
    }
}
