package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.core.Base64Variant;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.cfg.ContextAttributes;
import com.fasterxml.jackson.databind.deser.DeserializerCache;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.e;
import com.fasterxml.jackson.databind.deser.f;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.deser.impl.t;
import com.fasterxml.jackson.databind.deser.k;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.d;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.ObjectBuffer;
import com.fasterxml.jackson.databind.util.l;
import java.io.IOException;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import s6.c;

public abstract class DeserializationContext extends DatabindContext implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final DeserializerCache f9396a;

    /* renamed from: b  reason: collision with root package name */
    protected final f f9397b;

    /* renamed from: c  reason: collision with root package name */
    protected final DeserializationConfig f9398c;

    /* renamed from: d  reason: collision with root package name */
    protected final int f9399d;

    /* renamed from: e  reason: collision with root package name */
    protected final Class<?> f9400e;

    /* renamed from: f  reason: collision with root package name */
    protected transient JsonParser f9401f;

    /* renamed from: g  reason: collision with root package name */
    protected transient ArrayBuilders f9402g;

    /* renamed from: h  reason: collision with root package name */
    protected transient ObjectBuffer f9403h;

    /* renamed from: i  reason: collision with root package name */
    protected transient DateFormat f9404i;

    /* renamed from: j  reason: collision with root package name */
    protected transient ContextAttributes f9405j;

    /* renamed from: k  reason: collision with root package name */
    protected l<JavaType> f9406k;

    protected DeserializationContext(f fVar, DeserializerCache deserializerCache) {
        if (fVar != null) {
            this.f9397b = fVar;
            this.f9396a = deserializerCache == null ? new DeserializerCache() : deserializerCache;
            this.f9399d = 0;
            this.f9398c = null;
            this.f9400e = null;
            this.f9405j = null;
            return;
        }
        throw new IllegalArgumentException("Cannot pass null DeserializerFactory");
    }

    public final ArrayBuilders A() {
        if (this.f9402g == null) {
            this.f9402g = new ArrayBuilders();
        }
        return this.f9402g;
    }

    public final Base64Variant B() {
        return this.f9398c.h();
    }

    /* renamed from: C */
    public DeserializationConfig d() {
        return this.f9398c;
    }

    /* access modifiers changed from: protected */
    public DateFormat D() {
        DateFormat dateFormat = this.f9404i;
        if (dateFormat != null) {
            return dateFormat;
        }
        DateFormat dateFormat2 = (DateFormat) this.f9398c.k().clone();
        this.f9404i = dateFormat2;
        return dateFormat2;
    }

    public final JsonFormat.Value E(Class<?> cls) {
        return this.f9398c.o(cls);
    }

    public final int F() {
        return this.f9399d;
    }

    public Locale G() {
        return this.f9398c.v();
    }

    public final JsonNodeFactory H() {
        return this.f9398c.W();
    }

    public final JsonParser I() {
        return this.f9401f;
    }

    public TimeZone J() {
        return this.f9398c.x();
    }

    public Object K(Class<?> cls, Object obj, Throwable th2) throws IOException {
        for (l<e> X = this.f9398c.X(); X != null; X = X.b()) {
            Object a10 = X.c().a(this, cls, obj, th2);
            if (a10 != e.f9670a) {
                if (_isCompatible(cls, a10)) {
                    return a10;
                }
                i(o(cls), String.format("DeserializationProblemHandler.handleInstantiationProblem() for type %s returned value of type %s", new Object[]{cls, ClassUtil.d(a10)}));
            }
        }
        ClassUtil.b0(th2);
        throw Y(cls, th2);
    }

    public Object L(Class<?> cls, ValueInstantiator valueInstantiator, JsonParser jsonParser, String str, Object... objArr) throws IOException {
        if (jsonParser == null) {
            jsonParser = I();
        }
        String _format = _format(str, objArr);
        for (l<e> X = this.f9398c.X(); X != null; X = X.b()) {
            Object c10 = X.c().c(this, cls, valueInstantiator, jsonParser, _format);
            if (c10 != e.f9670a) {
                if (_isCompatible(cls, c10)) {
                    return c10;
                }
                i(o(cls), String.format("DeserializationProblemHandler.handleMissingInstantiator() for type %s returned value of type %s", new Object[]{cls, ClassUtil.d(c10)}));
            }
        }
        if (valueInstantiator == null || valueInstantiator.j()) {
            return l0(cls, String.format("Cannot construct instance of %s (although at least one Creator exists): %s", new Object[]{ClassUtil.Q(cls), _format}), new Object[0]);
        }
        return i(o(cls), String.format("Cannot construct instance of %s (no Creators, like default construct, exist): %s", new Object[]{ClassUtil.Q(cls), _format}));
    }

    public JavaType M(JavaType javaType, d dVar, String str) throws IOException {
        l<e> X = this.f9398c.X();
        while (X != null) {
            JavaType d10 = X.c().d(this, javaType, dVar, str);
            if (d10 == null) {
                X = X.b();
            } else if (d10.x(Void.class)) {
                return null;
            } else {
                if (d10.K(javaType.p())) {
                    return d10;
                }
                throw f(javaType, (String) null, "problem handler tried to resolve into non-subtype: " + d10);
            }
        }
        throw d0(javaType, str);
    }

    public f<?> N(f<?> fVar, c cVar, JavaType javaType) throws JsonMappingException {
        if (fVar instanceof b) {
            this.f9406k = new l<>(javaType, this.f9406k);
            try {
                fVar = ((b) fVar).a(this, cVar);
            } finally {
                this.f9406k = this.f9406k.b();
            }
        }
        return fVar;
    }

    public f<?> O(f<?> fVar, c cVar, JavaType javaType) throws JsonMappingException {
        if (fVar instanceof b) {
            this.f9406k = new l<>(javaType, this.f9406k);
            try {
                fVar = ((b) fVar).a(this, cVar);
            } finally {
                this.f9406k = this.f9406k.b();
            }
        }
        return fVar;
    }

    public Object P(Class<?> cls, JsonParser jsonParser) throws IOException {
        return Q(cls, jsonParser.W(), jsonParser, (String) null, new Object[0]);
    }

    public Object Q(Class<?> cls, h hVar, JsonParser jsonParser, String str, Object... objArr) throws IOException {
        String _format = _format(str, objArr);
        for (l<e> X = this.f9398c.X(); X != null; X = X.b()) {
            Object e10 = X.c().e(this, cls, hVar, jsonParser, _format);
            if (e10 != e.f9670a) {
                if (_isCompatible(cls, e10)) {
                    return e10;
                }
                i(o(cls), String.format("DeserializationProblemHandler.handleUnexpectedToken() for type %s returned value of type %s", new Object[]{ClassUtil.Q(cls), ClassUtil.d(e10)}));
            }
        }
        if (_format == null) {
            if (hVar == null) {
                _format = String.format("Unexpected end-of-input when binding data into %s", new Object[]{ClassUtil.Q(cls)});
            } else {
                _format = String.format("Cannot deserialize instance of %s out of %s token", new Object[]{ClassUtil.Q(cls), hVar});
            }
        }
        l0(cls, _format, new Object[0]);
        return null;
    }

    public boolean R(JsonParser jsonParser, f<?> fVar, Object obj, String str) throws IOException {
        Collection<Object> collection;
        for (l<e> X = this.f9398c.X(); X != null; X = X.b()) {
            if (X.c().f(this, jsonParser, fVar, obj, str)) {
                return true;
            }
        }
        if (!Z(d.FAIL_ON_UNKNOWN_PROPERTIES)) {
            jsonParser.C1();
            return true;
        }
        if (fVar == null) {
            collection = null;
        } else {
            collection = fVar.j();
        }
        throw s6.h.t(this.f9401f, obj, str, collection);
    }

    public JavaType S(JavaType javaType, String str, d dVar, String str2) throws IOException {
        l<e> X = this.f9398c.X();
        while (X != null) {
            JavaType g10 = X.c().g(this, javaType, str, dVar, str2);
            if (g10 == null) {
                X = X.b();
            } else if (g10.x(Void.class)) {
                return null;
            } else {
                if (g10.K(javaType.p())) {
                    return g10;
                }
                throw f(javaType, str, "problem handler tried to resolve into non-subtype: " + g10);
            }
        }
        if (!Z(d.FAIL_ON_INVALID_SUBTYPE)) {
            return null;
        }
        throw f(javaType, str, str2);
    }

    public Object T(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String _format = _format(str2, objArr);
        l<e> X = this.f9398c.X();
        while (X != null) {
            Object h10 = X.c().h(this, cls, str, _format);
            if (h10 == e.f9670a) {
                X = X.b();
            } else if (h10 == null || cls.isInstance(h10)) {
                return h10;
            } else {
                throw v0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", new Object[]{cls, h10.getClass()}));
            }
        }
        throw s0(cls, str, _format);
    }

    public Object U(JavaType javaType, Object obj, JsonParser jsonParser) throws IOException {
        l<e> X = this.f9398c.X();
        Class<?> p10 = javaType.p();
        while (X != null) {
            Object i10 = X.c().i(this, javaType, obj, jsonParser);
            if (i10 == e.f9670a) {
                X = X.b();
            } else if (i10 == null || p10.isInstance(i10)) {
                return i10;
            } else {
                throw JsonMappingException.g(jsonParser, _format("DeserializationProblemHandler.handleWeirdNativeValue() for type %s returned value of type %s", javaType, i10.getClass()));
            }
        }
        throw t0(obj, p10);
    }

    public Object V(Class<?> cls, Number number, String str, Object... objArr) throws IOException {
        String _format = _format(str, objArr);
        l<e> X = this.f9398c.X();
        while (X != null) {
            Object j10 = X.c().j(this, cls, number, _format);
            if (j10 == e.f9670a) {
                X = X.b();
            } else if (_isCompatible(cls, j10)) {
                return j10;
            } else {
                throw u0(number, cls, _format("DeserializationProblemHandler.handleWeirdNumberValue() for type %s returned value of type %s", cls, j10.getClass()));
            }
        }
        throw u0(number, cls, _format);
    }

    public Object W(Class<?> cls, String str, String str2, Object... objArr) throws IOException {
        String _format = _format(str2, objArr);
        l<e> X = this.f9398c.X();
        while (X != null) {
            Object k10 = X.c().k(this, cls, str, _format);
            if (k10 == e.f9670a) {
                X = X.b();
            } else if (_isCompatible(cls, k10)) {
                return k10;
            } else {
                throw v0(str, cls, String.format("DeserializationProblemHandler.handleWeirdStringValue() for type %s returned value of type %s", new Object[]{cls, k10.getClass()}));
            }
        }
        throw v0(str, cls, _format);
    }

    public final boolean X(int i10) {
        return (i10 & this.f9399d) != 0;
    }

    public JsonMappingException Y(Class<?> cls, Throwable th2) {
        String str;
        JavaType o10 = o(cls);
        if (th2 == null) {
            str = "N/A";
        } else {
            str = ClassUtil.k(th2);
            if (str == null) {
                str = ClassUtil.Q(th2.getClass());
            }
        }
        s6.b t10 = s6.b.t(this.f9401f, String.format("Cannot construct instance of %s, problem: %s", new Object[]{ClassUtil.Q(cls), str}), o10);
        t10.initCause(th2);
        return t10;
    }

    public final boolean Z(d dVar) {
        return (dVar.getMask() & this.f9399d) != 0;
    }

    /* access modifiers changed from: protected */
    public boolean _isCompatible(Class<?> cls, Object obj) {
        if (obj == null || cls.isInstance(obj)) {
            return true;
        }
        if (!cls.isPrimitive() || !ClassUtil.h0(cls).isInstance(obj)) {
            return false;
        }
        return true;
    }

    public final boolean a0(j jVar) {
        return this.f9398c.C(jVar);
    }

    public abstract i b0(a aVar, Object obj) throws JsonMappingException;

    public final ObjectBuffer c0() {
        ObjectBuffer objectBuffer = this.f9403h;
        if (objectBuffer == null) {
            return new ObjectBuffer();
        }
        this.f9403h = null;
        return objectBuffer;
    }

    public JsonMappingException d0(JavaType javaType, String str) {
        return s6.e.t(this.f9401f, _colonConcat(String.format("Missing type id when trying to resolve subtype of %s", new Object[]{javaType}), str), javaType, (String) null);
    }

    public final TypeFactory e() {
        return this.f9398c.y();
    }

    public Date e0(String str) throws IllegalArgumentException {
        try {
            return D().parse(str);
        } catch (ParseException e10) {
            throw new IllegalArgumentException(String.format("Failed to parse Date value '%s': %s", new Object[]{str, ClassUtil.k(e10)}));
        }
    }

    public JsonMappingException f(JavaType javaType, String str, String str2) {
        return s6.e.t(this.f9401f, _colonConcat(String.format("Could not resolve type id '%s' as a subtype of %s", new Object[]{str, javaType}), str2), javaType, str);
    }

    public <T> T f0(f<?> fVar) throws JsonMappingException {
        if (a0(j.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return null;
        }
        JavaType o10 = o(fVar.m());
        throw s6.b.t(I(), String.format("Invalid configuration: values of type %s cannot be merged", new Object[]{o10}), o10);
    }

    public <T> T g0(b bVar, j jVar, String str, Object... objArr) throws JsonMappingException {
        String _format = _format(str, objArr);
        throw s6.b.s(this.f9401f, String.format("Invalid definition for property %s (of type %s): %s", new Object[]{ClassUtil.P(jVar), ClassUtil.Q(bVar.s()), _format}), bVar, jVar);
    }

    public <T> T h0(b bVar, String str, Object... objArr) throws JsonMappingException {
        throw s6.b.s(this.f9401f, String.format("Invalid type definition for type %s: %s", new Object[]{ClassUtil.Q(bVar.s()), _format(str, objArr)}), bVar, (j) null);
    }

    public <T> T i(JavaType javaType, String str) throws JsonMappingException {
        throw s6.b.t(this.f9401f, str, javaType);
    }

    public <T> T i0(c cVar, String str, Object... objArr) throws JsonMappingException {
        JavaType javaType;
        String _format = _format(str, objArr);
        if (cVar == null) {
            javaType = null;
        } else {
            javaType = cVar.getType();
        }
        throw s6.f.q(I(), javaType, _format);
    }

    public <T> T j0(JavaType javaType, String str, Object... objArr) throws JsonMappingException {
        throw s6.f.q(I(), javaType, _format(str, objArr));
    }

    public <T> T k0(f<?> fVar, String str, Object... objArr) throws JsonMappingException {
        throw s6.f.r(I(), fVar.m(), _format(str, objArr));
    }

    public final boolean l() {
        return this.f9398c.b();
    }

    public <T> T l0(Class<?> cls, String str, Object... objArr) throws JsonMappingException {
        throw s6.f.r(I(), cls, _format(str, objArr));
    }

    public abstract void m() throws k;

    public <T> T m0(Class<?> cls, JsonParser jsonParser, h hVar) throws JsonMappingException {
        throw s6.f.r(jsonParser, cls, String.format("Trailing token (of type %s) found after value (bound as %s): not allowed as per `DeserializationFeature.FAIL_ON_TRAILING_TOKENS`", new Object[]{hVar, ClassUtil.Q(cls)}));
    }

    public Calendar n(Date date) {
        Calendar instance = Calendar.getInstance(J());
        instance.setTime(date);
        return instance;
    }

    public <T> T n0(com.fasterxml.jackson.databind.deser.impl.l lVar, Object obj) throws JsonMappingException {
        return i0(lVar.f9760f, String.format("No Object Id found for an instance of %s, to assign to property '%s'", new Object[]{ClassUtil.d(obj), lVar.f9756b}), new Object[0]);
    }

    public final JavaType o(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return this.f9398c.f(cls);
    }

    public void o0(JavaType javaType, h hVar, String str, Object... objArr) throws JsonMappingException {
        throw w0(I(), javaType, hVar, _format(str, objArr));
    }

    public abstract f<Object> p(a aVar, Object obj) throws JsonMappingException;

    public void p0(f<?> fVar, h hVar, String str, Object... objArr) throws JsonMappingException {
        throw x0(I(), fVar.m(), hVar, _format(str, objArr));
    }

    @Deprecated
    public JsonMappingException q(Class<?> cls) {
        JsonParser jsonParser = this.f9401f;
        return s6.f.r(jsonParser, cls, "Unexpected end-of-input when trying to deserialize a " + cls.getName());
    }

    public void q0(Class<?> cls, h hVar, String str, Object... objArr) throws JsonMappingException {
        throw x0(I(), cls, hVar, _format(str, objArr));
    }

    public Class<?> r(String str) throws ClassNotFoundException {
        return e().m(str);
    }

    public final void r0(ObjectBuffer objectBuffer) {
        if (this.f9403h == null || objectBuffer.f() >= this.f9403h.f()) {
            this.f9403h = objectBuffer;
        }
    }

    public final f<Object> s(JavaType javaType, c cVar) throws JsonMappingException {
        f<Object> e10 = this.f9396a.e(this, this.f9397b, javaType);
        if (e10 != null) {
            return O(e10, cVar, javaType);
        }
        return e10;
    }

    public JsonMappingException s0(Class<?> cls, String str, String str2) {
        return c.t(this.f9401f, String.format("Cannot deserialize Map key of type %s from String %s: %s", new Object[]{ClassUtil.Q(cls), _quotedString(str), str2}), str, cls);
    }

    public final Object t(Object obj, c cVar, Object obj2) throws JsonMappingException {
        j(ClassUtil.e(obj), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", new Object[]{obj}));
        throw null;
    }

    public JsonMappingException t0(Object obj, Class<?> cls) {
        return c.t(this.f9401f, String.format("Cannot deserialize value of type %s from native value (`JsonToken.VALUE_EMBEDDED_OBJECT`) of type %s: incompatible types", new Object[]{ClassUtil.Q(cls), ClassUtil.d(obj)}), obj, cls);
    }

    public final i u(JavaType javaType, c cVar) throws JsonMappingException {
        i d10 = this.f9396a.d(this, this.f9397b, javaType);
        if (d10 instanceof com.fasterxml.jackson.databind.deser.c) {
            return ((com.fasterxml.jackson.databind.deser.c) d10).a(this, cVar);
        }
        return d10;
    }

    public JsonMappingException u0(Number number, Class<?> cls, String str) {
        return c.t(this.f9401f, String.format("Cannot deserialize value of type %s from number %s: %s", new Object[]{ClassUtil.Q(cls), String.valueOf(number), str}), number, cls);
    }

    public final f<Object> v(JavaType javaType) throws JsonMappingException {
        return this.f9396a.e(this, this.f9397b, javaType);
    }

    public JsonMappingException v0(String str, Class<?> cls, String str2) {
        return c.t(this.f9401f, String.format("Cannot deserialize value of type %s from String %s: %s", new Object[]{ClassUtil.Q(cls), _quotedString(str), str2}), str, cls);
    }

    public abstract r w(Object obj, d0<?> d0Var, h0 h0Var);

    public JsonMappingException w0(JsonParser jsonParser, JavaType javaType, h hVar, String str) {
        return s6.f.q(jsonParser, javaType, _colonConcat(String.format("Unexpected token (%s), expected %s", new Object[]{jsonParser.W(), hVar}), str));
    }

    public final f<Object> x(JavaType javaType) throws JsonMappingException {
        f<Object> e10 = this.f9396a.e(this, this.f9397b, javaType);
        if (e10 == null) {
            return null;
        }
        f<?> O = O(e10, (c) null, javaType);
        com.fasterxml.jackson.databind.jsontype.c l10 = this.f9397b.l(this.f9398c, javaType);
        if (l10 != null) {
            return new t(l10.g((c) null), O);
        }
        return O;
    }

    public JsonMappingException x0(JsonParser jsonParser, Class<?> cls, h hVar, String str) {
        return s6.f.r(jsonParser, cls, _colonConcat(String.format("Unexpected token (%s), expected %s", new Object[]{jsonParser.W(), hVar}), str));
    }

    public final Class<?> y() {
        return this.f9400e;
    }

    public final AnnotationIntrospector z() {
        return this.f9398c.g();
    }

    protected DeserializationContext(DeserializationContext deserializationContext, DeserializationConfig deserializationConfig, JsonParser jsonParser, e eVar) {
        this.f9396a = deserializationContext.f9396a;
        this.f9397b = deserializationContext.f9397b;
        this.f9398c = deserializationConfig;
        this.f9399d = deserializationConfig.V();
        this.f9400e = deserializationConfig.I();
        this.f9401f = jsonParser;
        this.f9405j = deserializationConfig.J();
    }
}
