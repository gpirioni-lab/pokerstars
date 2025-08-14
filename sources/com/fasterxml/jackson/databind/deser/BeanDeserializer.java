package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.BeanAsArrayDeserializer;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class BeanDeserializer extends BeanDeserializerBase {
    private static final long serialVersionUID = 1;

    /* renamed from: x  reason: collision with root package name */
    protected transient Exception f9583x;

    /* renamed from: y  reason: collision with root package name */
    private volatile transient m f9584y;

    static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f9585a;

        /* JADX WARNING: Can't wrap try/catch for region: R(20:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|(3:19|20|22)) */
        /* JADX WARNING: Can't wrap try/catch for region: R(22:0|1|2|3|4|5|6|7|8|9|10|11|12|13|14|15|16|17|18|19|20|22) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x003e */
        /* JADX WARNING: Missing exception handler attribute for start block: B:13:0x0049 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:15:0x0054 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x0060 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x006c */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.fasterxml.jackson.core.h[] r0 = com.fasterxml.jackson.core.h.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                f9585a = r0
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_STRING     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_INT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NUMBER_FLOAT     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_EMBEDDED_OBJECT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_TRUE     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0049 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_FALSE     // Catch:{ NoSuchFieldError -> 0x0049 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0049 }
                r2 = 6
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0049 }
            L_0x0049:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0054 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.VALUE_NULL     // Catch:{ NoSuchFieldError -> 0x0054 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0054 }
                r2 = 7
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0054 }
            L_0x0054:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0060 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.START_ARRAY     // Catch:{ NoSuchFieldError -> 0x0060 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0060 }
                r2 = 8
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0060 }
            L_0x0060:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x006c }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.FIELD_NAME     // Catch:{ NoSuchFieldError -> 0x006c }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x006c }
                r2 = 9
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x006c }
            L_0x006c:
                int[] r0 = f9585a     // Catch:{ NoSuchFieldError -> 0x0078 }
                com.fasterxml.jackson.core.h r1 = com.fasterxml.jackson.core.h.END_OBJECT     // Catch:{ NoSuchFieldError -> 0x0078 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0078 }
                r2 = 10
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0078 }
            L_0x0078:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializer.a.<clinit>():void");
        }
    }

    static class b extends r.a {

        /* renamed from: c  reason: collision with root package name */
        private final DeserializationContext f9586c;

        /* renamed from: d  reason: collision with root package name */
        private final SettableBeanProperty f9587d;

        /* renamed from: e  reason: collision with root package name */
        private Object f9588e;

        b(DeserializationContext deserializationContext, k kVar, JavaType javaType, PropertyValueBuffer propertyValueBuffer, SettableBeanProperty settableBeanProperty) {
            super(kVar, javaType);
            this.f9586c = deserializationContext;
            this.f9587d = settableBeanProperty;
        }

        public void c(Object obj, Object obj2) throws IOException {
            if (this.f9588e == null) {
                DeserializationContext deserializationContext = this.f9586c;
                SettableBeanProperty settableBeanProperty = this.f9587d;
                deserializationContext.i0(settableBeanProperty, "Cannot resolve ObjectId forward reference using property '%s' (of type %s): Bean not yet resolved", settableBeanProperty.getName(), this.f9587d.n().getName());
            }
            this.f9587d.y(this.f9588e, obj2);
        }

        public void e(Object obj) {
            this.f9588e = obj;
        }
    }

    public BeanDeserializer(BeanDeserializerBuilder beanDeserializerBuilder, com.fasterxml.jackson.databind.b bVar, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, HashSet<String> hashSet, boolean z10, boolean z11) {
        super(beanDeserializerBuilder, bVar, beanPropertyMap, map, hashSet, z10, z11);
    }

    private b l0(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, PropertyValueBuffer propertyValueBuffer, k kVar) throws JsonMappingException {
        b bVar = new b(deserializationContext, kVar, settableBeanProperty.getType(), propertyValueBuffer, settableBeanProperty);
        kVar.r().a(bVar);
        return bVar;
    }

    private final Object m0(JsonParser jsonParser, DeserializationContext deserializationContext, h hVar) throws IOException {
        Object s10 = this.f9592f.s(deserializationContext);
        jsonParser.z1(s10);
        if (jsonParser.m1(5)) {
            String V = jsonParser.V();
            do {
                jsonParser.t1();
                SettableBeanProperty d10 = this.f9598l.d(V);
                if (d10 != null) {
                    try {
                        d10.i(jsonParser, deserializationContext, s10);
                    } catch (Exception e10) {
                        b0(e10, s10, V, deserializationContext);
                    }
                } else {
                    V(jsonParser, deserializationContext, s10, V);
                }
                V = jsonParser.r1();
            } while (V != null);
        }
        return s10;
    }

    /* access modifiers changed from: protected */
    public BeanDeserializerBase D() {
        return new BeanAsArrayDeserializer(this, this.f9598l.f());
    }

    public Object J(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> y10;
        Object z02;
        l lVar = this.f9608v;
        if (lVar != null && lVar.e() && jsonParser.m1(5) && this.f9608v.d(jsonParser.V(), jsonParser)) {
            return K(jsonParser, deserializationContext);
        }
        if (!this.f9596j) {
            Object s10 = this.f9592f.s(deserializationContext);
            jsonParser.z1(s10);
            if (jsonParser.a() && (z02 = jsonParser.z0()) != null) {
                _handleTypedObjectId(jsonParser, deserializationContext, s10, z02);
            }
            if (this.f9599m != null) {
                W(deserializationContext, s10);
            }
            if (this.f9603q && (y10 = deserializationContext.y()) != null) {
                return k0(jsonParser, deserializationContext, s10, y10);
            }
            if (jsonParser.m1(5)) {
                String V = jsonParser.V();
                do {
                    jsonParser.t1();
                    SettableBeanProperty d10 = this.f9598l.d(V);
                    if (d10 != null) {
                        try {
                            d10.i(jsonParser, deserializationContext, s10);
                        } catch (Exception e10) {
                            b0(e10, s10, V, deserializationContext);
                        }
                    } else {
                        V(jsonParser, deserializationContext, s10, V);
                    }
                    V = jsonParser.r1();
                } while (V != null);
            }
            return s10;
        } else if (this.f9606t != null) {
            return i0(jsonParser, deserializationContext);
        } else {
            if (this.f9607u != null) {
                return g0(jsonParser, deserializationContext);
            }
            Object L = L(jsonParser, deserializationContext);
            if (this.f9599m != null) {
                W(deserializationContext, L);
            }
            return L;
        }
    }

    public BeanDeserializerBase Y(BeanPropertyMap beanPropertyMap) {
        return new BeanDeserializer((BeanDeserializerBase) this, beanPropertyMap);
    }

    /* access modifiers changed from: protected */
    public Exception _creatorReturnedNullException() {
        if (this.f9583x == null) {
            this.f9583x = new NullPointerException("JSON Creator returned null");
        }
        return this.f9583x;
    }

    /* access modifiers changed from: protected */
    public final Object _deserializeOther(JsonParser jsonParser, DeserializationContext deserializationContext, h hVar) throws IOException {
        if (hVar != null) {
            switch (a.f9585a[hVar.ordinal()]) {
                case 1:
                    return M(jsonParser, deserializationContext);
                case 2:
                    return I(jsonParser, deserializationContext);
                case 3:
                    return G(jsonParser, deserializationContext);
                case 4:
                    return H(jsonParser, deserializationContext);
                case 5:
                case 6:
                    return F(jsonParser, deserializationContext);
                case 7:
                    return d0(jsonParser, deserializationContext);
                case 8:
                    return E(jsonParser, deserializationContext);
                case 9:
                case 10:
                    if (this.f9597k) {
                        return m0(jsonParser, deserializationContext, hVar);
                    }
                    if (this.f9608v != null) {
                        return N(jsonParser, deserializationContext);
                    }
                    return J(jsonParser, deserializationContext);
            }
        }
        return deserializationContext.P(m(), jsonParser);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        Object obj;
        Object obj2;
        o oVar = this.f9595i;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, this.f9608v);
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        h W = jsonParser.W();
        ArrayList<b> arrayList = null;
        TokenBuffer tokenBuffer = null;
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            if (!e10.h(V)) {
                SettableBeanProperty d10 = oVar.d(V);
                if (d10 == null) {
                    SettableBeanProperty d11 = this.f9598l.d(V);
                    if (d11 != null) {
                        try {
                            e10.d(d11, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d11));
                        } catch (k e11) {
                            b l02 = l0(deserializationContext, d11, e10, e11);
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                            }
                            arrayList.add(l02);
                        }
                    } else {
                        Set<String> set = this.f9601o;
                        if (set == null || !set.contains(V)) {
                            SettableAnyProperty settableAnyProperty = this.f9600n;
                            if (settableAnyProperty != null) {
                                try {
                                    e10.b(settableAnyProperty, V, settableAnyProperty.a(jsonParser, deserializationContext));
                                } catch (Exception e12) {
                                    b0(e12, this.f9590d.p(), V, deserializationContext);
                                }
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
                } else if (cls != null && !d10.D(cls)) {
                    jsonParser.C1();
                } else if (e10.a(d10, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d10))) {
                    jsonParser.t1();
                    try {
                        obj2 = oVar.a(deserializationContext, e10);
                    } catch (Exception e13) {
                        obj2 = c0(e13, deserializationContext);
                    }
                    if (obj2 == null) {
                        return deserializationContext.K(m(), (Object) null, _creatorReturnedNullException());
                    }
                    jsonParser.z1(obj2);
                    if (obj2.getClass() != this.f9590d.p()) {
                        return T(jsonParser, deserializationContext, obj2, tokenBuffer);
                    }
                    if (tokenBuffer != null) {
                        obj2 = U(deserializationContext, obj2, tokenBuffer);
                    }
                    return e(jsonParser, deserializationContext, obj2);
                }
            }
            W = jsonParser.t1();
        }
        try {
            obj = oVar.a(deserializationContext, e10);
        } catch (Exception e14) {
            c0(e14, deserializationContext);
            obj = null;
        }
        if (arrayList != null) {
            for (b e15 : arrayList) {
                e15.e(obj);
            }
        }
        if (tokenBuffer == null) {
            return obj;
        }
        if (obj.getClass() != this.f9590d.p()) {
            return T((JsonParser) null, deserializationContext, obj, tokenBuffer);
        }
        return U(deserializationContext, obj, tokenBuffer);
    }

    /* access modifiers changed from: protected */
    public final Object _deserializeWithErrorWrapping(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws IOException {
        try {
            return settableBeanProperty.h(jsonParser, deserializationContext);
        } catch (Exception e10) {
            b0(e10, this.f9590d.p(), settableBeanProperty.getName(), deserializationContext);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public Object _missingToken(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        throw deserializationContext.q(m());
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.p1()) {
            return _deserializeOther(jsonParser, deserializationContext, jsonParser.W());
        }
        if (this.f9597k) {
            return m0(jsonParser, deserializationContext, jsonParser.t1());
        }
        jsonParser.t1();
        if (this.f9608v != null) {
            return N(jsonParser, deserializationContext);
        }
        return J(jsonParser, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public Object d0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        if (!jsonParser.y1()) {
            return deserializationContext.P(m(), jsonParser);
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.a1();
        JsonParser K1 = tokenBuffer.K1(jsonParser);
        K1.t1();
        if (this.f9597k) {
            obj = m0(K1, deserializationContext, h.END_OBJECT);
        } else {
            obj = J(K1, deserializationContext);
        }
        K1.close();
        return obj;
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        String str;
        Class<?> y10;
        jsonParser.z1(obj);
        if (this.f9599m != null) {
            W(deserializationContext, obj);
        }
        if (this.f9606t != null) {
            return j0(jsonParser, deserializationContext, obj);
        }
        if (this.f9607u != null) {
            return h0(jsonParser, deserializationContext, obj);
        }
        if (jsonParser.p1()) {
            str = jsonParser.r1();
            if (str == null) {
                return obj;
            }
        } else if (!jsonParser.m1(5)) {
            return obj;
        } else {
            str = jsonParser.V();
        }
        if (this.f9603q && (y10 = deserializationContext.y()) != null) {
            return k0(jsonParser, deserializationContext, obj, y10);
        }
        do {
            jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(str);
            if (d10 != null) {
                try {
                    d10.i(jsonParser, deserializationContext, obj);
                } catch (Exception e10) {
                    b0(e10, obj, str, deserializationContext);
                }
            } else {
                V(jsonParser, deserializationContext, obj, str);
            }
            str = jsonParser.r1();
        } while (str != null);
        return obj;
    }

    /* access modifiers changed from: protected */
    public Object e0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        ExternalTypeHandler f10 = this.f9607u.f();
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
                if (!f10.d(jsonParser, deserializationContext, V, (Object) null) && e10.a(d10, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d10))) {
                    h t12 = jsonParser.t1();
                    try {
                        Object a10 = oVar.a(deserializationContext, e10);
                        while (t12 == h.FIELD_NAME) {
                            jsonParser.t1();
                            tokenBuffer.O1(jsonParser);
                            t12 = jsonParser.t1();
                        }
                        if (a10.getClass() == this.f9590d.p()) {
                            return f10.c(jsonParser, deserializationContext, a10);
                        }
                        JavaType javaType = this.f9590d;
                        return deserializationContext.i(javaType, String.format("Cannot create polymorphic instances with external type ids (%s -> %s)", new Object[]{javaType, a10.getClass()}));
                    } catch (Exception e11) {
                        b0(e11, this.f9590d.p(), V, deserializationContext);
                    }
                }
            } else if (!e10.h(V)) {
                SettableBeanProperty d11 = this.f9598l.d(V);
                if (d11 != null) {
                    e10.d(d11, d11.h(jsonParser, deserializationContext));
                } else if (!f10.d(jsonParser, deserializationContext, V, (Object) null)) {
                    Set<String> set = this.f9601o;
                    if (set == null || !set.contains(V)) {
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
            return f10.b(jsonParser, deserializationContext, e10, oVar);
        } catch (Exception e12) {
            return c0(e12, deserializationContext);
        }
    }

    /* access modifiers changed from: protected */
    public Object f0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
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
                if (e10.a(d10, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d10))) {
                    h t12 = jsonParser.t1();
                    try {
                        obj = oVar.a(deserializationContext, e10);
                    } catch (Exception e11) {
                        obj = c0(e11, deserializationContext);
                    }
                    jsonParser.z1(obj);
                    while (t12 == h.FIELD_NAME) {
                        tokenBuffer.O1(jsonParser);
                        t12 = jsonParser.t1();
                    }
                    h hVar = h.END_OBJECT;
                    if (t12 != hVar) {
                        deserializationContext.p0(this, hVar, "Attempted to unwrap '%s' value", m().getName());
                    }
                    tokenBuffer.a1();
                    if (obj.getClass() == this.f9590d.p()) {
                        return this.f9606t.b(jsonParser, deserializationContext, obj, tokenBuffer);
                    }
                    deserializationContext.i0(d10, "Cannot create polymorphic instances with unwrapped values", new Object[0]);
                    return null;
                }
            } else if (!e10.h(V)) {
                SettableBeanProperty d11 = this.f9598l.d(V);
                if (d11 != null) {
                    e10.d(d11, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d11));
                } else {
                    Set<String> set = this.f9601o;
                    if (set != null && set.contains(V)) {
                        S(jsonParser, deserializationContext, m(), V);
                    } else if (this.f9600n == null) {
                        tokenBuffer.d1(V);
                        tokenBuffer.O1(jsonParser);
                    } else {
                        TokenBuffer I1 = TokenBuffer.I1(jsonParser);
                        tokenBuffer.d1(V);
                        tokenBuffer.H1(I1);
                        try {
                            SettableAnyProperty settableAnyProperty = this.f9600n;
                            e10.b(settableAnyProperty, V, settableAnyProperty.a(I1.M1(), deserializationContext));
                        } catch (Exception e12) {
                            b0(e12, this.f9590d.p(), V, deserializationContext);
                        }
                    }
                }
            }
            W = jsonParser.t1();
        }
        try {
            return this.f9606t.b(jsonParser, deserializationContext, oVar.a(deserializationContext, e10), tokenBuffer);
        } catch (Exception e13) {
            c0(e13, deserializationContext);
            return null;
        }
    }

    /* access modifiers changed from: protected */
    public Object g0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9595i != null) {
            return e0(jsonParser, deserializationContext);
        }
        f<Object> fVar = this.f9593g;
        if (fVar != null) {
            return this.f9592f.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        return h0(jsonParser, deserializationContext, this.f9592f.s(deserializationContext));
    }

    /* access modifiers changed from: protected */
    public Object h0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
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
                        d10.i(jsonParser, deserializationContext, obj);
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
    public Object i0(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        f<Object> fVar = this.f9593g;
        if (fVar != null) {
            return this.f9592f.t(deserializationContext, fVar.d(jsonParser, deserializationContext));
        }
        if (this.f9595i != null) {
            return f0(jsonParser, deserializationContext);
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.y1();
        Object s10 = this.f9592f.s(deserializationContext);
        jsonParser.z1(s10);
        if (this.f9599m != null) {
            W(deserializationContext, s10);
        }
        String str = null;
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        if (jsonParser.m1(5)) {
            str = jsonParser.V();
        }
        while (str != null) {
            jsonParser.t1();
            SettableBeanProperty d10 = this.f9598l.d(str);
            if (d10 == null) {
                Set<String> set = this.f9601o;
                if (set != null && set.contains(str)) {
                    S(jsonParser, deserializationContext, s10, str);
                } else if (this.f9600n == null) {
                    tokenBuffer.d1(str);
                    tokenBuffer.O1(jsonParser);
                } else {
                    TokenBuffer I1 = TokenBuffer.I1(jsonParser);
                    tokenBuffer.d1(str);
                    tokenBuffer.H1(I1);
                    try {
                        this.f9600n.b(I1.M1(), deserializationContext, s10, str);
                    } catch (Exception e10) {
                        b0(e10, s10, str, deserializationContext);
                    }
                }
            } else if (cls == null || d10.D(cls)) {
                try {
                    d10.i(jsonParser, deserializationContext, s10);
                } catch (Exception e11) {
                    b0(e11, s10, str, deserializationContext);
                }
            } else {
                jsonParser.C1();
            }
            str = jsonParser.r1();
        }
        tokenBuffer.a1();
        this.f9606t.b(jsonParser, deserializationContext, s10, tokenBuffer);
        return s10;
    }

    /* access modifiers changed from: protected */
    public Object j0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Class<?> cls;
        h W = jsonParser.W();
        if (W == h.START_OBJECT) {
            W = jsonParser.t1();
        }
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        tokenBuffer.y1();
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            SettableBeanProperty d10 = this.f9598l.d(V);
            jsonParser.t1();
            if (d10 == null) {
                Set<String> set = this.f9601o;
                if (set != null && set.contains(V)) {
                    S(jsonParser, deserializationContext, obj, V);
                } else if (this.f9600n == null) {
                    tokenBuffer.d1(V);
                    tokenBuffer.O1(jsonParser);
                } else {
                    TokenBuffer I1 = TokenBuffer.I1(jsonParser);
                    tokenBuffer.d1(V);
                    tokenBuffer.H1(I1);
                    try {
                        this.f9600n.b(I1.M1(), deserializationContext, obj, V);
                    } catch (Exception e10) {
                        b0(e10, obj, V, deserializationContext);
                    }
                }
            } else if (cls == null || d10.D(cls)) {
                try {
                    d10.i(jsonParser, deserializationContext, obj);
                } catch (Exception e11) {
                    b0(e11, obj, V, deserializationContext);
                }
            } else {
                jsonParser.C1();
            }
            W = jsonParser.t1();
        }
        tokenBuffer.a1();
        this.f9606t.b(jsonParser, deserializationContext, obj, tokenBuffer);
        return obj;
    }

    /* access modifiers changed from: protected */
    public final Object k0(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Class<?> cls) throws IOException {
        if (jsonParser.m1(5)) {
            String V = jsonParser.V();
            do {
                jsonParser.t1();
                SettableBeanProperty d10 = this.f9598l.d(V);
                if (d10 == null) {
                    V(jsonParser, deserializationContext, obj, V);
                } else if (!d10.D(cls)) {
                    jsonParser.C1();
                } else {
                    try {
                        d10.i(jsonParser, deserializationContext, obj);
                    } catch (Exception e10) {
                        b0(e10, obj, V, deserializationContext);
                    }
                }
                V = jsonParser.r1();
            } while (V != null);
        }
        return obj;
    }

    /* renamed from: n0 */
    public BeanDeserializer Z(Set<String> set) {
        return new BeanDeserializer((BeanDeserializerBase) this, set);
    }

    /* renamed from: o0 */
    public BeanDeserializer a0(l lVar) {
        return new BeanDeserializer((BeanDeserializerBase) this, lVar);
    }

    public f<Object> p(m mVar) {
        if (getClass() != BeanDeserializer.class || this.f9584y == mVar) {
            return this;
        }
        this.f9584y = mVar;
        try {
            return new BeanDeserializer((BeanDeserializerBase) this, mVar);
        } finally {
            this.f9584y = null;
        }
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase) {
        super(beanDeserializerBase, beanDeserializerBase.f9602p);
    }

    protected BeanDeserializer(BeanDeserializerBase beanDeserializerBase, m mVar) {
        super(beanDeserializerBase, mVar);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, l lVar) {
        super(beanDeserializerBase, lVar);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, Set<String> set) {
        super(beanDeserializerBase, set);
    }

    public BeanDeserializer(BeanDeserializerBase beanDeserializerBase, BeanPropertyMap beanPropertyMap) {
        super(beanDeserializerBase, beanPropertyMap);
    }
}
