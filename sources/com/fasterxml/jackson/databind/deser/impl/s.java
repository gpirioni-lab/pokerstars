package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.b;
import java.io.IOException;
import java.lang.reflect.Method;

public final class s extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    protected final e f9781p;

    /* renamed from: q  reason: collision with root package name */
    protected final Method f9782q;

    public s(j jVar, JavaType javaType, c cVar, b bVar, e eVar) {
        super(jVar, javaType, cVar, bVar);
        this.f9781p = eVar;
        this.f9782q = eVar.b();
    }

    public SettableBeanProperty E(n nVar) {
        return new s(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new s(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new s(this, fVar, this.f9661j);
    }

    public d a() {
        return this.f9781p;
    }

    public final void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (jsonParser.W() != h.VALUE_NULL) {
            if (this.f9660i != null) {
                deserializationContext.i(getType(), String.format("Problem deserializing 'setterless' property (\"%s\"): no way to handle typed deser with setterless yet", new Object[]{getName()}));
            }
            try {
                Object invoke = this.f9782q.invoke(obj, (Object[]) null);
                if (invoke == null) {
                    deserializationContext.i(getType(), String.format("Problem deserializing 'setterless' property '%s': get method returned null", new Object[]{getName()}));
                }
                this.f9659h.e(jsonParser, deserializationContext, invoke);
            } catch (Exception e10) {
                _throwAsIOE(jsonParser, e10);
            }
        }
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        i(jsonParser, deserializationContext, obj);
        return obj;
    }

    public void l(DeserializationConfig deserializationConfig) {
        this.f9781p.i(deserializationConfig.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    public final void y(Object obj, Object obj2) throws IOException {
        throw new UnsupportedOperationException("Should never call `set()` on setterless property ('" + getName() + "')");
    }

    public Object z(Object obj, Object obj2) throws IOException {
        y(obj, obj2);
        return obj;
    }

    protected s(s sVar, f<?> fVar, i iVar) {
        super(sVar, fVar, iVar);
        this.f9781p = sVar.f9781p;
        this.f9782q = sVar.f9782q;
    }

    protected s(s sVar, n nVar) {
        super(sVar, nVar);
        this.f9781p = sVar.f9781p;
        this.f9782q = sVar.f9782q;
    }
}
