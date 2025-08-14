package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.m;
import java.io.IOException;

public final class n extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    protected final l f9764p;

    public n(l lVar, m mVar) {
        super(lVar.f9756b, lVar.c(), mVar, lVar.b());
        this.f9764p = lVar;
    }

    public SettableBeanProperty E(com.fasterxml.jackson.databind.n nVar) {
        return new n(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new n(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new n(this, fVar, this.f9661j);
    }

    public d a() {
        return null;
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        j(jsonParser, deserializationContext, obj);
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (jsonParser.l1(h.VALUE_NULL)) {
            return null;
        }
        Object d10 = this.f9659h.d(jsonParser, deserializationContext);
        l lVar = this.f9764p;
        deserializationContext.w(d10, lVar.f9757c, lVar.f9758d).b(obj);
        SettableBeanProperty settableBeanProperty = this.f9764p.f9760f;
        if (settableBeanProperty != null) {
            return settableBeanProperty.z(obj, d10);
        }
        return obj;
    }

    public void y(Object obj, Object obj2) throws IOException {
        z(obj, obj2);
    }

    public Object z(Object obj, Object obj2) throws IOException {
        SettableBeanProperty settableBeanProperty = this.f9764p.f9760f;
        if (settableBeanProperty != null) {
            return settableBeanProperty.z(obj, obj2);
        }
        throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    protected n(n nVar, f<?> fVar, i iVar) {
        super(nVar, fVar, iVar);
        this.f9764p = nVar.f9764p;
    }

    protected n(n nVar, com.fasterxml.jackson.databind.n nVar2) {
        super(nVar, nVar2);
        this.f9764p = nVar.f9764p;
    }
}
