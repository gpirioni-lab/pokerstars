package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.p;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.n;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

public class AbstractDeserializer extends f<Object> implements b, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final JavaType f9565a;

    /* renamed from: b  reason: collision with root package name */
    protected final l f9566b;

    /* renamed from: c  reason: collision with root package name */
    protected final Map<String, SettableBeanProperty> f9567c;

    /* renamed from: d  reason: collision with root package name */
    protected transient Map<String, SettableBeanProperty> f9568d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f9569e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f9570f;

    /* renamed from: g  reason: collision with root package name */
    protected final boolean f9571g;

    /* renamed from: h  reason: collision with root package name */
    protected final boolean f9572h;

    public AbstractDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, b bVar, Map<String, SettableBeanProperty> map, Map<String, SettableBeanProperty> map2) {
        JavaType z10 = bVar.z();
        this.f9565a = z10;
        this.f9566b = beanDeserializerBuilder.n();
        this.f9567c = map;
        this.f9568d = map2;
        Class<?> p10 = z10.p();
        this.f9569e = p10.isAssignableFrom(String.class);
        boolean z11 = false;
        this.f9570f = p10 == Boolean.TYPE || p10.isAssignableFrom(Boolean.class);
        this.f9571g = p10 == Integer.TYPE || p10.isAssignableFrom(Integer.class);
        this.f9572h = (p10 == Double.TYPE || p10.isAssignableFrom(Double.class)) ? true : z11;
    }

    public static AbstractDeserializer q(b bVar) {
        return new AbstractDeserializer(bVar);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeFromObjectId(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object f10 = this.f9566b.f(jsonParser, deserializationContext);
        l lVar = this.f9566b;
        r w10 = deserializationContext.w(f10, lVar.f9757c, lVar.f9758d);
        Object f11 = w10.f();
        if (f11 != null) {
            return f11;
        }
        throw new k(jsonParser, "Could not resolve Object Id [" + f10 + "] -- unresolved forward-reference?", jsonParser.L(), w10);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeIfNatural(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        switch (jsonParser.X()) {
            case 6:
                if (this.f9569e) {
                    return jsonParser.X0();
                }
                return null;
            case 7:
                if (this.f9571g) {
                    return Integer.valueOf(jsonParser.f0());
                }
                return null;
            case 8:
                if (this.f9572h) {
                    return Double.valueOf(jsonParser.a0());
                }
                return null;
            case 9:
                if (this.f9570f) {
                    return Boolean.TRUE;
                }
                return null;
            case 10:
                if (this.f9570f) {
                    return Boolean.FALSE;
                }
                return null;
            default:
                return null;
        }
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        d a10;
        o x10;
        SettableBeanProperty settableBeanProperty;
        JavaType javaType;
        d0 d0Var;
        SettableBeanProperty settableBeanProperty2;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (cVar != null && z10 != null && (a10 = cVar.a()) != null && (x10 = z10.x(a10)) != null) {
            h0 h10 = deserializationContext.h(a10, x10);
            o y10 = z10.y(a10, x10);
            Class<? extends d0<?>> c10 = y10.c();
            if (c10 == g0.class) {
                n d10 = y10.d();
                Map<String, SettableBeanProperty> map = this.f9568d;
                if (map == null) {
                    settableBeanProperty2 = null;
                } else {
                    settableBeanProperty2 = map.get(d10.c());
                }
                if (settableBeanProperty2 == null) {
                    deserializationContext.i(this.f9565a, String.format("Invalid Object Id definition for %s: cannot find property with name '%s'", new Object[]{m().getName(), d10}));
                }
                JavaType type = settableBeanProperty2.getType();
                d0Var = new p(y10.f());
                javaType = type;
                settableBeanProperty = settableBeanProperty2;
            } else {
                h10 = deserializationContext.h(a10, y10);
                JavaType javaType2 = deserializationContext.e().n(deserializationContext.o(c10), d0.class)[0];
                d0Var = deserializationContext.g(a10, y10);
                settableBeanProperty = null;
                javaType = javaType2;
            }
            return new AbstractDeserializer(this, l.a(javaType, y10.d(), d0Var, deserializationContext.x(javaType), settableBeanProperty, h10), (Map<String, SettableBeanProperty>) null);
        } else if (this.f9568d == null) {
            return this;
        } else {
            return new AbstractDeserializer(this, this.f9566b, (Map<String, SettableBeanProperty>) null);
        }
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return deserializationContext.L(this.f9565a.p(), new ValueInstantiator.a(this.f9565a), jsonParser, "abstract types either need to be mapped to concrete types, have custom deserializer, or contain additional type information", new Object[0]);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        h W;
        if (!(this.f9566b == null || (W = jsonParser.W()) == null)) {
            if (W.isScalarValue()) {
                return _deserializeFromObjectId(jsonParser, deserializationContext);
            }
            if (W == h.START_OBJECT) {
                W = jsonParser.t1();
            }
            if (W == h.FIELD_NAME && this.f9566b.e() && this.f9566b.d(jsonParser.V(), jsonParser)) {
                return _deserializeFromObjectId(jsonParser, deserializationContext);
            }
        }
        Object _deserializeIfNatural = _deserializeIfNatural(jsonParser, deserializationContext);
        if (_deserializeIfNatural != null) {
            return _deserializeIfNatural;
        }
        return cVar.e(jsonParser, deserializationContext);
    }

    public SettableBeanProperty g(String str) {
        Map<String, SettableBeanProperty> map = this.f9567c;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public l l() {
        return this.f9566b;
    }

    public Class<?> m() {
        return this.f9565a.p();
    }

    public boolean n() {
        return true;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return null;
    }

    protected AbstractDeserializer(b bVar) {
        JavaType z10 = bVar.z();
        this.f9565a = z10;
        this.f9566b = null;
        this.f9567c = null;
        Class<?> p10 = z10.p();
        this.f9569e = p10.isAssignableFrom(String.class);
        boolean z11 = false;
        this.f9570f = p10 == Boolean.TYPE || p10.isAssignableFrom(Boolean.class);
        this.f9571g = p10 == Integer.TYPE || p10.isAssignableFrom(Integer.class);
        this.f9572h = (p10 == Double.TYPE || p10.isAssignableFrom(Double.class)) ? true : z11;
    }

    protected AbstractDeserializer(AbstractDeserializer abstractDeserializer, l lVar, Map<String, SettableBeanProperty> map) {
        this.f9565a = abstractDeserializer.f9565a;
        this.f9567c = abstractDeserializer.f9567c;
        this.f9569e = abstractDeserializer.f9569e;
        this.f9570f = abstractDeserializer.f9570f;
        this.f9571g = abstractDeserializer.f9571g;
        this.f9572h = abstractDeserializer.f9572h;
        this.f9566b = lVar;
        this.f9568d = map;
    }
}
