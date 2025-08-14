package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.d;
import java.io.IOException;

public class g extends SettableBeanProperty.Delegating {
    private static final long serialVersionUID = 1;

    /* renamed from: q  reason: collision with root package name */
    protected final d f9744q;

    protected g(SettableBeanProperty settableBeanProperty, d dVar) {
        super(settableBeanProperty);
        this.f9744q = dVar;
    }

    public static g J(SettableBeanProperty settableBeanProperty, d dVar) {
        return new g(settableBeanProperty, dVar);
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty I(SettableBeanProperty settableBeanProperty) {
        return new g(settableBeanProperty, this.f9744q);
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        Object n10 = this.f9744q.n(obj);
        if (n10 == null) {
            obj2 = this.f9666p.h(jsonParser, deserializationContext);
        } else {
            obj2 = this.f9666p.k(jsonParser, deserializationContext, n10);
        }
        if (obj2 != n10) {
            this.f9666p.y(obj, obj2);
        }
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        Object n10 = this.f9744q.n(obj);
        if (n10 == null) {
            obj2 = this.f9666p.h(jsonParser, deserializationContext);
        } else {
            obj2 = this.f9666p.k(jsonParser, deserializationContext, n10);
        }
        if (obj2 == n10 || obj2 == null) {
            return obj;
        }
        return this.f9666p.z(obj, obj2);
    }

    public void y(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            this.f9666p.y(obj, obj2);
        }
    }

    public Object z(Object obj, Object obj2) throws IOException {
        return obj2 != null ? this.f9666p.z(obj, obj2) : obj;
    }
}
