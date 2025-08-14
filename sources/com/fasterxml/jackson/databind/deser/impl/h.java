package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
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

public final class h extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    protected final e f9745p;

    /* renamed from: q  reason: collision with root package name */
    protected final transient Method f9746q;

    /* renamed from: r  reason: collision with root package name */
    protected final boolean f9747r;

    public h(j jVar, JavaType javaType, c cVar, b bVar, e eVar) {
        super(jVar, javaType, cVar, bVar);
        this.f9745p = eVar;
        this.f9746q = eVar.b();
        this.f9747r = j.c(this.f9661j);
    }

    public SettableBeanProperty E(n nVar) {
        return new h(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new h(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new h(this, fVar, this.f9661j);
    }

    public d a() {
        return this.f9745p;
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        if (!jsonParser.l1(com.fasterxml.jackson.core.h.VALUE_NULL)) {
            c cVar = this.f9660i;
            if (cVar == null) {
                Object d10 = this.f9659h.d(jsonParser, deserializationContext);
                if (d10 != null) {
                    obj2 = d10;
                } else if (!this.f9747r) {
                    obj2 = this.f9661j.b(deserializationContext);
                } else {
                    return;
                }
            } else {
                obj2 = this.f9659h.f(jsonParser, deserializationContext, cVar);
            }
        } else if (!this.f9747r) {
            obj2 = this.f9661j.b(deserializationContext);
        } else {
            return;
        }
        try {
            this.f9746q.invoke(obj, new Object[]{obj2});
        } catch (Exception e10) {
            _throwAsIOE(jsonParser, e10, obj2);
        }
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        if (!jsonParser.l1(com.fasterxml.jackson.core.h.VALUE_NULL)) {
            c cVar = this.f9660i;
            if (cVar == null) {
                Object d10 = this.f9659h.d(jsonParser, deserializationContext);
                if (d10 != null) {
                    obj2 = d10;
                } else if (this.f9747r) {
                    return obj;
                } else {
                    obj2 = this.f9661j.b(deserializationContext);
                }
            } else {
                obj2 = this.f9659h.f(jsonParser, deserializationContext, cVar);
            }
        } else if (this.f9747r) {
            return obj;
        } else {
            obj2 = this.f9661j.b(deserializationContext);
        }
        try {
            Object invoke = this.f9746q.invoke(obj, new Object[]{obj2});
            if (invoke == null) {
                return obj;
            }
            return invoke;
        } catch (Exception e10) {
            _throwAsIOE(jsonParser, e10, obj2);
            return null;
        }
    }

    public void l(DeserializationConfig deserializationConfig) {
        this.f9745p.i(deserializationConfig.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        return new h(this, this.f9745p.b());
    }

    public final void y(Object obj, Object obj2) throws IOException {
        try {
            this.f9746q.invoke(obj, new Object[]{obj2});
        } catch (Exception e10) {
            _throwAsIOE(e10, obj2);
        }
    }

    public Object z(Object obj, Object obj2) throws IOException {
        try {
            Object invoke = this.f9746q.invoke(obj, new Object[]{obj2});
            if (invoke == null) {
                return obj;
            }
            return invoke;
        } catch (Exception e10) {
            _throwAsIOE(e10, obj2);
            return null;
        }
    }

    protected h(h hVar, f<?> fVar, i iVar) {
        super(hVar, fVar, iVar);
        this.f9745p = hVar.f9745p;
        this.f9746q = hVar.f9746q;
        this.f9747r = j.c(iVar);
    }

    protected h(h hVar, n nVar) {
        super(hVar, nVar);
        this.f9745p = hVar.f9745p;
        this.f9746q = hVar.f9746q;
        this.f9747r = hVar.f9747r;
    }

    protected h(h hVar, Method method) {
        super(hVar);
        this.f9745p = hVar.f9745p;
        this.f9746q = method;
        this.f9747r = hVar.f9747r;
    }
}
