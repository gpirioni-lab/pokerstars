package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.introspect.AnnotationMap;
import com.fasterxml.jackson.databind.introspect.b;
import com.fasterxml.jackson.databind.introspect.q;
import com.fasterxml.jackson.databind.jsontype.c;
import com.fasterxml.jackson.databind.util.ClassUtil;
import java.io.IOException;
import java.lang.reflect.Constructor;

public final class e extends SettableBeanProperty.Delegating {
    private static final long serialVersionUID = 1;

    /* renamed from: q  reason: collision with root package name */
    protected final transient Constructor<?> f9739q;

    /* renamed from: r  reason: collision with root package name */
    protected b f9740r;

    public e(SettableBeanProperty settableBeanProperty, Constructor<?> constructor) {
        super(settableBeanProperty);
        this.f9739q = constructor;
    }

    /* access modifiers changed from: protected */
    public SettableBeanProperty I(SettableBeanProperty settableBeanProperty) {
        if (settableBeanProperty == this.f9666p) {
            return this;
        }
        return new e(settableBeanProperty, this.f9739q);
    }

    public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        Object obj2;
        Object obj3;
        if (jsonParser.W() == h.VALUE_NULL) {
            obj2 = this.f9659h.b(deserializationContext);
        } else {
            c cVar = this.f9660i;
            if (cVar != null) {
                obj2 = this.f9659h.f(jsonParser, deserializationContext, cVar);
            } else {
                try {
                    obj3 = this.f9739q.newInstance(new Object[]{obj});
                } catch (Exception e10) {
                    ClassUtil.f0(e10, String.format("Failed to instantiate class %s, problem: %s", new Object[]{this.f9739q.getDeclaringClass().getName(), e10.getMessage()}));
                    obj3 = null;
                }
                this.f9659h.e(jsonParser, deserializationContext, obj3);
                obj2 = obj3;
            }
        }
        y(obj, obj2);
    }

    public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        return z(obj, h(jsonParser, deserializationContext));
    }

    /* access modifiers changed from: package-private */
    public Object readResolve() {
        return new e((SettableBeanProperty) this, this.f9740r);
    }

    /* access modifiers changed from: package-private */
    public Object writeReplace() {
        if (this.f9740r == null) {
            return new e((SettableBeanProperty) this, new b((q) null, this.f9739q, (AnnotationMap) null, (AnnotationMap[]) null));
        }
        return this;
    }

    protected e(SettableBeanProperty settableBeanProperty, b bVar) {
        super(settableBeanProperty);
        Constructor<?> constructor;
        this.f9740r = bVar;
        if (bVar == null) {
            constructor = null;
        } else {
            constructor = bVar.b();
        }
        this.f9739q = constructor;
        if (constructor == null) {
            throw new IllegalArgumentException("Missing constructor (broken JDK (de)serialization?)");
        }
    }
}
