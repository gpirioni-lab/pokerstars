package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.SerializerProvider;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashSet;
import q6.b;

@r6.a
public class JsonValueSerializer extends StdSerializer<Object> implements f {

    /* renamed from: c  reason: collision with root package name */
    protected final d f10389c;

    /* renamed from: d  reason: collision with root package name */
    protected final h<Object> f10390d;

    /* renamed from: e  reason: collision with root package name */
    protected final c f10391e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f10392f;

    static class a extends TypeSerializer {

        /* renamed from: a  reason: collision with root package name */
        protected final TypeSerializer f10393a;

        /* renamed from: b  reason: collision with root package name */
        protected final Object f10394b;

        public a(TypeSerializer typeSerializer, Object obj) {
            this.f10393a = typeSerializer;
            this.f10394b = obj;
        }

        public TypeSerializer a(c cVar) {
            throw new UnsupportedOperationException();
        }

        public String b() {
            return this.f10393a.b();
        }

        public x.a c() {
            return this.f10393a.c();
        }

        public b g(JsonGenerator jsonGenerator, b bVar) throws IOException {
            bVar.f13968a = this.f10394b;
            return this.f10393a.g(jsonGenerator, bVar);
        }

        public b h(JsonGenerator jsonGenerator, b bVar) throws IOException {
            return this.f10393a.h(jsonGenerator, bVar);
        }
    }

    public JsonValueSerializer(d dVar, h<?> hVar) {
        super(dVar.f());
        this.f10389c = dVar;
        this.f10390d = hVar;
        this.f10391e = null;
        this.f10392f = true;
    }

    private static final Class<Object> _notNullClass(Class<?> cls) {
        return cls == null ? Object.class : cls;
    }

    /* access modifiers changed from: protected */
    public boolean _acceptJsonFormatVisitorForEnum(t6.a aVar, JavaType javaType, Class<?> cls) throws JsonMappingException {
        t6.c b10 = aVar.b(javaType);
        if (b10 == null) {
            return true;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Object[] enumConstants = cls.getEnumConstants();
        int length = enumConstants.length;
        int i10 = 0;
        while (i10 < length) {
            Object obj = enumConstants[i10];
            try {
                linkedHashSet.add(String.valueOf(this.f10389c.n(obj)));
                i10++;
            } catch (Exception e10) {
                e = e10;
                while ((e instanceof InvocationTargetException) && e.getCause() != null) {
                    e = e.getCause();
                }
                ClassUtil.a0(e);
                throw JsonMappingException.p(e, obj, this.f10389c.d() + "()");
            }
        }
        b10.c(linkedHashSet);
        return true;
    }

    public h<?> b(SerializerProvider serializerProvider, c cVar) throws JsonMappingException {
        h<Object> hVar = this.f10390d;
        if (hVar != null) {
            return v(cVar, serializerProvider.P(hVar, cVar), this.f10392f);
        }
        JavaType f10 = this.f10389c.f();
        if (!serializerProvider.T(j.USE_STATIC_TYPING) && !f10.E()) {
            return this;
        }
        h<Object> w10 = serializerProvider.w(f10, cVar);
        return v(cVar, w10, u(f10.p(), w10));
    }

    public void f(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider) throws IOException {
        try {
            Object n10 = this.f10389c.n(obj);
            if (n10 == null) {
                serializerProvider.p(jsonGenerator);
                return;
            }
            h<Object> hVar = this.f10390d;
            if (hVar == null) {
                hVar = serializerProvider.z(n10.getClass(), true, this.f10391e);
            }
            hVar.f(n10, jsonGenerator, serializerProvider);
        } catch (Exception e10) {
            t(serializerProvider, e10, obj, this.f10389c.d() + "()");
        }
    }

    public void g(Object obj, JsonGenerator jsonGenerator, SerializerProvider serializerProvider, TypeSerializer typeSerializer) throws IOException {
        try {
            Object n10 = this.f10389c.n(obj);
            if (n10 == null) {
                serializerProvider.p(jsonGenerator);
                return;
            }
            h<Object> hVar = this.f10390d;
            if (hVar == null) {
                hVar = serializerProvider.D(n10.getClass(), this.f10391e);
            } else if (this.f10392f) {
                b g10 = typeSerializer.g(jsonGenerator, typeSerializer.d(obj, com.fasterxml.jackson.core.h.VALUE_STRING));
                hVar.f(n10, jsonGenerator, serializerProvider);
                typeSerializer.h(jsonGenerator, g10);
                return;
            }
            hVar.g(n10, jsonGenerator, serializerProvider, new a(typeSerializer, obj));
        } catch (Exception e10) {
            t(serializerProvider, e10, obj, this.f10389c.d() + "()");
        }
    }

    public String toString() {
        return "(@JsonValue serializer for method " + this.f10389c.k() + StyleConstants.SpecialSymbols.STYLE_COLOR_PREFIX + this.f10389c.d() + ")";
    }

    /* access modifiers changed from: protected */
    public boolean u(Class<?> cls, h<?> hVar) {
        if (cls.isPrimitive()) {
            if (!(cls == Integer.TYPE || cls == Boolean.TYPE || cls == Double.TYPE)) {
                return false;
            }
        } else if (!(cls == String.class || cls == Integer.class || cls == Boolean.class || cls == Double.class)) {
            return false;
        }
        return p(hVar);
    }

    public JsonValueSerializer v(c cVar, h<?> hVar, boolean z10) {
        if (this.f10391e == cVar && this.f10390d == hVar && z10 == this.f10392f) {
            return this;
        }
        return new JsonValueSerializer(this, cVar, hVar, z10);
    }

    public JsonValueSerializer(JsonValueSerializer jsonValueSerializer, c cVar, h<?> hVar, boolean z10) {
        super(_notNullClass(jsonValueSerializer.c()));
        this.f10389c = jsonValueSerializer.f10389c;
        this.f10390d = hVar;
        this.f10391e = cVar;
        this.f10392f = z10;
    }
}
