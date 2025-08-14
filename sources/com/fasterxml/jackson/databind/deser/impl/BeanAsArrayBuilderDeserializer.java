package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.d;
import com.fasterxml.jackson.databind.deser.BeanDeserializerBase;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.util.m;
import java.io.IOException;
import java.util.Set;

public class BeanAsArrayBuilderDeserializer extends BeanDeserializerBase {
    private static final long serialVersionUID = 1;
    protected final JavaType A;

    /* renamed from: x  reason: collision with root package name */
    protected final BeanDeserializerBase f9672x;

    /* renamed from: y  reason: collision with root package name */
    protected final SettableBeanProperty[] f9673y;

    /* renamed from: z  reason: collision with root package name */
    protected final e f9674z;

    public BeanAsArrayBuilderDeserializer(BeanDeserializerBase beanDeserializerBase, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr, e eVar) {
        super(beanDeserializerBase);
        this.f9672x = beanDeserializerBase;
        this.A = javaType;
        this.f9673y = settableBeanPropertyArr;
        this.f9674z = eVar;
    }

    /* access modifiers changed from: protected */
    public BeanDeserializerBase D() {
        return this;
    }

    public Object J(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return _deserializeFromNonArray(jsonParser, deserializationContext);
    }

    public BeanDeserializerBase Y(BeanPropertyMap beanPropertyMap) {
        return new BeanAsArrayBuilderDeserializer(this.f9672x.Y(beanPropertyMap), this.A, this.f9673y, this.f9674z);
    }

    public BeanDeserializerBase Z(Set<String> set) {
        return new BeanAsArrayBuilderDeserializer(this.f9672x.Z(set), this.A, this.f9673y, this.f9674z);
    }

    /* access modifiers changed from: protected */
    public Object _deserializeFromNonArray(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        return deserializationContext.Q(m(), jsonParser.W(), jsonParser, "Cannot deserialize a POJO (of type %s) from non-Array representation (token: %s): type/property designed to be serialized as JSON Array", this.f9590d.p().getName(), jsonParser.W());
    }

    /* access modifiers changed from: protected */
    public Object _deserializeNonVanilla(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        if (this.f9596j) {
            return L(jsonParser, deserializationContext);
        }
        Object s10 = this.f9592f.s(deserializationContext);
        if (this.f9599m != null) {
            W(deserializationContext, s10);
        }
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        SettableBeanProperty[] settableBeanPropertyArr = this.f9673y;
        int length = settableBeanPropertyArr.length;
        int i10 = 0;
        while (true) {
            h t12 = jsonParser.t1();
            h hVar = h.END_ARRAY;
            if (t12 == hVar) {
                return s10;
            }
            if (i10 == length) {
                if (!this.f9602p && deserializationContext.Z(d.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    deserializationContext.p0(this, hVar, "Unexpected JSON value(s); expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (jsonParser.t1() != h.END_ARRAY) {
                    jsonParser.C1();
                }
                return s10;
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i10];
            i10++;
            if (settableBeanProperty == null || (cls != null && !settableBeanProperty.D(cls))) {
                jsonParser.C1();
            } else {
                try {
                    settableBeanProperty.j(jsonParser, deserializationContext, s10);
                } catch (Exception e10) {
                    b0(e10, s10, settableBeanProperty.getName(), deserializationContext);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public final Object _deserializeUsingPropertyBased(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        Class<?> cls;
        SettableBeanProperty settableBeanProperty;
        o oVar = this.f9595i;
        PropertyValueBuffer e10 = oVar.e(jsonParser, deserializationContext, this.f9608v);
        SettableBeanProperty[] settableBeanPropertyArr = this.f9673y;
        int length = settableBeanPropertyArr.length;
        if (this.f9603q) {
            cls = deserializationContext.y();
        } else {
            cls = null;
        }
        Object obj = null;
        int i10 = 0;
        while (jsonParser.t1() != h.END_ARRAY) {
            if (i10 < length) {
                settableBeanProperty = settableBeanPropertyArr[i10];
            } else {
                settableBeanProperty = null;
            }
            if (settableBeanProperty == null) {
                jsonParser.C1();
            } else if (cls != null && !settableBeanProperty.D(cls)) {
                jsonParser.C1();
            } else if (obj != null) {
                try {
                    obj = settableBeanProperty.j(jsonParser, deserializationContext, obj);
                } catch (Exception e11) {
                    b0(e11, obj, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                String name = settableBeanProperty.getName();
                SettableBeanProperty d10 = oVar.d(name);
                if (d10 != null) {
                    if (e10.a(d10, d10.h(jsonParser, deserializationContext))) {
                        try {
                            obj = oVar.a(deserializationContext, e10);
                            if (obj.getClass() != this.f9590d.p()) {
                                JavaType javaType = this.f9590d;
                                return deserializationContext.i(javaType, String.format("Cannot support implicit polymorphic deserialization for POJOs-as-Arrays style: nominal type %s, actual type %s", new Object[]{javaType.p().getName(), obj.getClass().getName()}));
                            }
                        } catch (Exception e12) {
                            b0(e12, this.f9590d.p(), name, deserializationContext);
                        }
                    } else {
                        continue;
                    }
                } else if (!e10.h(name)) {
                    e10.d(settableBeanProperty, settableBeanProperty.h(jsonParser, deserializationContext));
                }
            }
            i10++;
        }
        if (obj != null) {
            return obj;
        }
        try {
            return oVar.a(deserializationContext, e10);
        } catch (Exception e13) {
            return c0(e13, deserializationContext);
        }
    }

    public BeanDeserializerBase a0(l lVar) {
        return new BeanAsArrayBuilderDeserializer(this.f9672x.a0(lVar), this.A, this.f9673y, this.f9674z);
    }

    public Object d(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (!jsonParser.o1()) {
            return d0(deserializationContext, _deserializeFromNonArray(jsonParser, deserializationContext));
        }
        if (!this.f9597k) {
            return d0(deserializationContext, _deserializeNonVanilla(jsonParser, deserializationContext));
        }
        Object s10 = this.f9592f.s(deserializationContext);
        SettableBeanProperty[] settableBeanPropertyArr = this.f9673y;
        int length = settableBeanPropertyArr.length;
        int i10 = 0;
        while (jsonParser.t1() != h.END_ARRAY) {
            if (i10 == length) {
                if (!this.f9602p && deserializationContext.Z(d.FAIL_ON_UNKNOWN_PROPERTIES)) {
                    deserializationContext.l0(m(), "Unexpected JSON values; expected at most %d properties (in JSON Array)", Integer.valueOf(length));
                }
                while (jsonParser.t1() != h.END_ARRAY) {
                    jsonParser.C1();
                }
                return d0(deserializationContext, s10);
            }
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i10];
            if (settableBeanProperty != null) {
                try {
                    s10 = settableBeanProperty.j(jsonParser, deserializationContext, s10);
                } catch (Exception e10) {
                    b0(e10, s10, settableBeanProperty.getName(), deserializationContext);
                }
            } else {
                jsonParser.C1();
            }
            i10++;
        }
        return d0(deserializationContext, s10);
    }

    /* access modifiers changed from: protected */
    public final Object d0(DeserializationContext deserializationContext, Object obj) throws IOException {
        try {
            return this.f9674z.m().invoke(obj, (Object[]) null);
        } catch (Exception e10) {
            return c0(e10, deserializationContext);
        }
    }

    public Object e(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        return this.f9672x.e(jsonParser, deserializationContext, obj);
    }

    public Boolean o(DeserializationConfig deserializationConfig) {
        return Boolean.FALSE;
    }

    public f<Object> p(m mVar) {
        return this.f9672x.p(mVar);
    }
}
