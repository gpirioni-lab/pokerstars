package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.d0;
import com.fasterxml.jackson.annotation.g0;
import com.fasterxml.jackson.annotation.h0;
import com.fasterxml.jackson.annotation.x;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap;
import com.fasterxml.jackson.databind.deser.impl.ExternalTypeHandler;
import com.fasterxml.jackson.databind.deser.impl.g;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.deser.impl.p;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.deser.impl.s;
import com.fasterxml.jackson.databind.deser.impl.t;
import com.fasterxml.jackson.databind.deser.impl.u;
import com.fasterxml.jackson.databind.deser.impl.v;
import com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.h;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.type.a;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.TokenBuffer;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public abstract class BeanDeserializerBase extends StdDeserializer<Object> implements b, j {
    private static final long serialVersionUID = 1;

    /* renamed from: w  reason: collision with root package name */
    protected static final n f9589w = new n("#temporary-name");

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9590d;

    /* renamed from: e  reason: collision with root package name */
    protected final JsonFormat.c f9591e;

    /* renamed from: f  reason: collision with root package name */
    protected final ValueInstantiator f9592f;

    /* renamed from: g  reason: collision with root package name */
    protected f<Object> f9593g;

    /* renamed from: h  reason: collision with root package name */
    protected f<Object> f9594h;

    /* renamed from: i  reason: collision with root package name */
    protected o f9595i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f9596j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f9597k;

    /* renamed from: l  reason: collision with root package name */
    protected final BeanPropertyMap f9598l;

    /* renamed from: m  reason: collision with root package name */
    protected final v[] f9599m;

    /* renamed from: n  reason: collision with root package name */
    protected SettableAnyProperty f9600n;

    /* renamed from: o  reason: collision with root package name */
    protected final Set<String> f9601o;

    /* renamed from: p  reason: collision with root package name */
    protected final boolean f9602p;

    /* renamed from: q  reason: collision with root package name */
    protected final boolean f9603q;

    /* renamed from: r  reason: collision with root package name */
    protected final Map<String, SettableBeanProperty> f9604r;

    /* renamed from: s  reason: collision with root package name */
    protected transient HashMap<a, f<Object>> f9605s;

    /* renamed from: t  reason: collision with root package name */
    protected u f9606t;

    /* renamed from: u  reason: collision with root package name */
    protected ExternalTypeHandler f9607u;

    /* renamed from: v  reason: collision with root package name */
    protected final l f9608v;

    protected BeanDeserializerBase(BeanDeserializerBuilder beanDeserializerBuilder, b bVar, BeanPropertyMap beanPropertyMap, Map<String, SettableBeanProperty> map, Set<String> set, boolean z10, boolean z11) {
        super(bVar.z());
        this.f9590d = bVar.z();
        ValueInstantiator o10 = beanDeserializerBuilder.o();
        this.f9592f = o10;
        this.f9598l = beanPropertyMap;
        this.f9604r = map;
        this.f9601o = set;
        this.f9602p = z10;
        this.f9600n = beanDeserializerBuilder.k();
        List<v> m10 = beanDeserializerBuilder.m();
        JsonFormat.c cVar = null;
        v[] vVarArr = (m10 == null || m10.isEmpty()) ? null : (v[]) m10.toArray(new v[m10.size()]);
        this.f9599m = vVarArr;
        l n10 = beanDeserializerBuilder.n();
        this.f9608v = n10;
        boolean z12 = false;
        this.f9596j = this.f9606t != null || o10.i() || o10.g() || o10.e() || !o10.h();
        JsonFormat.Value g10 = bVar.g((JsonFormat.Value) null);
        this.f9591e = g10 != null ? g10.f() : cVar;
        this.f9603q = z11;
        if (!this.f9596j && vVarArr == null && !z11 && n10 == null) {
            z12 = true;
        }
        this.f9597k = z12;
    }

    private Throwable X(Throwable th2, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ClassUtil.a0(th2);
        if (deserializationContext == null || deserializationContext.Z(d.WRAP_EXCEPTIONS)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (th2 instanceof IOException) {
            if (!z10 || !(th2 instanceof com.fasterxml.jackson.core.f)) {
                throw ((IOException) th2);
            }
        } else if (!z10) {
            ClassUtil.c0(th2);
        }
        return th2;
    }

    private final f<Object> _delegateDeserializer() {
        f<Object> fVar = this.f9593g;
        if (fVar == null) {
            return this.f9594h;
        }
        return fVar;
    }

    private f<Object> _findDelegateDeserializer(DeserializationContext deserializationContext, JavaType javaType, h hVar) throws JsonMappingException {
        f fVar;
        c.b bVar = new c.b(f9589w, javaType, (n) null, hVar, m.f10172i);
        com.fasterxml.jackson.databind.jsontype.c cVar = (com.fasterxml.jackson.databind.jsontype.c) javaType.s();
        if (cVar == null) {
            cVar = deserializationContext.d().U(javaType);
        }
        f fVar2 = (f) javaType.t();
        if (fVar2 == null) {
            fVar = t(deserializationContext, javaType, bVar);
        } else {
            fVar = deserializationContext.O(fVar2, bVar, javaType);
        }
        if (cVar != null) {
            return new t(cVar.g(bVar), fVar);
        }
        return fVar;
    }

    /* access modifiers changed from: protected */
    public abstract BeanDeserializerBase D();

    public Object E(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        f<Object> fVar = this.f9594h;
        if (fVar != null || (fVar = this.f9593g) != null) {
            Object r10 = this.f9592f.r(deserializationContext, fVar.d(jsonParser, deserializationContext));
            if (this.f9599m != null) {
                W(deserializationContext, r10);
            }
            return r10;
        } else if (deserializationContext.Z(d.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            com.fasterxml.jackson.core.h t12 = jsonParser.t1();
            com.fasterxml.jackson.core.h hVar = com.fasterxml.jackson.core.h.END_ARRAY;
            if (t12 == hVar && deserializationContext.Z(d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)) {
                return null;
            }
            Object d10 = d(jsonParser, deserializationContext);
            if (jsonParser.t1() != hVar) {
                y(jsonParser, deserializationContext);
            }
            return d10;
        } else if (!deserializationContext.Z(d.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT)) {
            return deserializationContext.P(m(), jsonParser);
        } else {
            if (jsonParser.t1() == com.fasterxml.jackson.core.h.END_ARRAY) {
                return null;
            }
            return deserializationContext.Q(m(), com.fasterxml.jackson.core.h.START_ARRAY, jsonParser, (String) null, new Object[0]);
        }
    }

    public Object F(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        f<Object> _delegateDeserializer = _delegateDeserializer();
        if (_delegateDeserializer == null || this.f9592f.a()) {
            if (jsonParser.W() == com.fasterxml.jackson.core.h.VALUE_TRUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            return this.f9592f.k(deserializationContext, z10);
        }
        Object t10 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
        if (this.f9599m != null) {
            W(deserializationContext, t10);
        }
        return t10;
    }

    public Object G(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        JsonParser.b h02 = jsonParser.h0();
        if (h02 == JsonParser.b.DOUBLE || h02 == JsonParser.b.FLOAT) {
            f<Object> _delegateDeserializer = _delegateDeserializer();
            if (_delegateDeserializer == null || this.f9592f.b()) {
                return this.f9592f.l(deserializationContext, jsonParser.a0());
            }
            Object t10 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
            if (this.f9599m != null) {
                W(deserializationContext, t10);
            }
            return t10;
        }
        f<Object> _delegateDeserializer2 = _delegateDeserializer();
        if (_delegateDeserializer2 != null) {
            return this.f9592f.t(deserializationContext, _delegateDeserializer2.d(jsonParser, deserializationContext));
        }
        return deserializationContext.L(m(), R(), jsonParser, "no suitable creator method found to deserialize from Number value (%s)", jsonParser.q0());
    }

    public Object H(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9608v != null) {
            return K(jsonParser, deserializationContext);
        }
        f<Object> _delegateDeserializer = _delegateDeserializer();
        if (_delegateDeserializer == null || this.f9592f.f()) {
            Object b02 = jsonParser.b0();
            if (b02 == null || this.f9590d.L(b02.getClass())) {
                return b02;
            }
            return deserializationContext.U(this.f9590d, b02, jsonParser);
        }
        Object t10 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
        if (this.f9599m != null) {
            W(deserializationContext, t10);
        }
        return t10;
    }

    public Object I(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9608v != null) {
            return K(jsonParser, deserializationContext);
        }
        f<Object> _delegateDeserializer = _delegateDeserializer();
        JsonParser.b h02 = jsonParser.h0();
        if (h02 == JsonParser.b.INT) {
            if (_delegateDeserializer == null || this.f9592f.c()) {
                return this.f9592f.m(deserializationContext, jsonParser.f0());
            }
            Object t10 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
            if (this.f9599m != null) {
                W(deserializationContext, t10);
            }
            return t10;
        } else if (h02 == JsonParser.b.LONG) {
            if (_delegateDeserializer == null || this.f9592f.c()) {
                return this.f9592f.n(deserializationContext, jsonParser.g0());
            }
            Object t11 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
            if (this.f9599m != null) {
                W(deserializationContext, t11);
            }
            return t11;
        } else if (_delegateDeserializer != null) {
            Object t12 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
            if (this.f9599m != null) {
                W(deserializationContext, t12);
            }
            return t12;
        } else {
            return deserializationContext.L(m(), R(), jsonParser, "no suitable creator method found to deserialize from Number value (%s)", jsonParser.q0());
        }
    }

    public abstract Object J(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    /* access modifiers changed from: protected */
    public Object K(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object f10 = this.f9608v.f(jsonParser, deserializationContext);
        l lVar = this.f9608v;
        r w10 = deserializationContext.w(f10, lVar.f9757c, lVar.f9758d);
        Object f11 = w10.f();
        if (f11 != null) {
            return f11;
        }
        throw new k(jsonParser, "Could not resolve Object Id [" + f10 + "] (for " + this.f9590d + ").", jsonParser.L(), w10);
    }

    /* access modifiers changed from: protected */
    public Object L(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        f<Object> _delegateDeserializer = _delegateDeserializer();
        if (_delegateDeserializer != null) {
            return this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
        }
        if (this.f9595i != null) {
            return _deserializeUsingPropertyBased(jsonParser, deserializationContext);
        }
        Class<?> p10 = this.f9590d.p();
        if (ClassUtil.M(p10)) {
            return deserializationContext.L(p10, (ValueInstantiator) null, jsonParser, "can only instantiate non-static inner class by using default, no-argument constructor", new Object[0]);
        }
        return deserializationContext.L(p10, R(), jsonParser, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
    }

    public Object M(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (this.f9608v != null) {
            return K(jsonParser, deserializationContext);
        }
        f<Object> _delegateDeserializer = _delegateDeserializer();
        if (_delegateDeserializer == null || this.f9592f.f()) {
            return this.f9592f.q(deserializationContext, jsonParser.X0());
        }
        Object t10 = this.f9592f.t(deserializationContext, _delegateDeserializer.d(jsonParser, deserializationContext));
        if (this.f9599m != null) {
            W(deserializationContext, t10);
        }
        return t10;
    }

    /* access modifiers changed from: protected */
    public Object N(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return J(jsonParser, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public f<Object> O(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        Object i10;
        AnnotationIntrospector z10 = deserializationContext.z();
        if (z10 == null || (i10 = z10.i(settableBeanProperty.a())) == null) {
            return null;
        }
        com.fasterxml.jackson.databind.util.h<Object, Object> c10 = deserializationContext.c(settableBeanProperty.a(), i10);
        JavaType a10 = c10.a(deserializationContext.e());
        return new StdDelegatingDeserializer(c10, a10, deserializationContext.v(a10));
    }

    public SettableBeanProperty P(n nVar) {
        return Q(nVar.c());
    }

    public SettableBeanProperty Q(String str) {
        SettableBeanProperty settableBeanProperty;
        o oVar;
        BeanPropertyMap beanPropertyMap = this.f9598l;
        if (beanPropertyMap == null) {
            settableBeanProperty = null;
        } else {
            settableBeanProperty = beanPropertyMap.d(str);
        }
        if (settableBeanProperty != null || (oVar = this.f9595i) == null) {
            return settableBeanProperty;
        }
        return oVar.d(str);
    }

    public ValueInstantiator R() {
        return this.f9592f;
    }

    /* access modifiers changed from: protected */
    public void S(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        if (!deserializationContext.Z(d.FAIL_ON_IGNORED_PROPERTIES)) {
            jsonParser.C1();
            return;
        }
        throw s6.a.t(jsonParser, obj, str, j());
    }

    /* access modifiers changed from: protected */
    public Object T(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        f<Object> _findSubclassDeserializer = _findSubclassDeserializer(deserializationContext, obj, tokenBuffer);
        if (_findSubclassDeserializer != null) {
            if (tokenBuffer != null) {
                tokenBuffer.a1();
                JsonParser J1 = tokenBuffer.J1();
                J1.t1();
                obj = _findSubclassDeserializer.e(J1, deserializationContext, obj);
            }
            if (jsonParser != null) {
                return _findSubclassDeserializer.e(jsonParser, deserializationContext, obj);
            }
            return obj;
        }
        if (tokenBuffer != null) {
            obj = U(deserializationContext, obj, tokenBuffer);
        }
        if (jsonParser != null) {
            return e(jsonParser, deserializationContext, obj);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public Object U(DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        tokenBuffer.a1();
        JsonParser J1 = tokenBuffer.J1();
        while (J1.t1() != com.fasterxml.jackson.core.h.END_OBJECT) {
            String V = J1.V();
            J1.t1();
            z(J1, deserializationContext, obj, V);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public void V(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        Set<String> set = this.f9601o;
        if (set == null || !set.contains(str)) {
            SettableAnyProperty settableAnyProperty = this.f9600n;
            if (settableAnyProperty != null) {
                try {
                    settableAnyProperty.b(jsonParser, deserializationContext, obj, str);
                } catch (Exception e10) {
                    b0(e10, obj, str, deserializationContext);
                }
            } else {
                z(jsonParser, deserializationContext, obj, str);
            }
        } else {
            S(jsonParser, deserializationContext, obj, str);
        }
    }

    /* access modifiers changed from: protected */
    public void W(DeserializationContext deserializationContext, Object obj) throws IOException {
        for (v f10 : this.f9599m) {
            f10.f(deserializationContext, obj);
        }
    }

    public BeanDeserializerBase Y(BeanPropertyMap beanPropertyMap) {
        throw new UnsupportedOperationException("Class " + getClass().getName() + " does not override `withBeanProperties()`, needs to");
    }

    public abstract BeanDeserializerBase Z(Set<String> set);

    /* access modifiers changed from: protected */
    public Object _convertObjectId(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, f<Object> fVar) throws IOException {
        TokenBuffer tokenBuffer = new TokenBuffer(jsonParser, deserializationContext);
        if (obj instanceof String) {
            tokenBuffer.B1((String) obj);
        } else if (obj instanceof Long) {
            tokenBuffer.i1(((Long) obj).longValue());
        } else if (obj instanceof Integer) {
            tokenBuffer.h1(((Integer) obj).intValue());
        } else {
            tokenBuffer.writeObject(obj);
        }
        JsonParser J1 = tokenBuffer.J1();
        J1.t1();
        return fVar.d(J1, deserializationContext);
    }

    /* access modifiers changed from: protected */
    public abstract Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException;

    /* access modifiers changed from: protected */
    public com.fasterxml.jackson.databind.util.m _findPropertyUnwrapper(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        com.fasterxml.jackson.databind.util.m W;
        com.fasterxml.jackson.databind.introspect.d a10 = settableBeanProperty.a();
        if (a10 == null || (W = deserializationContext.z().W(a10)) == null) {
            return null;
        }
        if (settableBeanProperty instanceof CreatorProperty) {
            deserializationContext.i(x(), String.format("Cannot define Creator property \"%s\" as `@JsonUnwrapped`: combination not yet supported", new Object[]{settableBeanProperty.getName()}));
        }
        return W;
    }

    /* access modifiers changed from: protected */
    public f<Object> _findSubclassDeserializer(DeserializationContext deserializationContext, Object obj, TokenBuffer tokenBuffer) throws IOException {
        f<Object> fVar;
        synchronized (this) {
            HashMap<a, f<Object>> hashMap = this.f9605s;
            if (hashMap == null) {
                fVar = null;
            } else {
                fVar = hashMap.get(new a(obj.getClass()));
            }
        }
        if (fVar != null) {
            return fVar;
        }
        f<Object> x10 = deserializationContext.x(deserializationContext.o(obj.getClass()));
        if (x10 != null) {
            synchronized (this) {
                if (this.f9605s == null) {
                    this.f9605s = new HashMap<>();
                }
                this.f9605s.put(new a(obj.getClass()), x10);
            }
        }
        return x10;
    }

    /* access modifiers changed from: protected */
    public Object _handleTypedObjectId(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, Object obj2) throws IOException {
        f<Object> b10 = this.f9608v.b();
        if (b10.m() != obj2.getClass()) {
            obj2 = _convertObjectId(jsonParser, deserializationContext, obj2, b10);
        }
        l lVar = this.f9608v;
        deserializationContext.w(obj2, lVar.f9757c, lVar.f9758d).b(obj);
        SettableBeanProperty settableBeanProperty = this.f9608v.f9760f;
        if (settableBeanProperty != null) {
            return settableBeanProperty.z(obj, obj2);
        }
        return obj;
    }

    /* access modifiers changed from: protected */
    public void _replaceProperty(BeanPropertyMap beanPropertyMap, SettableBeanProperty[] settableBeanPropertyArr, SettableBeanProperty settableBeanProperty, SettableBeanProperty settableBeanProperty2) {
        beanPropertyMap.n(settableBeanProperty, settableBeanProperty2);
        if (settableBeanPropertyArr != null) {
            int length = settableBeanPropertyArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (settableBeanPropertyArr[i10] == settableBeanProperty) {
                    settableBeanPropertyArr[i10] = settableBeanProperty2;
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    /* JADX WARNING: Code restructure failed: missing block: B:4:0x0014, code lost:
        r0 = r11.getType().p();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.deser.SettableBeanProperty _resolveInnerClassValuedProperty(com.fasterxml.jackson.databind.DeserializationContext r10, com.fasterxml.jackson.databind.deser.SettableBeanProperty r11) {
        /*
            r9 = this;
            com.fasterxml.jackson.databind.f r0 = r11.r()
            boolean r1 = r0 instanceof com.fasterxml.jackson.databind.deser.BeanDeserializerBase
            if (r1 == 0) goto L_0x005d
            com.fasterxml.jackson.databind.deser.BeanDeserializerBase r0 = (com.fasterxml.jackson.databind.deser.BeanDeserializerBase) r0
            com.fasterxml.jackson.databind.deser.ValueInstantiator r0 = r0.R()
            boolean r0 = r0.h()
            if (r0 != 0) goto L_0x005d
            com.fasterxml.jackson.databind.JavaType r0 = r11.getType()
            java.lang.Class r0 = r0.p()
            java.lang.Class r1 = com.fasterxml.jackson.databind.util.ClassUtil.C(r0)
            if (r1 == 0) goto L_0x005d
            com.fasterxml.jackson.databind.JavaType r2 = r9.f9590d
            java.lang.Class r2 = r2.p()
            if (r1 != r2) goto L_0x005d
            java.lang.reflect.Constructor[] r0 = r0.getConstructors()
            int r2 = r0.length
            r3 = 0
            r4 = 0
        L_0x0031:
            if (r4 >= r2) goto L_0x005d
            r5 = r0[r4]
            java.lang.Class[] r6 = r5.getParameterTypes()
            int r7 = r6.length
            r8 = 1
            if (r7 != r8) goto L_0x005a
            r6 = r6[r3]
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L_0x005a
            boolean r0 = r10.l()
            if (r0 == 0) goto L_0x0054
            com.fasterxml.jackson.databind.j r0 = com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS
            boolean r10 = r10.a0(r0)
            com.fasterxml.jackson.databind.util.ClassUtil.c(r5, r10)
        L_0x0054:
            com.fasterxml.jackson.databind.deser.impl.e r10 = new com.fasterxml.jackson.databind.deser.impl.e
            r10.<init>((com.fasterxml.jackson.databind.deser.SettableBeanProperty) r11, (java.lang.reflect.Constructor<?>) r5)
            return r10
        L_0x005a:
            int r4 = r4 + 1
            goto L_0x0031
        L_0x005d:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerBase._resolveInnerClassValuedProperty(com.fasterxml.jackson.databind.DeserializationContext, com.fasterxml.jackson.databind.deser.SettableBeanProperty):com.fasterxml.jackson.databind.deser.SettableBeanProperty");
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty _resolveManagedReferenceProperty(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        String p10 = settableBeanProperty.p();
        if (p10 == null) {
            return settableBeanProperty;
        }
        SettableBeanProperty g10 = settableBeanProperty.r().g(p10);
        if (g10 == null) {
            deserializationContext.i(this.f9590d, String.format("Cannot handle managed/back reference '%s': no back reference property found from type %s", new Object[]{p10, settableBeanProperty.getType()}));
        }
        JavaType javaType = this.f9590d;
        JavaType type = g10.getType();
        boolean C = settableBeanProperty.getType().C();
        if (!type.p().isAssignableFrom(javaType.p())) {
            deserializationContext.i(this.f9590d, String.format("Cannot handle managed/back reference '%s': back reference type (%s) not compatible with managed type (%s)", new Object[]{p10, type.p().getName(), javaType.p().getName()}));
        }
        return new com.fasterxml.jackson.databind.deser.impl.f(settableBeanProperty, p10, g10, C);
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty _resolveMergeAndNullSettings(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty, m mVar) throws JsonMappingException {
        m.a c10 = mVar.c();
        if (c10 != null) {
            f<Object> r10 = settableBeanProperty.r();
            Boolean o10 = r10.o(deserializationContext.d());
            if (o10 == null) {
                if (c10.f10182b) {
                    return settableBeanProperty;
                }
            } else if (!o10.booleanValue()) {
                if (!c10.f10182b) {
                    deserializationContext.f0(r10);
                }
                return settableBeanProperty;
            }
            com.fasterxml.jackson.databind.introspect.d dVar = c10.f10181a;
            dVar.i(deserializationContext.a0(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
            if (!(settableBeanProperty instanceof s)) {
                settableBeanProperty = g.J(settableBeanProperty, dVar);
            }
        }
        i w10 = w(deserializationContext, settableBeanProperty, mVar);
        if (w10 != null) {
            return settableBeanProperty.F(w10);
        }
        return settableBeanProperty;
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty _resolvedObjectIdProperty(DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws JsonMappingException {
        l lVar;
        com.fasterxml.jackson.databind.introspect.o q10 = settableBeanProperty.q();
        f<Object> r10 = settableBeanProperty.r();
        if (r10 == null) {
            lVar = null;
        } else {
            lVar = r10.l();
        }
        if (q10 == null && lVar == null) {
            return settableBeanProperty;
        }
        return new com.fasterxml.jackson.databind.deser.impl.m(settableBeanProperty, q10);
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        com.fasterxml.jackson.databind.introspect.d dVar;
        BeanDeserializerBase beanDeserializerBase;
        BeanPropertyMap beanPropertyMap;
        BeanPropertyMap o10;
        JsonIgnoreProperties.Value G;
        com.fasterxml.jackson.databind.introspect.o x10;
        SettableBeanProperty settableBeanProperty;
        p pVar;
        JavaType javaType;
        l lVar = this.f9608v;
        AnnotationIntrospector z10 = deserializationContext.z();
        JsonFormat.c cVar2 = null;
        if (StdDeserializer._neitherNull(cVar, z10)) {
            dVar = cVar.a();
        } else {
            dVar = null;
        }
        if (!(dVar == null || (x10 = z10.x(dVar)) == null)) {
            com.fasterxml.jackson.databind.introspect.o y10 = z10.y(dVar, x10);
            Class<? extends d0<?>> c10 = y10.c();
            h0 h10 = deserializationContext.h(dVar, y10);
            if (c10 == g0.class) {
                n d10 = y10.d();
                SettableBeanProperty P = P(d10);
                if (P == null) {
                    deserializationContext.i(this.f9590d, String.format("Invalid Object Id definition for %s: cannot find property with name '%s'", new Object[]{m().getName(), d10}));
                }
                javaType = P.getType();
                settableBeanProperty = P;
                pVar = new p(y10.f());
            } else {
                javaType = deserializationContext.e().n(deserializationContext.o(c10), d0.class)[0];
                settableBeanProperty = null;
                pVar = deserializationContext.g(dVar, y10);
            }
            JavaType javaType2 = javaType;
            lVar = l.a(javaType2, y10.d(), pVar, deserializationContext.x(javaType2), settableBeanProperty, h10);
        }
        if (lVar == null || lVar == this.f9608v) {
            beanDeserializerBase = this;
        } else {
            beanDeserializerBase = a0(lVar);
        }
        if (!(dVar == null || (G = z10.G(dVar)) == null)) {
            Set<String> c11 = G.c();
            if (!c11.isEmpty()) {
                Set<String> set = beanDeserializerBase.f9601o;
                if (set != null && !set.isEmpty()) {
                    HashSet hashSet = new HashSet(c11);
                    hashSet.addAll(set);
                    c11 = hashSet;
                }
                beanDeserializerBase = beanDeserializerBase.Z(c11);
            }
        }
        JsonFormat.Value v10 = v(deserializationContext, cVar, m());
        if (v10 != null) {
            if (v10.j()) {
                cVar2 = v10.f();
            }
            Boolean b10 = v10.b(JsonFormat.a.ACCEPT_CASE_INSENSITIVE_PROPERTIES);
            if (!(b10 == null || (o10 = beanPropertyMap.o(b10.booleanValue())) == (beanPropertyMap = this.f9598l))) {
                beanDeserializerBase = beanDeserializerBase.Y(o10);
            }
        }
        if (cVar2 == null) {
            cVar2 = this.f9591e;
        }
        if (cVar2 == JsonFormat.c.ARRAY) {
            return beanDeserializerBase.D();
        }
        return beanDeserializerBase;
    }

    public abstract BeanDeserializerBase a0(l lVar);

    public void b0(Throwable th2, Object obj, String str, DeserializationContext deserializationContext) throws IOException {
        throw JsonMappingException.p(X(th2, deserializationContext), obj, str);
    }

    public void c(DeserializationContext deserializationContext) throws JsonMappingException {
        SettableBeanProperty[] settableBeanPropertyArr;
        f<Object> r10;
        f<Object> p10;
        ExternalTypeHandler.Builder builder = null;
        boolean z10 = false;
        if (this.f9592f.e()) {
            settableBeanPropertyArr = this.f9592f.z(deserializationContext.d());
            if (this.f9601o != null) {
                int length = settableBeanPropertyArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (this.f9601o.contains(settableBeanPropertyArr[i10].getName())) {
                        settableBeanPropertyArr[i10].x();
                    }
                }
            }
        } else {
            settableBeanPropertyArr = null;
        }
        Iterator<SettableBeanProperty> it = this.f9598l.iterator();
        while (it.hasNext()) {
            SettableBeanProperty next = it.next();
            if (!next.t()) {
                f<Object> O = O(deserializationContext, next);
                if (O == null) {
                    O = deserializationContext.v(next.getType());
                }
                _replaceProperty(this.f9598l, settableBeanPropertyArr, next, next.H(O));
            }
        }
        Iterator<SettableBeanProperty> it2 = this.f9598l.iterator();
        u uVar = null;
        while (it2.hasNext()) {
            SettableBeanProperty next2 = it2.next();
            SettableBeanProperty _resolveManagedReferenceProperty = _resolveManagedReferenceProperty(deserializationContext, next2.H(deserializationContext.N(next2.r(), next2, next2.getType())));
            if (!(_resolveManagedReferenceProperty instanceof com.fasterxml.jackson.databind.deser.impl.f)) {
                _resolveManagedReferenceProperty = _resolvedObjectIdProperty(deserializationContext, _resolveManagedReferenceProperty);
            }
            com.fasterxml.jackson.databind.util.m _findPropertyUnwrapper = _findPropertyUnwrapper(deserializationContext, _resolveManagedReferenceProperty);
            if (_findPropertyUnwrapper == null || (p10 = r10.p(_findPropertyUnwrapper)) == (r10 = _resolveManagedReferenceProperty.r()) || p10 == null) {
                SettableBeanProperty _resolveInnerClassValuedProperty = _resolveInnerClassValuedProperty(deserializationContext, _resolveMergeAndNullSettings(deserializationContext, _resolveManagedReferenceProperty, _resolveManagedReferenceProperty.getMetadata()));
                if (_resolveInnerClassValuedProperty != next2) {
                    _replaceProperty(this.f9598l, settableBeanPropertyArr, next2, _resolveInnerClassValuedProperty);
                }
                if (_resolveInnerClassValuedProperty.u()) {
                    com.fasterxml.jackson.databind.jsontype.c s10 = _resolveInnerClassValuedProperty.s();
                    if (s10.k() == x.a.EXTERNAL_PROPERTY) {
                        if (builder == null) {
                            builder = ExternalTypeHandler.a(this.f9590d);
                        }
                        builder.a(_resolveInnerClassValuedProperty, s10);
                        this.f9598l.k(_resolveInnerClassValuedProperty);
                    }
                }
            } else {
                SettableBeanProperty H = _resolveManagedReferenceProperty.H(p10);
                if (uVar == null) {
                    uVar = new u();
                }
                uVar.a(H);
                this.f9598l.k(H);
            }
        }
        SettableAnyProperty settableAnyProperty = this.f9600n;
        if (settableAnyProperty != null && !settableAnyProperty.g()) {
            SettableAnyProperty settableAnyProperty2 = this.f9600n;
            this.f9600n = settableAnyProperty2.i(t(deserializationContext, settableAnyProperty2.f(), this.f9600n.e()));
        }
        if (this.f9592f.i()) {
            JavaType y10 = this.f9592f.y(deserializationContext.d());
            if (y10 == null) {
                JavaType javaType = this.f9590d;
                deserializationContext.i(javaType, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", new Object[]{javaType, this.f9592f.getClass().getName()}));
            }
            this.f9593g = _findDelegateDeserializer(deserializationContext, y10, this.f9592f.x());
        }
        if (this.f9592f.g()) {
            JavaType v10 = this.f9592f.v(deserializationContext.d());
            if (v10 == null) {
                JavaType javaType2 = this.f9590d;
                deserializationContext.i(javaType2, String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", new Object[]{javaType2, this.f9592f.getClass().getName()}));
            }
            this.f9594h = _findDelegateDeserializer(deserializationContext, v10, this.f9592f.u());
        }
        if (settableBeanPropertyArr != null) {
            this.f9595i = o.b(deserializationContext, this.f9592f, settableBeanPropertyArr, this.f9598l);
        }
        if (builder != null) {
            this.f9607u = builder.b(this.f9598l);
            this.f9596j = true;
        }
        this.f9606t = uVar;
        if (uVar != null) {
            this.f9596j = true;
        }
        if (this.f9597k && !this.f9596j) {
            z10 = true;
        }
        this.f9597k = z10;
    }

    /* access modifiers changed from: protected */
    public Object c0(Throwable th2, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        while ((th2 instanceof InvocationTargetException) && th2.getCause() != null) {
            th2 = th2.getCause();
        }
        ClassUtil.a0(th2);
        if (!(th2 instanceof IOException)) {
            if (deserializationContext == null || deserializationContext.Z(d.WRAP_EXCEPTIONS)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                ClassUtil.c0(th2);
            }
            return deserializationContext.K(this.f9590d.p(), (Object) null, th2);
        }
        throw ((IOException) th2);
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        Object z02;
        if (this.f9608v != null) {
            if (jsonParser.a() && (z02 = jsonParser.z0()) != null) {
                return _handleTypedObjectId(jsonParser, deserializationContext, cVar.e(jsonParser, deserializationContext), z02);
            }
            com.fasterxml.jackson.core.h W = jsonParser.W();
            if (W != null) {
                if (W.isScalarValue()) {
                    return K(jsonParser, deserializationContext);
                }
                if (W == com.fasterxml.jackson.core.h.START_OBJECT) {
                    W = jsonParser.t1();
                }
                if (W == com.fasterxml.jackson.core.h.FIELD_NAME && this.f9608v.e() && this.f9608v.d(jsonParser.V(), jsonParser)) {
                    return K(jsonParser, deserializationContext);
                }
            }
        }
        return cVar.e(jsonParser, deserializationContext);
    }

    public SettableBeanProperty g(String str) {
        Map<String, SettableBeanProperty> map = this.f9604r;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public com.fasterxml.jackson.databind.util.a h() {
        return com.fasterxml.jackson.databind.util.a.DYNAMIC;
    }

    public Object i(DeserializationContext deserializationContext) throws JsonMappingException {
        try {
            return this.f9592f.s(deserializationContext);
        } catch (IOException e10) {
            return ClassUtil.Z(deserializationContext, e10);
        }
    }

    public Collection<Object> j() {
        ArrayList arrayList = new ArrayList();
        Iterator<SettableBeanProperty> it = this.f9598l.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getName());
        }
        return arrayList;
    }

    public l l() {
        return this.f9608v;
    }

    public Class<?> m() {
        return this.f9590d.p();
    }

    public boolean n() {
        return true;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.TRUE;
    }

    public abstract f<Object> p(com.fasterxml.jackson.databind.util.m mVar);

    public JavaType x() {
        return this.f9590d;
    }

    /* access modifiers changed from: protected */
    public void z(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        if (this.f9602p) {
            jsonParser.C1();
            return;
        }
        Set<String> set = this.f9601o;
        if (set != null && set.contains(str)) {
            S(jsonParser, deserializationContext, obj, str);
        }
        super.z(jsonParser, deserializationContext, obj, str);
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase) {
        this(beanDeserializerBase, beanDeserializerBase.f9602p);
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, boolean z10) {
        super(beanDeserializerBase.f9590d);
        this.f9590d = beanDeserializerBase.f9590d;
        this.f9592f = beanDeserializerBase.f9592f;
        this.f9593g = beanDeserializerBase.f9593g;
        this.f9595i = beanDeserializerBase.f9595i;
        this.f9598l = beanDeserializerBase.f9598l;
        this.f9604r = beanDeserializerBase.f9604r;
        this.f9601o = beanDeserializerBase.f9601o;
        this.f9602p = z10;
        this.f9600n = beanDeserializerBase.f9600n;
        this.f9599m = beanDeserializerBase.f9599m;
        this.f9608v = beanDeserializerBase.f9608v;
        this.f9596j = beanDeserializerBase.f9596j;
        this.f9606t = beanDeserializerBase.f9606t;
        this.f9603q = beanDeserializerBase.f9603q;
        this.f9591e = beanDeserializerBase.f9591e;
        this.f9597k = beanDeserializerBase.f9597k;
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, com.fasterxml.jackson.databind.util.m mVar) {
        super(beanDeserializerBase.f9590d);
        this.f9590d = beanDeserializerBase.f9590d;
        this.f9592f = beanDeserializerBase.f9592f;
        this.f9593g = beanDeserializerBase.f9593g;
        this.f9595i = beanDeserializerBase.f9595i;
        this.f9604r = beanDeserializerBase.f9604r;
        this.f9601o = beanDeserializerBase.f9601o;
        this.f9602p = mVar != null || beanDeserializerBase.f9602p;
        this.f9600n = beanDeserializerBase.f9600n;
        this.f9599m = beanDeserializerBase.f9599m;
        this.f9608v = beanDeserializerBase.f9608v;
        this.f9596j = beanDeserializerBase.f9596j;
        u uVar = beanDeserializerBase.f9606t;
        if (mVar != null) {
            uVar = uVar != null ? uVar.c(mVar) : uVar;
            this.f9598l = beanDeserializerBase.f9598l.l(mVar);
        } else {
            this.f9598l = beanDeserializerBase.f9598l;
        }
        this.f9606t = uVar;
        this.f9603q = beanDeserializerBase.f9603q;
        this.f9591e = beanDeserializerBase.f9591e;
        this.f9597k = false;
    }

    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, l lVar) {
        super(beanDeserializerBase.f9590d);
        this.f9590d = beanDeserializerBase.f9590d;
        this.f9592f = beanDeserializerBase.f9592f;
        this.f9593g = beanDeserializerBase.f9593g;
        this.f9595i = beanDeserializerBase.f9595i;
        this.f9604r = beanDeserializerBase.f9604r;
        this.f9601o = beanDeserializerBase.f9601o;
        this.f9602p = beanDeserializerBase.f9602p;
        this.f9600n = beanDeserializerBase.f9600n;
        this.f9599m = beanDeserializerBase.f9599m;
        this.f9596j = beanDeserializerBase.f9596j;
        this.f9606t = beanDeserializerBase.f9606t;
        this.f9603q = beanDeserializerBase.f9603q;
        this.f9591e = beanDeserializerBase.f9591e;
        this.f9608v = lVar;
        if (lVar == null) {
            this.f9598l = beanDeserializerBase.f9598l;
            this.f9597k = beanDeserializerBase.f9597k;
            return;
        }
        this.f9598l = beanDeserializerBase.f9598l.q(new com.fasterxml.jackson.databind.deser.impl.n(lVar, m.f10171h));
        this.f9597k = false;
    }

    public BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, Set<String> set) {
        super(beanDeserializerBase.f9590d);
        this.f9590d = beanDeserializerBase.f9590d;
        this.f9592f = beanDeserializerBase.f9592f;
        this.f9593g = beanDeserializerBase.f9593g;
        this.f9595i = beanDeserializerBase.f9595i;
        this.f9604r = beanDeserializerBase.f9604r;
        this.f9601o = set;
        this.f9602p = beanDeserializerBase.f9602p;
        this.f9600n = beanDeserializerBase.f9600n;
        this.f9599m = beanDeserializerBase.f9599m;
        this.f9596j = beanDeserializerBase.f9596j;
        this.f9606t = beanDeserializerBase.f9606t;
        this.f9603q = beanDeserializerBase.f9603q;
        this.f9591e = beanDeserializerBase.f9591e;
        this.f9597k = beanDeserializerBase.f9597k;
        this.f9608v = beanDeserializerBase.f9608v;
        this.f9598l = beanDeserializerBase.f9598l.r(set);
    }

    protected BeanDeserializerBase(BeanDeserializerBase beanDeserializerBase, BeanPropertyMap beanPropertyMap) {
        super(beanDeserializerBase.f9590d);
        this.f9590d = beanDeserializerBase.f9590d;
        this.f9592f = beanDeserializerBase.f9592f;
        this.f9593g = beanDeserializerBase.f9593g;
        this.f9595i = beanDeserializerBase.f9595i;
        this.f9598l = beanPropertyMap;
        this.f9604r = beanDeserializerBase.f9604r;
        this.f9601o = beanDeserializerBase.f9601o;
        this.f9602p = beanDeserializerBase.f9602p;
        this.f9600n = beanDeserializerBase.f9600n;
        this.f9599m = beanDeserializerBase.f9599m;
        this.f9608v = beanDeserializerBase.f9608v;
        this.f9596j = beanDeserializerBase.f9596j;
        this.f9606t = beanDeserializerBase.f9606t;
        this.f9603q = beanDeserializerBase.f9603q;
        this.f9591e = beanDeserializerBase.f9591e;
        this.f9597k = beanDeserializerBase.f9597k;
    }
}
