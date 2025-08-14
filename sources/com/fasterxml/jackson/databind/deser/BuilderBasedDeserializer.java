package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayBuilderDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

public class BuilderBasedDeserializer extends BeanDeserializerBase {
    private static final long serialVersionUID = 1;

    /* renamed from: x  reason: collision with root package name */
    protected final e f9624x;

    /* renamed from: y  reason: collision with root package name */
    protected final JavaType f9625y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BuilderBasedDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, b bVar, JavaType javaType, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, Set<String> set, boolean z10, boolean z11) {
        super(beanDeserializerBuilder, bVar, beanPropertyMap, map, set, z10, z11);
        this.f9625y = javaType;
        this.f9624x = beanDeserializerBuilder.l();
        if (this.f9608v != null) {
            throw new IllegalArgumentException("Cannot use Object Id with Builder-based deserialization (type " + bVar.z() + ")");
        }
    }

    private final Object l0(JsonParser jsonParser, DeserializationContext deserializationContext, h hVar) throws IOException {
        Object s10 = this.f9592f.s(deserializationContext);
        while (jsonParser.W() == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(V);
            if (d10 != null) {
                try {
                    s10 = d10.j(jsonParser, deserializationContext, s10);
                } catch (Exception e10) {
                    b0(e10, s10, V, deserializationContext);
                }
            } else {
                V(jsonParser, deserializationContext, s10, V);
            }
            jsonParser.t1();
        }
        return s10;
    }

    /* access modifiers changed from: protected */
    public BeanDeserializerBase D() {
        return new BeanAsArrayBuilderDeserializer(this, this.f9625y, this.f9598l.f(), this.f9624x);
    }

    public Object J(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> y10;
        if (!this.f9596j) {
            Object s10 = this.f9592f.s(deserializationContext);
            if (this.f9599m != null) {
                W(deserializationContext, s10);
            }
            if (this.f9603q && (y10 = deserializationContext.y()) != null) {
                return j0(jsonParser, deserializationContext, s10, y10);
            }
            while (jsonParser.W() == h.FIELD_NAME) {
                String V = jsonParser.V();
                jsonParser.t1();
                SettableBeanProperty d10 = this.f9598l.d(V);
                if (d10 != null) {
                    try {
                        s10 = d10.j(jsonParser, deserializationContext, s10);
                    } catch (Exception e10) {
                        b0(e10, s10, V, deserializationContext);
                    }
                } else {
                    V(jsonParser, deserializationContext, s10, V);
                }
                jsonParser.t1();
            }
            return s10;
        } else if (this.f9606t != null) {
            return h0(jsonParser, deserializationContext);
        } else {
            if (this.f9607u != null) {
                return f0(jsonParser, deserializationContext);
            }
            return L(jsonParser, deserializationContext);
        }
    }

    public BeanDeserializerBase Y(BeanPropertyMap beanPropertyMap) {
        return new BuilderBasedDeserializer(this, beanPropertyMap);
    }

    public BeanDeserializerBase Z(Set<String> set) {
        return new BuilderBasedDeserializer(this, set);
    }

    /* access modifiers changed from: protected */
    public final Object _deserialize(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Class<?> y10;
        if (this.f9599m != null) {
            W(deserializationContext, obj);
        }
        if (this.f9606t != null) {
            if (jsonParser.l1(h.START_OBJECT)) {
                jsonParser.t1();
            }
            TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
            tokenBuffer.y1();
            return i0(jsonParser, deserializationContext, obj, tokenBuffer);
        } else if (this.f9607u != null) {
            return g0(jsonParser, deserializationContext, obj);
        } else {
            if (this.f9603q && (y10 = deserializationContext.y()) != null) {
                return j0(jsonParser, deserializationContext, obj, y10);
            }
            h W = jsonParser.W();
            if (W == h.START_OBJECT) {
                W = jsonParser.t1();
            }
            while (W == h.FIELD_NAME) {
                String V = jsonParser.V();
                jsonParser.t1();
                SettableBeanProperty d10 = this.f9598l.d(V);
                if (d10 != null) {
                    try {
                        obj = d10.j(jsonParser, deserializationContext, obj);
                    } catch (Exception e10) {
                        b0(e10, obj, V, deserializationContext);
                    }
                } else {
                    V(jsonParser, deserializationContext, m(), V);
                }
                W = jsonParser.t1();
            }
            return obj;
        }
    }

    /* access modifiers changed from: protected */
    public Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        Object obj;
        o oVar = this.f9595i;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, this.f9608v);
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        h W = jsonParser.W();
        TokenBuffer tokenBuffer = null;
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = oVar.d(V);
            if (d10 != null) {
                if (cls != null && !d10.D(cls)) {
                    jsonParser.C1();
                } else if (e10.a(d10, d10.h(jsonParser, deserializationContext))) {
                    jsonParser.t1();
                    try {
                        Object a10 = oVar.a(deserializationContext, e10);
                        if (a10.getClass() != this.f9590d.p()) {
                            return T(jsonParser, deserializationContext, a10, tokenBuffer);
                        }
                        if (tokenBuffer != null) {
                            a10 = U(deserializationContext, a10, tokenBuffer);
                        }
                        return _deserialize(jsonParser, deserializationContext, a10);
                    } catch (Exception e11) {
                        b0(e11, this.f9590d.p(), V, deserializationContext);
                    }
                } else {
                    continue;
                }
            } else if (!e10.h(V)) {
                SettableBeanProperty d11 = this.f9598l.d(V);
                if (d11 != null) {
                    e10.d(d11, d11.h(jsonParser, deserializationContext));
                } else {
                    Set<String> set = this.f9601o;
                    if (set == null || !set.contains(V)) {
                        SettableAnyProperty settableAnyProperty = this.f9600n;
                        if (settableAnyProperty != null) {
                            e10.b(settableAnyProperty, V, settableAnyProperty.a(jsonParser, deserializationContext));
                        } else {
                            if (tokenBuffer == null) {
                                tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
                            }
                            tokenBuffer.d1(V);
                            tokenBuffer.O1(jsonParser);
                        }
                    } else {
                        S(jsonParser, deserializationContext, m(), V);
                    }
                }
            }
            W = jsonParser.t1();
        }
        try {
            obj = oVar.a(deserializationContext, e10);
        } catch (Exception e12) {
            obj = c0(e12, deserializationContext);
        }
        if (tokenBuffer == null) {
            return obj;
        }
        if (obj.getClass() != this.f9590d.p()) {
            return T((JsonParser) null, deserializationContext, obj, tokenBuffer);
        }
        return U(deserializationContext, obj, tokenBuffer);
    }

    public BeanDeserializerBase a0(l lVar) {
        return new BuilderBasedDeserializer(this, lVar);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.p1()) {
            h t12 = jsonParser.t1();
            if (this.f9597k) {
                return k0(deserializationContext, l0(jsonParser, deserializationContext, t12));
            }
            return k0(deserializationContext, J(jsonParser, deserializationContext));
        }
        switch (jsonParser.X()) {
            case 2:
            case 5:
                return k0(deserializationContext, J(jsonParser, deserializationContext));
            case 3:
                return k0(deserializationContext, E(jsonParser, deserializationContext));
            case 6:
                return k0(deserializationContext, M(jsonParser, deserializationContext));
            case 7:
                return k0(deserializationContext, I(jsonParser, deserializationContext));
            case 8:
                return k0(deserializationContext, G(jsonParser, deserializationContext));
            case 9:
            case 10:
                return k0(deserializationContext, F(jsonParser, deserializationContext));
            case 12:
                return jsonParser.b0();
            default:
                return deserializationContext.P(m(), jsonParser);
        }
    }

    /* access modifiers changed from: protected */
    public Object d0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JavaType javaType = this.f9625y;
        return deserializationContext.i(javaType, String.format("Deserialization (of %s) with Builder, External type id, @JsonCreator not yet implemented", new Object[]{javaType}));
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        JavaType javaType = this.f9625y;
        Class<?> m10 = m();
        Class<?> cls = obj.getClass();
        if (m10.isAssignableFrom(cls)) {
            return deserializationContext.i(javaType, String.format("Deserialization of %s by passing existing Builder (%s) instance not supported", new Object[]{javaType, m10.getName()}));
        }
        return deserializationContext.i(javaType, String.format("Deserialization of %s by passing existing instance (of %s) not supported", new Object[]{javaType, cls.getName()}));
    }

    /* access modifiers changed from: protected */
    public Object e0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        o oVar = this.f9595i;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, this.f9608v);
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.y1();
        h W = jsonParser.W();
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = oVar.d(V);
            if (d10 != null) {
                if (e10.a(d10, d10.h(jsonParser, deserializationContext))) {
                    jsonParser.t1();
                    try {
                        Object a10 = oVar.a(deserializationContext, e10);
                        if (a10.getClass() != this.f9590d.p()) {
                            return T(jsonParser, deserializationContext, a10, tokenBuffer);
                        }
                        return i0(jsonParser, deserializationContext, a10, tokenBuffer);
                    } catch (Exception e11) {
                        b0(e11, this.f9590d.p(), V, deserializationContext);
                    }
                } else {
                    continue;
                }
            } else if (!e10.h(V)) {
                SettableBeanProperty d11 = this.f9598l.d(V);
                if (d11 != null) {
                    e10.d(d11, d11.h(jsonParser, deserializationContext));
                } else {
                    Set<String> set = this.f9601o;
                    if (set == null || !set.contains(V)) {
                        tokenBuffer.d1(V);
                        tokenBuffer.O1(jsonParser);
                        SettableAnyProperty settableAnyProperty = this.f9600n;
                        if (settableAnyProperty != null) {
                            e10.b(settableAnyProperty, V, settableAnyProperty.a(jsonParser, deserializationContext));
                        }
                    } else {
                        S(jsonParser, deserializationContext, m(), V);
                    }
                }
            }
            W = jsonParser.t1();
        }
        tokenBuffer.a1();
        try {
            return this.f9606t.b(jsonParser, deserializationContext, oVar.a(deserializationContext, e10), tokenBuffer);
        } catch (Exception e12) {
            return c0(e12, deserializationContext);
        }
    }

    /* access modifiers changed from: protected */
    public Object f0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9595i != null) {
            return d0(jsonParser, deserializationContext);
        }
        return g0(jsonParser, deserializationContext, this.f9592f.s(deserializationContext));
    }

    /* access modifiers changed from: protected */
    public Object g0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Class<?> cls;
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        ExternalTypeHandler f10 = this.f9607u.f();
        h W = jsonParser.W();
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            h t12 = jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(V);
            if (d10 != null) {
                if (t12.isScalarValue()) {
                    f10.e(jsonParser, deserializationContext, V, obj);
                }
                if (cls == null || d10.D(cls)) {
                    try {
                        obj = d10.j(jsonParser, deserializationContext, obj);
                    } catch (Exception e10) {
                        b0(e10, obj, V, deserializationContext);
                    }
                } else {
                    jsonParser.C1();
                }
            } else {
                Set<String> set = this.f9601o;
                if (set != null && set.contains(V)) {
                    S(jsonParser, deserializationContext, obj, V);
                } else if (!f10.d(jsonParser, deserializationContext, V, obj)) {
                    SettableAnyProperty settableAnyProperty = this.f9600n;
                    if (settableAnyProperty != null) {
                        try {
                            settableAnyProperty.b(jsonParser, deserializationContext, obj, V);
                        } catch (Exception e11) {
                            b0(e11, obj, V, deserializationContext);
                        }
                    } else {
                        z(jsonParser, deserializationContext, obj, V);
                    }
                }
            }
            W = jsonParser.t1();
        }
        return f10.c(jsonParser, deserializationContext, obj);
    }

    /* access modifiers changed from: protected */
    public Object h0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        f<Object> fVar = this.f9593g;
        if (fVar != null) {
            return this.f9592f.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        if (this.f9595i != null) {
            return e0(jsonParser, deserializationContext);
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.y1();
        Object s10 = this.f9592f.s(deserializationContext);
        if (this.f9599m != null) {
            W(deserializationContext, s10);
        }
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        while (jsonParser.W() == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(V);
            if (d10 == null) {
                Set<String> set = this.f9601o;
                if (set == null || !set.contains(V)) {
                    tokenBuffer.d1(V);
                    tokenBuffer.O1(jsonParser);
                    SettableAnyProperty settableAnyProperty = this.f9600n;
                    if (settableAnyProperty != null) {
                        try {
                            settableAnyProperty.b(jsonParser, deserializationContext, s10, V);
                        } catch (Exception e10) {
                            b0(e10, s10, V, deserializationContext);
                        }
                    }
                } else {
                    S(jsonParser, deserializationContext, s10, V);
                }
            } else if (cls == null || d10.D(cls)) {
                try {
                    s10 = d10.j(jsonParser, deserializationContext, s10);
                } catch (Exception e11) {
                    b0(e11, s10, V, deserializationContext);
                }
            } else {
                jsonParser.C1();
            }
            jsonParser.t1();
        }
        tokenBuffer.a1();
        return this.f9606t.b(jsonParser, deserializationContext, s10, tokenBuffer);
    }

    /* access modifiers changed from: protected */
    public Object i0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        Class<?> cls;
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        h W = jsonParser.W();
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            SettableBeanProperty d10 = this.f9598l.d(V);
            jsonParser.t1();
            if (d10 == null) {
                Set<String> set = this.f9601o;
                if (set == null || !set.contains(V)) {
                    tokenBuffer.d1(V);
                    tokenBuffer.O1(jsonParser);
                    SettableAnyProperty settableAnyProperty = this.f9600n;
                    if (settableAnyProperty != null) {
                        settableAnyProperty.b(jsonParser, deserializationContext, obj, V);
                    }
                } else {
                    S(jsonParser, deserializationContext, obj, V);
                }
            } else if (cls == null || d10.D(cls)) {
                try {
                    obj = d10.j(jsonParser, deserializationContext, obj);
                } catch (Exception e10) {
                    b0(e10, obj, V, deserializationContext);
                }
            } else {
                jsonParser.C1();
            }
            W = jsonParser.t1();
        }
        tokenBuffer.a1();
        return this.f9606t.b(jsonParser, deserializationContext, obj, tokenBuffer);
    }

    /* access modifiers changed from: protected */
    public final Object j0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class<?> cls) throws IOException {
        h W = jsonParser.W();
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(V);
            if (d10 == null) {
                V(jsonParser, deserializationContext, obj, V);
            } else if (!d10.D(cls)) {
                jsonParser.C1();
            } else {
                try {
                    obj = d10.j(jsonParser, deserializationContext, obj);
                } catch (Exception e10) {
                    b0(e10, obj, V, deserializationContext);
                }
            }
            W = jsonParser.t1();
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public Object k0(DeserializationContext deserializationContext, Object obj) throws IOException {
        e eVar = this.f9624x;
        if (eVar == null) {
            return obj;
        }
        try {
            return eVar.m().invoke(obj, (Object[]) null);
        } catch (Exception e10) {
            return c0(e10, deserializationContext);
        }
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    public f<Object> p(m mVar) {
        return new BuilderBasedDeserializer(this, mVar);
    }

    protected BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, m mVar) {
        super((BeanDeserializerBase) builderBasedDeserializer, mVar);
        this.f9624x = builderBasedDeserializer.f9624x;
        this.f9625y = builderBasedDeserializer.f9625y;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, l lVar) {
        super((BeanDeserializerBase) builderBasedDeserializer, lVar);
        this.f9624x = builderBasedDeserializer.f9624x;
        this.f9625y = builderBasedDeserializer.f9625y;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, Set<String> set) {
        super((BeanDeserializerBase) builderBasedDeserializer, set);
        this.f9624x = builderBasedDeserializer.f9624x;
        this.f9625y = builderBasedDeserializer.f9625y;
    }

    public BuilderBasedDeserializer(BuilderBasedDeserializer builderBasedDeserializer, BeanPropertyMap beanPropertyMap) {
        super((BeanDeserializerBase) builderBasedDeserializer, beanPropertyMap);
        this.f9624x = builderBasedDeserializer.f9624x;
        this.f9625y = builderBasedDeserializer.f9625y;
    }
}
