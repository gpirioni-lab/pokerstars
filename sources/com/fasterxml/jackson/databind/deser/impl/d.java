package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.i;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.c;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.b;
import java.io.IOException;
import java.lang.reflect.Field;

public final class d extends SettableBeanProperty {
    private static final long serialVersionUID = 1;

    /* renamed from: p  reason: collision with root package name */
    protected final c f9736p;

    /* renamed from: q  reason: collision with root package name */
    protected final transient Field f9737q;

    /* renamed from: r  reason: collision with root package name */
    protected final boolean f9738r;

    public d(j jVar, JavaType javaType, com.fasterxml.jackson.databind.jsontype.c cVar, b bVar, c cVar2) {
        super(jVar, javaType, cVar, bVar);
        this.f9736p = cVar2;
        this.f9737q = cVar2.b();
        this.f9738r = j.c(this.f9661j);
    }

    public SettableBeanProperty E(n nVar) {
        return new d(this, nVar);
    }

    public SettableBeanProperty F(i iVar) {
        return new d(this, this.f9659h, iVar);
    }

    public SettableBeanProperty H(f<?> fVar) {
        if (this.f9659h == fVar) {
            return this;
        }
        return new d(this, fVar, this.f9661j);
    }

    public com.fasterxml.jackson.databind.introspect.d a() {
        return this.f9736p;
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        if (!jsonParser.l1(h.VALUE_NULL)) {
            com.fasterxml.jackson.databind.jsontype.c cVar = this.f9660i;
            if (cVar == null) {
                Object d10 = this.f9659h.d(jsonParser, deserializationContext);
                if (d10 != null) {
                    obj2 = d10;
                } else if (!this.f9738r) {
                    obj2 = this.f9661j.b(deserializationContext);
                } else {
                    return;
                }
            } else {
                obj2 = this.f9659h.f(jsonParser, deserializationContext, cVar);
            }
        } else if (!this.f9738r) {
            obj2 = this.f9661j.b(deserializationContext);
        } else {
            return;
        }
        try {
            this.f9737q.set(obj, obj2);
        } catch (Exception e10) {
            _throwAsIOE(jsonParser, e10, obj2);
        }
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        if (!jsonParser.l1(h.VALUE_NULL)) {
            com.fasterxml.jackson.databind.jsontype.c cVar = this.f9660i;
            if (cVar == null) {
                Object d10 = this.f9659h.d(jsonParser, deserializationContext);
                if (d10 != null) {
                    obj2 = d10;
                } else if (this.f9738r) {
                    return obj;
                } else {
                    obj2 = this.f9661j.b(deserializationContext);
                }
            } else {
                obj2 = this.f9659h.f(jsonParser, deserializationContext, cVar);
            }
        } else if (this.f9738r) {
            return obj;
        } else {
            obj2 = this.f9661j.b(deserializationContext);
        }
        try {
            this.f9737q.set(obj, obj2);
        } catch (Exception e10) {
            _throwAsIOE(jsonParser, e10, obj2);
        }
        return obj;
    }

    public void l(DeserializationConfig deserializationConfig) {
        ClassUtil.c(this.f9737q, deserializationConfig.C(com.fasterxml.jackson.databind.j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        return new d(this);
    }

    public void y(Object obj, Object obj2) throws IOException {
        try {
            this.f9737q.set(obj, obj2);
        } catch (Exception e10) {
            _throwAsIOE(e10, obj2);
        }
    }

    public Object z(Object obj, Object obj2) throws IOException {
        try {
            this.f9737q.set(obj, obj2);
        } catch (Exception e10) {
            _throwAsIOE(e10, obj2);
        }
        return obj;
    }

    protected d(d dVar, f<?> fVar, i iVar) {
        super(dVar, fVar, iVar);
        this.f9736p = dVar.f9736p;
        this.f9737q = dVar.f9737q;
        this.f9738r = j.c(iVar);
    }

    protected d(d dVar, n nVar) {
        super(dVar, nVar);
        this.f9736p = dVar.f9736p;
        this.f9737q = dVar.f9737q;
        this.f9738r = dVar.f9738r;
    }

    protected d(d dVar) {
        super(dVar);
        c cVar = dVar.f9736p;
        this.f9736p = cVar;
        Field q10 = cVar.b();
        if (q10 != null) {
            this.f9737q = q10;
            this.f9738r = dVar.f9738r;
            return;
        }
        throw new IllegalArgumentException("Missing field (broken JDK (de)serialization?)");
    }
}
