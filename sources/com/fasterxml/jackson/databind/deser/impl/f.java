package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import java.io.IOException;
import java.util.Collection;
import java.util.Map;

public final class f extends SettableBeanProperty.Delegating {
    private static final long serialVersionUID = 1;

    /* renamed from: q  reason: collision with root package name */
    protected final String f9741q;

    /* renamed from: r  reason: collision with root package name */
    protected final boolean f9742r;

    /* renamed from: s  reason: collision with root package name */
    protected final SettableBeanProperty f9743s;

    public f(SettableBeanProperty settableBeanProperty, String str, SettableBeanProperty settableBeanProperty2, boolean z10) {
        super(settableBeanProperty);
        this.f9741q = str;
        this.f9743s = settableBeanProperty2;
        this.f9742r = z10;
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty I(SettableBeanProperty settableBeanProperty) {
        throw new IllegalStateException("Should never try to reset delegate");
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        y(obj, this.f9666p.h(jsonParser, deserializationContext));
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        return z(obj, h(jsonParser, deserializationContext));
    }

    public void l(DeserializationConfig deserializationConfig) {
        this.f9666p.l(deserializationConfig);
        this.f9743s.l(deserializationConfig);
    }

    public final void y(Object obj, Object obj2) throws IOException {
        z(obj, obj2);
    }

    public Object z(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            if (!this.f9742r) {
                this.f9743s.y(obj2, obj);
            } else if (obj2 instanceof Object[]) {
                for (Object obj3 : (Object[]) obj2) {
                    if (obj3 != null) {
                        this.f9743s.y(obj3, obj);
                    }
                }
            } else if (obj2 instanceof Collection) {
                for (Object next : (Collection) obj2) {
                    if (next != null) {
                        this.f9743s.y(next, obj);
                    }
                }
            } else if (obj2 instanceof Map) {
                for (Object next2 : ((Map) obj2).values()) {
                    if (next2 != null) {
                        this.f9743s.y(next2, obj);
                    }
                }
            } else {
                throw new IllegalStateException("Unsupported container type (" + obj2.getClass().getName() + ") when resolving reference '" + this.f9741q + "'");
            }
        }
        return this.f9666p.z(obj, obj2);
    }
}
