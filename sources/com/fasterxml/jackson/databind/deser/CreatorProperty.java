package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.b;
import java.io.IOException;

public class CreatorProperty extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    protected final g f9626p;

    /* renamed from: q  reason: collision with root package name */
    protected final Object f9627q;

    /* renamed from: r  reason: collision with root package name */
    protected SettableBeanProperty f9628r;

    /* renamed from: s  reason: collision with root package name */
    protected final int f9629s;

    /* renamed from: t  reason: collision with root package name */
    protected boolean f9630t;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CreatorProperty(n nVar, JavaType javaType, n nVar2, c cVar, b bVar, g gVar, int i10, Object obj, m mVar) {
        super(nVar, javaType, nVar2, cVar, bVar, mVar);
        this.f9626p = gVar;
        this.f9629s = i10;
        this.f9627q = obj;
        this.f9628r = null;
    }

    private void _reportMissingSetter(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        String str = "No fallback setter/field defined for creator property '" + getName() + "'";
        if (deserializationContext != null) {
            deserializationContext.i(getType(), str);
            return;
        }
        throw s6.b.t(jsonParser, str, getType());
    }

    private final void _verifySetter() throws IOException {
        if (this.f9628r == null) {
            _reportMissingSetter((JsonParser) null, (DeserializationContext) null);
        }
    }

    public SettableBeanProperty E(n nVar) {
        return new CreatorProperty(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new CreatorProperty(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new CreatorProperty(this, fVar, this.f9661j);
    }

    public void I(SettableBeanProperty settableBeanProperty) {
        this.f9628r = settableBeanProperty;
    }

    public d a() {
        return this.f9626p;
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        _verifySetter();
        this.f9628r.y(obj, h(jsonParser, deserializationContext));
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        _verifySetter();
        return this.f9628r.z(obj, h(jsonParser, deserializationContext));
    }

    public void l(DeserializationConfig deserializationConfig) {
        SettableBeanProperty settableBeanProperty = this.f9628r;
        if (settableBeanProperty != null) {
            settableBeanProperty.l(deserializationConfig);
        }
    }

    public int m() {
        return this.f9629s;
    }

    public Object o() {
        return this.f9627q;
    }

    public String toString() {
        return "[creator property, name '" + getName() + "'; inject id '" + this.f9627q + "']";
    }

    public boolean w() {
        return this.f9630t;
    }

    public void x() {
        this.f9630t = true;
    }

    public void y(Object obj, Object obj2) throws IOException {
        _verifySetter();
        this.f9628r.y(obj, obj2);
    }

    public Object z(Object obj, Object obj2) throws IOException {
        _verifySetter();
        return this.f9628r.z(obj, obj2);
    }

    protected CreatorProperty(CreatorProperty creatorProperty, n nVar) {
        super(creatorProperty, nVar);
        this.f9626p = creatorProperty.f9626p;
        this.f9627q = creatorProperty.f9627q;
        this.f9628r = creatorProperty.f9628r;
        this.f9629s = creatorProperty.f9629s;
        this.f9630t = creatorProperty.f9630t;
    }

    protected CreatorProperty(CreatorProperty creatorProperty, f<?> fVar, i iVar) {
        super(creatorProperty, fVar, iVar);
        this.f9626p = creatorProperty.f9626p;
        this.f9627q = creatorProperty.f9627q;
        this.f9628r = creatorProperty.f9628r;
        this.f9629s = creatorProperty.f9629s;
        this.f9630t = creatorProperty.f9630t;
    }
}
