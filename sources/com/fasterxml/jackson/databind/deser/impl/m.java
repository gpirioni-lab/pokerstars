package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.deser.impl.r;
import com.fasterxml.jackson.databind.deser.k;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.n;
import java.io.IOException;

public class m extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    private final SettableBeanProperty f9761p;

    public static final class a extends r.a {

        /* renamed from: c  reason: collision with root package name */
        private final m f9762c;

        /* renamed from: d  reason: collision with root package name */
        public final Object f9763d;

        public a(m mVar, k kVar, Class<?> cls, Object obj) {
            super(kVar, cls);
            this.f9762c = mVar;
            this.f9763d = obj;
        }

        public void c(Object obj, Object obj2) throws IOException {
            if (d(obj)) {
                this.f9762c.y(this.f9763d, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public m(SettableBeanProperty settableBeanProperty, o oVar) {
        super(settableBeanProperty);
        this.f9761p = settableBeanProperty;
        this.f9663l = oVar;
    }

    public SettableBeanProperty E(n nVar) {
        return new m(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new m(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new m(this, fVar, this.f9661j);
    }

    public d a() {
        return this.f9761p.a();
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        j(jsonParser, deserializationContext, obj);
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        boolean z10;
        try {
            return z(obj, h(jsonParser, deserializationContext));
        } catch (k e10) {
            if (this.f9663l == null && this.f9659h.l() == null) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                e10.r().a(new a(this, e10, this.f9656e.p(), obj));
                return null;
            }
            throw JsonMappingException.h(jsonParser, "Unresolved forward reference but no identity info", e10);
        }
    }

    public void l(DeserializationConfig deserializationConfig) {
        SettableBeanProperty settableBeanProperty = this.f9761p;
        if (settableBeanProperty != null) {
            settableBeanProperty.l(deserializationConfig);
        }
    }

    public int m() {
        return this.f9761p.m();
    }

    public void y(Object obj, Object obj2) throws IOException {
        this.f9761p.y(obj, obj2);
    }

    public Object z(Object obj, Object obj2) throws IOException {
        return this.f9761p.z(obj, obj2);
    }

    public m(m mVar, f<?> fVar, i iVar) {
        super(mVar, fVar, iVar);
        this.f9761p = mVar.f9761p;
        this.f9663l = mVar.f9663l;
    }

    public m(m mVar, n nVar) {
        super(mVar, nVar);
        this.f9761p = mVar.f9761p;
        this.f9663l = mVar.f9663l;
    }
}
