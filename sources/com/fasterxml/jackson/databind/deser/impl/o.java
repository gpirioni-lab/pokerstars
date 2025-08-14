package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.n;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public final class o {

    /* renamed from: a  reason: collision with root package name */
    protected final int f9765a;

    /* renamed from: b  reason: collision with root package name */
    protected final ValueInstantiator f9766b;

    /* renamed from: c  reason: collision with root package name */
    protected final HashMap<String, SettableBeanProperty> f9767c;

    /* renamed from: d  reason: collision with root package name */
    protected final SettableBeanProperty[] f9768d;

    static class a extends HashMap<String, SettableBeanProperty> {
        private static final long serialVersionUID = 1;

        a() {
        }

        /* renamed from: a */
        public SettableBeanProperty get(Object obj) {
            return (SettableBeanProperty) super.get(((String) obj).toLowerCase());
        }

        /* renamed from: b */
        public SettableBeanProperty put(String str, SettableBeanProperty settableBeanProperty) {
            return (SettableBeanProperty) super.put(str.toLowerCase(), settableBeanProperty);
        }
    }

    protected o(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, boolean z10, boolean z11) {
        this.f9766b = valueInstantiator;
        if (z10) {
            this.f9767c = new a();
        } else {
            this.f9767c = new HashMap<>();
        }
        int length = settableBeanPropertyArr.length;
        this.f9765a = length;
        this.f9768d = new SettableBeanProperty[length];
        if (z11) {
            DeserializationConfig C = deserializationContext.d();
            for (SettableBeanProperty settableBeanProperty : settableBeanPropertyArr) {
                if (!settableBeanProperty.w()) {
                    List<n> b10 = settableBeanProperty.b(C);
                    if (!b10.isEmpty()) {
                        for (n c10 : b10) {
                            this.f9767c.put(c10.c(), settableBeanProperty);
                        }
                    }
                }
            }
        }
        for (int i10 = 0; i10 < length; i10++) {
            SettableBeanProperty settableBeanProperty2 = settableBeanPropertyArr[i10];
            this.f9768d[i10] = settableBeanProperty2;
            if (!settableBeanProperty2.w()) {
                this.f9767c.put(settableBeanProperty2.getName(), settableBeanProperty2);
            }
        }
    }

    public static o b(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, BeanPropertyMap beanPropertyMap) throws JsonMappingException {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i10 = 0; i10 < length; i10++) {
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i10];
            if (!settableBeanProperty.t()) {
                settableBeanProperty = settableBeanProperty.H(deserializationContext.s(settableBeanProperty.getType(), settableBeanProperty));
            }
            settableBeanPropertyArr2[i10] = settableBeanProperty;
        }
        return new o(deserializationContext, valueInstantiator, settableBeanPropertyArr2, beanPropertyMap.j(), beanPropertyMap.h());
    }

    public static o c(DeserializationContext deserializationContext, ValueInstantiator valueInstantiator, SettableBeanProperty[] settableBeanPropertyArr, boolean z10) throws JsonMappingException {
        int length = settableBeanPropertyArr.length;
        SettableBeanProperty[] settableBeanPropertyArr2 = new SettableBeanProperty[length];
        for (int i10 = 0; i10 < length; i10++) {
            SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i10];
            if (!settableBeanProperty.t()) {
                settableBeanProperty = settableBeanProperty.H(deserializationContext.s(settableBeanProperty.getType(), settableBeanProperty));
            }
            settableBeanPropertyArr2[i10] = settableBeanProperty;
        }
        return new o(deserializationContext, valueInstantiator, settableBeanPropertyArr2, z10, false);
    }

    public Object a(DeserializationContext deserializationContext, PropertyValueBuffer propertyValueBuffer) throws IOException {
        Object o10 = this.f9766b.o(deserializationContext, this.f9768d, propertyValueBuffer);
        if (o10 != null) {
            o10 = propertyValueBuffer.g(deserializationContext, o10);
            for (q e10 = propertyValueBuffer.e(); e10 != null; e10 = e10.f9769a) {
                e10.a(o10);
            }
        }
        return o10;
    }

    public SettableBeanProperty d(String str) {
        return this.f9767c.get(str);
    }

    public PropertyValueBuffer e(JsonParser jsonParser, DeserializationContext deserializationContext, l lVar) {
        return new PropertyValueBuffer(jsonParser, deserializationContext, this.f9765a, lVar);
    }
}
