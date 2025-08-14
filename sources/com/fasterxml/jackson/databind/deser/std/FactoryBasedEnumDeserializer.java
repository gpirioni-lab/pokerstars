package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.c;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.b;
import com.fasterxml.jackson.databind.deser.impl.PropertyValueBuffer;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.o;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;

class FactoryBasedEnumDeserializer extends StdDeserializer<Object> implements b {
    private static final long serialVersionUID = 1;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f9823d;

    /* renamed from: e  reason: collision with root package name */
    protected final boolean f9824e;

    /* renamed from: f  reason: collision with root package name */
    protected final e f9825f;

    /* renamed from: g  reason: collision with root package name */
    protected final f<?> f9826g;

    /* renamed from: h  reason: collision with root package name */
    protected final ValueInstantiator f9827h;

    /* renamed from: i  reason: collision with root package name */
    protected final SettableBeanProperty[] f9828i;

    /* renamed from: j  reason: collision with root package name */
    private transient o f9829j;

    public FactoryBasedEnumDeserializer(Class<?> cls, e eVar, JavaType javaType, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr) {
        super(cls);
        this.f9825f = eVar;
        this.f9824e = true;
        this.f9823d = javaType.x(String.class) ? null : javaType;
        this.f9826g = null;
        this.f9827h = valueInstantiator;
        this.f9828i = settableBeanPropertyArr;
    }

    private Throwable E(Throwable th2, DeserializationContext deserializationContext) throws IOException {
        boolean z10;
        Throwable E = ClassUtil.E(th2);
        ClassUtil.a0(E);
        if (deserializationContext == null || deserializationContext.Z(d.WRAP_EXCEPTIONS)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (E instanceof IOException) {
            if (!z10 || !(E instanceof com.fasterxml.jackson.core.f)) {
                throw ((IOException) E);
            }
        } else if (!z10) {
            ClassUtil.c0(E);
        }
        return E;
    }

    /* access modifiers changed from: protected */
    public Object D(JsonParser jsonParser, DeserializationContext deserializationContext, o oVar) throws IOException {
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, (l) null);
        h W = jsonParser.W();
        while (W == h.FIELD_NAME) {
            String V = jsonParser.V();
            jsonParser.t1();
            SettableBeanProperty d10 = oVar.d(V);
            if (d10 != null) {
                e10.a(d10, _deserializeWithErrorWrapping(jsonParser, deserializationContext, d10));
            } else {
                e10.h(V);
            }
            W = jsonParser.t1();
        }
        return oVar.a(deserializationContext, e10);
    }

    /* access modifiers changed from: protected */
    public Object F(Throwable th2, Object obj, String str, DeserializationContext deserializationContext) throws IOException {
        throw JsonMappingException.p(E(th2, deserializationContext), obj, str);
    }

    /* access modifiers changed from: protected */
    public final Object _deserializeWithErrorWrapping(JsonParser jsonParser, DeserializationContext deserializationContext, SettableBeanProperty settableBeanProperty) throws IOException {
        try {
            return settableBeanProperty.h(jsonParser, deserializationContext);
        } catch (Exception e10) {
            return F(e10, m(), settableBeanProperty.getName(), deserializationContext);
        }
    }

    public f<?> a(DeserializationContext deserializationContext, c cVar) throws JsonMappingException {
        JavaType javaType;
        if (this.f9826g == null && (javaType = this.f9823d) != null && this.f9828i == null) {
            return new FactoryBasedEnumDeserializer(this, (f<?>) deserializationContext.s(javaType, cVar));
        }
        return this;
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Object obj;
        f<?> fVar = this.f9826g;
        if (fVar != null) {
            obj = fVar.d(jsonParser, deserializationContext);
        } else if (this.f9824e) {
            h W = jsonParser.W();
            if (W == h.VALUE_STRING || W == h.FIELD_NAME) {
                obj = jsonParser.X0();
            } else if (this.f9828i == null || !jsonParser.p1()) {
                obj = jsonParser.h1();
            } else {
                if (this.f9829j == null) {
                    this.f9829j = o.c(deserializationContext, this.f9827h, this.f9828i, deserializationContext.a0(j.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
                }
                jsonParser.t1();
                return D(jsonParser, deserializationContext, this.f9829j);
            }
        } else {
            jsonParser.C1();
            try {
                return this.f9825f.q();
            } catch (Exception e10) {
                return deserializationContext.K(this.f9880a, (Object) null, ClassUtil.d0(e10));
            }
        }
        try {
            return this.f9825f.z(this.f9880a, obj);
        } catch (Exception e11) {
            Throwable d02 = ClassUtil.d0(e11);
            if (!deserializationContext.Z(d.READ_UNKNOWN_ENUM_VALUES_AS_NULL) || !(d02 instanceof IllegalArgumentException)) {
                return deserializationContext.K(this.f9880a, obj, d02);
            }
            return null;
        }
    }

    public Object f(JsonParser jsonParser, DeserializationContext deserializationContext, com.fasterxml.jackson.databind.jsontype.c cVar) throws IOException {
        if (this.f9826g == null) {
            return d(jsonParser, deserializationContext);
        }
        return cVar.c(jsonParser, deserializationContext);
    }

    public boolean n() {
        return true;
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    public FactoryBasedEnumDeserializer(Class<?> cls, e eVar) {
        super(cls);
        this.f9825f = eVar;
        this.f9824e = false;
        this.f9823d = null;
        this.f9826g = null;
        this.f9827h = null;
        this.f9828i = null;
    }

    protected FactoryBasedEnumDeserializer(FactoryBasedEnumDeserializer factoryBasedEnumDeserializer, f<?> fVar) {
        super(factoryBasedEnumDeserializer.f9880a);
        this.f9823d = factoryBasedEnumDeserializer.f9823d;
        this.f9825f = factoryBasedEnumDeserializer.f9825f;
        this.f9824e = factoryBasedEnumDeserializer.f9824e;
        this.f9827h = factoryBasedEnumDeserializer.f9827h;
        this.f9828i = factoryBasedEnumDeserializer.f9828i;
        this.f9826g = fVar;
    }
}
