package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import com.fasterxml.jackson.databind.ser.SerializerCache;
import com.fasterxml.jackson.databind.ser.f;
import com.fasterxml.jackson.databind.ser.impl.c;
import com.fasterxml.jackson.databind.ser.impl.g;
import com.fasterxml.jackson.databind.ser.impl.j;
import com.fasterxml.jackson.databind.ser.impl.l;
import com.fasterxml.jackson.databind.ser.k;
import com.fasterxml.jackson.databind.ser.std.i;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.text.DateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import s6.b;
import s6.e;

public abstract class SerializerProvider extends DatabindContext {

    /* renamed from: m  reason: collision with root package name */
    public static final h<Object> f9487m = new c("Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)");

    /* renamed from: n  reason: collision with root package name */
    protected static final h<Object> f9488n = new j();

    /* renamed from: a  reason: collision with root package name */
    protected final SerializationConfig f9489a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<?> f9490b;

    /* renamed from: c  reason: collision with root package name */
    protected final k f9491c;

    /* renamed from: d  reason: collision with root package name */
    protected final SerializerCache f9492d;

    /* renamed from: e  reason: collision with root package name */
    protected transient ContextAttributes f9493e;

    /* renamed from: f  reason: collision with root package name */
    protected h<Object> f9494f;

    /* renamed from: g  reason: collision with root package name */
    protected h<Object> f9495g;

    /* renamed from: h  reason: collision with root package name */
    protected h<Object> f9496h;

    /* renamed from: i  reason: collision with root package name */
    protected h<Object> f9497i;

    /* renamed from: j  reason: collision with root package name */
    protected final g f9498j;

    /* renamed from: k  reason: collision with root package name */
    protected DateFormat f9499k;

    /* renamed from: l  reason: collision with root package name */
    protected final boolean f9500l;

    public SerializerProvider() {
        this.f9494f = f9488n;
        this.f9496h = i.f10455c;
        this.f9497i = f9487m;
        this.f9489a = null;
        this.f9491c = null;
        this.f9492d = new SerializerCache();
        this.f9498j = null;
        this.f9490b = null;
        this.f9493e = null;
        this.f9500l = true;
    }

    public h<Object> A(JavaType javaType) throws JsonMappingException {
        h<Object> e10 = this.f9498j.e(javaType);
        if (e10 != null) {
            return e10;
        }
        h<Object> h10 = this.f9492d.h(javaType);
        if (h10 != null) {
            return h10;
        }
        h<Object> _createAndCacheUntypedSerializer = _createAndCacheUntypedSerializer(javaType);
        if (_createAndCacheUntypedSerializer == null) {
            return O(javaType.p());
        }
        return _createAndCacheUntypedSerializer;
    }

    public h<Object> B(JavaType javaType, c cVar) throws JsonMappingException {
        if (javaType == null) {
            a0("Null passed for `valueType` of `findValueSerializer()`", new Object[0]);
        }
        h<Object> e10 = this.f9498j.e(javaType);
        if (e10 == null && (e10 = this.f9492d.h(javaType)) == null && (e10 = _createAndCacheUntypedSerializer(javaType)) == null) {
            return O(javaType.p());
        }
        return Q(e10, cVar);
    }

    public h<Object> C(Class<?> cls) throws JsonMappingException {
        h<Object> f10 = this.f9498j.f(cls);
        if (f10 != null) {
            return f10;
        }
        h<Object> i10 = this.f9492d.i(cls);
        if (i10 != null) {
            return i10;
        }
        h<Object> h10 = this.f9492d.h(this.f9489a.f(cls));
        if (h10 != null) {
            return h10;
        }
        h<Object> _createAndCacheUntypedSerializer = _createAndCacheUntypedSerializer(cls);
        if (_createAndCacheUntypedSerializer == null) {
            return O(cls);
        }
        return _createAndCacheUntypedSerializer;
    }

    public h<Object> D(Class<?> cls, c cVar) throws JsonMappingException {
        h<Object> f10 = this.f9498j.f(cls);
        if (f10 == null && (f10 = this.f9492d.i(cls)) == null && (f10 = this.f9492d.h(this.f9489a.f(cls))) == null && (f10 = _createAndCacheUntypedSerializer(cls)) == null) {
            return O(cls);
        }
        return Q(f10, cVar);
    }

    public final Class<?> E() {
        return this.f9490b;
    }

    public final AnnotationIntrospector F() {
        return this.f9489a.g();
    }

    public Object G(Object obj) {
        return this.f9493e.a(obj);
    }

    /* renamed from: H */
    public final SerializationConfig d() {
        return this.f9489a;
    }

    public h<Object> I() {
        return this.f9496h;
    }

    public final JsonFormat.Value J(Class<?> cls) {
        return this.f9489a.o(cls);
    }

    public final com.fasterxml.jackson.databind.ser.g K() {
        return this.f9489a.V();
    }

    public JsonGenerator L() {
        return null;
    }

    public Locale M() {
        return this.f9489a.v();
    }

    public TimeZone N() {
        return this.f9489a.x();
    }

    public h<Object> O(Class<?> cls) {
        if (cls == Object.class) {
            return this.f9494f;
        }
        return new j(cls);
    }

    public h<?> P(h<?> hVar, c cVar) throws JsonMappingException {
        if (hVar == null || !(hVar instanceof f)) {
            return hVar;
        }
        return ((f) hVar).b(this, cVar);
    }

    public h<?> Q(h<?> hVar, c cVar) throws JsonMappingException {
        if (hVar == null || !(hVar instanceof f)) {
            return hVar;
        }
        return ((f) hVar).b(this, cVar);
    }

    public abstract Object R(com.fasterxml.jackson.databind.introspect.j jVar, Class<?> cls) throws JsonMappingException;

    public abstract boolean S(Object obj) throws JsonMappingException;

    public final boolean T(j jVar) {
        return this.f9489a.C(jVar);
    }

    public final boolean U(q qVar) {
        return this.f9489a.Y(qVar);
    }

    public boolean V(h<?> hVar) {
        if (hVar == this.f9494f || hVar == null) {
            return true;
        }
        if (!U(q.FAIL_ON_EMPTY_BEANS) || hVar.getClass() != j.class) {
            return false;
        }
        return true;
    }

    @Deprecated
    public JsonMappingException W(String str, Object... objArr) {
        return JsonMappingException.e(L(), _format(str, objArr));
    }

    public <T> T X(Class<?> cls, String str, Throwable th2) throws JsonMappingException {
        b r10 = b.r(L(), str, b(cls));
        r10.initCause(th2);
        throw r10;
    }

    public <T> T Y(b bVar, com.fasterxml.jackson.databind.introspect.j jVar, String str, Object... objArr) throws JsonMappingException {
        String str2;
        String _format = _format(str, objArr);
        String str3 = "N/A";
        if (jVar != null) {
            str2 = _quotedString(jVar.getName());
        } else {
            str2 = str3;
        }
        if (bVar != null) {
            str3 = ClassUtil.Q(bVar.s());
        }
        throw b.q(L(), String.format("Invalid definition for property %s (of type %s): %s", new Object[]{str2, str3, _format}), bVar, jVar);
    }

    public <T> T Z(b bVar, String str, Object... objArr) throws JsonMappingException {
        String str2;
        if (bVar != null) {
            str2 = ClassUtil.Q(bVar.s());
        } else {
            str2 = "N/A";
        }
        throw b.q(L(), String.format("Invalid type definition for type %s: %s", new Object[]{str2, _format(str, objArr)}), bVar, (com.fasterxml.jackson.databind.introspect.j) null);
    }

    /* access modifiers changed from: protected */
    public h<Object> _createAndCacheUntypedSerializer(Class<?> cls) throws JsonMappingException {
        h<Object> hVar;
        JavaType f10 = this.f9489a.f(cls);
        try {
            hVar = _createUntypedSerializer(f10);
        } catch (IllegalArgumentException e10) {
            b0(e10, ClassUtil.k(e10), new Object[0]);
            hVar = null;
        }
        if (hVar != null) {
            this.f9492d.b(cls, f10, hVar, this);
        }
        return hVar;
    }

    /* access modifiers changed from: protected */
    public h<Object> _createUntypedSerializer(JavaType javaType) throws JsonMappingException {
        h<Object> b10;
        synchronized (this.f9492d) {
            b10 = this.f9491c.b(this, javaType);
        }
        return b10;
    }

    /* access modifiers changed from: protected */
    public final DateFormat _dateFormat() {
        DateFormat dateFormat = this.f9499k;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f9489a.k().clone();
        this.f9499k = dateFormat2;
        return dateFormat2;
    }

    /* access modifiers changed from: protected */
    public h<Object> _findExplicitUntypedSerializer(Class<?> cls) throws JsonMappingException {
        h<Object> f10 = this.f9498j.f(cls);
        if (f10 == null && (f10 = this.f9492d.i(cls)) == null) {
            f10 = _createAndCacheUntypedSerializer(cls);
        }
        if (V(f10)) {
            return null;
        }
        return f10;
    }

    /* access modifiers changed from: protected */
    public h<Object> _handleContextualResolvable(h<?> hVar, c cVar) throws JsonMappingException {
        if (hVar instanceof com.fasterxml.jackson.databind.ser.j) {
            ((com.fasterxml.jackson.databind.ser.j) hVar).a(this);
        }
        return Q(hVar, cVar);
    }

    /* access modifiers changed from: protected */
    public h<Object> _handleResolvable(h<?> hVar) throws JsonMappingException {
        if (hVar instanceof com.fasterxml.jackson.databind.ser.j) {
            ((com.fasterxml.jackson.databind.ser.j) hVar).a(this);
        }
        return hVar;
    }

    /* access modifiers changed from: protected */
    public void _reportIncompatibleRootType(Object obj, JavaType javaType) throws IOException {
        if (!javaType.I() || !ClassUtil.h0(javaType.p()).isAssignableFrom(obj.getClass())) {
            i(javaType, String.format("Incompatible types: declared root type (%s) vs %s", new Object[]{javaType, ClassUtil.d(obj)}));
        }
    }

    public void a0(String str, Object... objArr) throws JsonMappingException {
        throw W(str, objArr);
    }

    public void b0(Throwable th2, String str, Object... objArr) throws JsonMappingException {
        throw JsonMappingException.f(L(), _format(str, objArr), th2);
    }

    public abstract h<Object> c0(a aVar, Object obj) throws JsonMappingException;

    public SerializerProvider d0(Object obj, Object obj2) {
        this.f9493e = this.f9493e.c(obj, obj2);
        return this;
    }

    public final TypeFactory e() {
        return this.f9489a.y();
    }

    public JsonMappingException f(JavaType javaType, String str, String str2) {
        return e.t((JsonParser) null, _colonConcat(String.format("Could not resolve type id '%s' as a subtype of %s", new Object[]{str, javaType}), str2), javaType, str);
    }

    public <T> T i(JavaType javaType, String str) throws JsonMappingException {
        throw b.r(L(), str, javaType);
    }

    public final boolean l() {
        return this.f9489a.b();
    }

    public void m(long j10, JsonGenerator jsonGenerator) throws IOException {
        if (U(q.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.d1(String.valueOf(j10));
        } else {
            jsonGenerator.d1(_dateFormat().format(new Date(j10)));
        }
    }

    public void n(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (U(q.WRITE_DATE_KEYS_AS_TIMESTAMPS)) {
            jsonGenerator.d1(String.valueOf(date.getTime()));
        } else {
            jsonGenerator.d1(_dateFormat().format(date));
        }
    }

    public final void o(Date date, JsonGenerator jsonGenerator) throws IOException {
        if (U(q.WRITE_DATES_AS_TIMESTAMPS)) {
            jsonGenerator.i1(date.getTime());
        } else {
            jsonGenerator.B1(_dateFormat().format(date));
        }
    }

    public final void p(JsonGenerator jsonGenerator) throws IOException {
        if (this.f9500l) {
            jsonGenerator.e1();
        } else {
            this.f9496h.f(null, jsonGenerator, this);
        }
    }

    public final void q(Object obj, JsonGenerator jsonGenerator) throws IOException {
        if (obj != null) {
            z(obj.getClass(), true, (c) null).f(obj, jsonGenerator, this);
        } else if (this.f9500l) {
            jsonGenerator.e1();
        } else {
            this.f9496h.f(null, jsonGenerator, this);
        }
    }

    public h<Object> r(JavaType javaType, c cVar) throws JsonMappingException {
        return _handleContextualResolvable(this.f9491c.a(this.f9489a, javaType, this.f9495g), cVar);
    }

    public h<Object> s(Class<?> cls, c cVar) throws JsonMappingException {
        return r(this.f9489a.f(cls), cVar);
    }

    public h<Object> t(JavaType javaType, c cVar) throws JsonMappingException {
        return this.f9497i;
    }

    public h<Object> u(c cVar) throws JsonMappingException {
        return this.f9496h;
    }

    public abstract l v(Object obj, d0<?> d0Var);

    public h<Object> w(JavaType javaType, c cVar) throws JsonMappingException {
        h<Object> e10 = this.f9498j.e(javaType);
        if (e10 == null && (e10 = this.f9492d.h(javaType)) == null && (e10 = _createAndCacheUntypedSerializer(javaType)) == null) {
            return O(javaType.p());
        }
        return P(e10, cVar);
    }

    public h<Object> x(Class<?> cls, c cVar) throws JsonMappingException {
        h<Object> f10 = this.f9498j.f(cls);
        if (f10 == null && (f10 = this.f9492d.i(cls)) == null && (f10 = this.f9492d.h(this.f9489a.f(cls))) == null && (f10 = _createAndCacheUntypedSerializer(cls)) == null) {
            return O(cls);
        }
        return P(f10, cVar);
    }

    public h<Object> y(JavaType javaType, boolean z10, c cVar) throws JsonMappingException {
        h<Object> c10 = this.f9498j.c(javaType);
        if (c10 != null) {
            return c10;
        }
        h<Object> f10 = this.f9492d.f(javaType);
        if (f10 != null) {
            return f10;
        }
        h<Object> B = B(javaType, cVar);
        TypeSerializer c11 = this.f9491c.c(this.f9489a, javaType);
        if (c11 != null) {
            B = new com.fasterxml.jackson.databind.ser.impl.i(c11.a(cVar), B);
        }
        if (z10) {
            this.f9492d.c(javaType, B);
        }
        return B;
    }

    public h<Object> z(Class<?> cls, boolean z10, c cVar) throws JsonMappingException {
        h<Object> d10 = this.f9498j.d(cls);
        if (d10 != null) {
            return d10;
        }
        h<Object> g10 = this.f9492d.g(cls);
        if (g10 != null) {
            return g10;
        }
        h<Object> D = D(cls, cVar);
        k kVar = this.f9491c;
        SerializationConfig serializationConfig = this.f9489a;
        TypeSerializer c10 = kVar.c(serializationConfig, serializationConfig.f(cls));
        if (c10 != null) {
            D = new com.fasterxml.jackson.databind.ser.impl.i(c10.a(cVar), D);
        }
        if (z10) {
            this.f9492d.d(cls, D);
        }
        return D;
    }

    /* access modifiers changed from: protected */
    public h<Object> _createAndCacheUntypedSerializer(JavaType javaType) throws JsonMappingException {
        h<Object> hVar;
        try {
            hVar = _createUntypedSerializer(javaType);
        } catch (IllegalArgumentException e10) {
            b0(e10, ClassUtil.k(e10), new Object[0]);
            hVar = null;
        }
        if (hVar != null) {
            this.f9492d.a(javaType, hVar, this);
        }
        return hVar;
    }

    protected SerializerProvider(SerializerProvider serializerProvider, SerializationConfig serializationConfig, k kVar) {
        this.f9494f = f9488n;
        this.f9496h = i.f10455c;
        h<Object> hVar = f9487m;
        this.f9497i = hVar;
        this.f9491c = kVar;
        this.f9489a = serializationConfig;
        SerializerCache serializerCache = serializerProvider.f9492d;
        this.f9492d = serializerCache;
        this.f9494f = serializerProvider.f9494f;
        this.f9495g = serializerProvider.f9495g;
        h<Object> hVar2 = serializerProvider.f9496h;
        this.f9496h = hVar2;
        this.f9497i = serializerProvider.f9497i;
        this.f9500l = hVar2 == hVar;
        this.f9490b = serializationConfig.I();
        this.f9493e = serializationConfig.J();
        this.f9498j = serializerCache.e();
    }
}
