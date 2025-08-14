package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.deser.j;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.i;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.util.EnumMap;

public class EnumMapDeserializer extends e<EnumMap<?, ?>> implements b, j {
    private static final long serialVersionUID = 1;

    /* renamed from: h  reason: collision with root package name */
    protected final Class<?> f9812h;

    /* renamed from: i  reason: collision with root package name */
    protected i f9813i;

    /* renamed from: j  reason: collision with root package name */
    protected f<Object> f9814j;

    /* renamed from: k  reason: collision with root package name */
    protected final c f9815k;

    /* renamed from: l  reason: collision with root package name */
    protected final ValueInstantiator f9816l;

    /* renamed from: m  reason: collision with root package name */
    protected f<Object> f9817m;

    /* renamed from: n  reason: collision with root package name */
    protected o f9818n;

    public EnumMapDeserializer(JavaType javaType, ValueInstantiator valueInstantiator, i iVar, f<?> fVar, c cVar, com.fasterxml.jackson.databind.deser.i iVar2) {
        super(javaType, iVar2, (Boolean) null);
        this.f9812h = javaType.o().p();
        this.f9813i = iVar;
        this.f9814j = fVar;
        this.f9815k = cVar;
        this.f9816l = valueInstantiator;
    }

    public f<Object> D() {
        return this.f9814j;
    }

    /* access modifiers changed from: protected */
    public EnumMap<?, ?> G(DeserializationContext deserializationContext) throws JsonMappingException {
        ValueInstantiator valueInstantiator = this.f9816l;
        if (valueInstantiator == null) {
            return new EnumMap<>(this.f9812h);
        }
        try {
            if (valueInstantiator.h()) {
                return (EnumMap) this.f9816l.s(deserializationContext);
            }
            return (EnumMap) deserializationContext.L(m(), E(), (JsonParser) null, "no default constructor found", new Object[0]);
        } catch (IOException e10) {
            return (EnumMap) ClassUtil.Z(deserializationContext, e10);
        }
    }

    /* renamed from: H */
    public EnumMap<?, ?> d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9818n != null) {
            return _deserializeUsingProperties(jsonParser, deserializationContext);
        }
        f<Object> fVar = this.f9817m;
        if (fVar != null) {
            return (EnumMap) this.f9816l.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        h W = jsonParser.W();
        if (W == h.START_OBJECT || W == h.FIELD_NAME || W == h.END_OBJECT) {
            return e(jsonParser, deserializationContext, G(deserializationContext));
        }
        if (W == h.VALUE_STRING) {
            return (EnumMap) this.f9816l.q(deserializationContext, jsonParser.X0());
        }
        return (EnumMap) _deserializeFromEmpty(jsonParser, deserializationContext);
    }

    /* renamed from: I */
    public EnumMap<?, ?> e(JsonParser jsonParser, DeserializationContext deserializationContext, EnumMap enumMap) throws IOException {
        String str;
        Object obj;
        jsonParser.z1(enumMap);
        f<Object> fVar = this.f9814j;
        c cVar = this.f9815k;
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else {
            h W = jsonParser.W();
            h hVar = h.FIELD_NAME;
            if (W != hVar) {
                if (W == h.END_OBJECT) {
                    return enumMap;
                }
                deserializationContext.p0(this, hVar, (String) null, new Object[0]);
            }
            str = jsonParser.V();
        }
        while (str != null) {
            Enum enumR = (Enum) this.f9813i.a(str, deserializationContext);
            h t12 = jsonParser.t1();
            if (enumR != null) {
                try {
                    if (t12 == h.VALUE_NULL) {
                        if (!this.f9931g) {
                            obj = this.f9929e.b(deserializationContext);
                        }
                    } else if (cVar == null) {
                        obj = fVar.d(jsonParser, deserializationContext);
                    } else {
                        obj = fVar.f(jsonParser, deserializationContext, cVar);
                    }
                    enumMap.put(enumR, obj);
                } catch (Exception e10) {
                    return (EnumMap) F(e10, enumMap, str);
                }
            } else if (!deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                return (EnumMap) deserializationContext.W(this.f9812h, str, "value not one of declared Enum instance names for %s", this.f9928d.o());
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
        return enumMap;
    }

    public EnumMapDeserializer J(i iVar, f<?> fVar, c cVar, com.fasterxml.jackson.databind.deser.i iVar2) {
        if (iVar == this.f9813i && iVar2 == this.f9929e && fVar == this.f9814j && cVar == this.f9815k) {
            return this;
        }
        return new EnumMapDeserializer(this, iVar, fVar, cVar, iVar2);
    }

    public EnumMap<?, ?> _deserializeUsingProperties(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str;
        Object obj;
        o oVar = this.f9818n;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, (l) null);
        if (jsonParser.p1()) {
            str = jsonParser.r1();
        } else if (jsonParser.l1(h.FIELD_NAME)) {
            str = jsonParser.V();
        } else {
            str = null;
        }
        while (str != null) {
            h t12 = jsonParser.t1();
            SettableBeanProperty d10 = oVar.d(str);
            if (d10 == null) {
                Enum enumR = (Enum) this.f9813i.a(str, deserializationContext);
                if (enumR != null) {
                    try {
                        if (t12 != h.VALUE_NULL) {
                            c cVar = this.f9815k;
                            if (cVar == null) {
                                obj = this.f9814j.d(jsonParser, deserializationContext);
                            } else {
                                obj = this.f9814j.f(jsonParser, deserializationContext, cVar);
                            }
                        } else if (!this.f9931g) {
                            obj = this.f9929e.b(deserializationContext);
                        }
                        e10.c(enumR, obj);
                    } catch (Exception e11) {
                        F(e11, this.f9928d.p(), str);
                        return null;
                    }
                } else if (!deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL)) {
                    return (EnumMap) deserializationContext.W(this.f9812h, str, "value not one of declared Enum instance names for %s", this.f9928d.o());
                } else {
                    jsonParser.t1();
                    jsonParser.C1();
                }
            } else if (e10.a(d10, d10.h(jsonParser, deserializationContext))) {
                jsonParser.t1();
                try {
                    return e(jsonParser, deserializationContext, (EnumMap) oVar.a(deserializationContext, e10));
                } catch (Exception e12) {
                    return (EnumMap) F(e12, this.f9928d.p(), str);
                }
            }
            str = jsonParser.r1();
        }
        try {
            return (EnumMap) oVar.a(deserializationContext, e10);
        } catch (Exception e13) {
            F(e13, this.f9928d.p(), str);
            return null;
        }
    }

    public f<?> a(DeserializationContext deserializationContext, com.fasterxml.jackson.databind.c cVar) throws JsonMappingException {
        f fVar;
        i iVar = this.f9813i;
        if (iVar == null) {
            iVar = deserializationContext.u(this.f9928d.o(), cVar);
        }
        f fVar2 = this.f9814j;
        JavaType k10 = this.f9928d.k();
        if (fVar2 == null) {
            fVar = deserializationContext.s(k10, cVar);
        } else {
            fVar = deserializationContext.O(fVar2, cVar, k10);
        }
        c cVar2 = this.f9815k;
        if (cVar2 != null) {
            cVar2 = cVar2.g(cVar);
        }
        return J(iVar, fVar, cVar2, q(deserializationContext, cVar, fVar));
    }

    public void c(DeserializationContext deserializationContext) throws JsonMappingException {
        ValueInstantiator valueInstantiator = this.f9816l;
        if (valueInstantiator == null) {
            return;
        }
        if (valueInstantiator.i()) {
            JavaType y10 = this.f9816l.y(deserializationContext.d());
            if (y10 == null) {
                JavaType javaType = this.f9928d;
                deserializationContext.i(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", new Object[]{javaType, this.f9816l.getClass().getName()}));
            }
            this.f9817m = t(deserializationContext, y10, (com.fasterxml.jackson.databind.c) null);
        } else if (this.f9816l.g()) {
            JavaType v10 = this.f9816l.v(deserializationContext.d());
            if (v10 == null) {
                JavaType javaType2 = this.f9928d;
                deserializationContext.i(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", new Object[]{javaType2, this.f9816l.getClass().getName()}));
            }
            this.f9817m = t(deserializationContext, v10, (com.fasterxml.jackson.databind.c) null);
        } else if (this.f9816l.e()) {
            this.f9818n = o.c(deserializationContext, this.f9816l, this.f9816l.z(deserializationContext.d()), deserializationContext.a0(com.fasterxml.jackson.databind.j.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, c cVar) throws IOException {
        return cVar.e(jsonParser, deserializationContext);
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        return G(deserializationContext);
    }

    public boolean n() {
        return this.f9814j == null && this.f9813i == null && this.f9815k == null;
    }

    protected EnumMapDeserializer(EnumMapDeserializer enumMapDeserializer, i iVar, f<?> fVar, c cVar, com.fasterxml.jackson.databind.deser.i iVar2) {
        super((e<?>) enumMapDeserializer, iVar2, enumMapDeserializer.f9930f);
        this.f9812h = enumMapDeserializer.f9812h;
        this.f9813i = iVar;
        this.f9814j = fVar;
        this.f9815k = cVar;
        this.f9816l = enumMapDeserializer.f9816l;
        this.f9817m = enumMapDeserializer.f9817m;
        this.f9818n = enumMapDeserializer.f9818n;
    }
}
