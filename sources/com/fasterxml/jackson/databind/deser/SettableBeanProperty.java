package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.impl.c;
import com.fasterxml.jackson.databind.f;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.j;
import com.fasterxml.jackson.databind.introspect.l;
import com.fasterxml.jackson.databind.introspect.o;
import com.fasterxml.jackson.databind.m;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.b;
import com.fasterxml.jackson.databind.util.s;
import java.io.IOException;

public abstract class SettableBeanProperty extends l {

    /* renamed from: o  reason: collision with root package name */
    protected static final f<Object> f9654o = new c("No _valueDeserializer assigned");

    /* renamed from: d  reason: collision with root package name */
    protected final n f9655d;

    /* renamed from: e  reason: collision with root package name */
    protected final JavaType f9656e;

    /* renamed from: f  reason: collision with root package name */
    protected final n f9657f;

    /* renamed from: g  reason: collision with root package name */
    protected final transient b f9658g;

    /* renamed from: h  reason: collision with root package name */
    protected final f<Object> f9659h;

    /* renamed from: i  reason: collision with root package name */
    protected final com.fasterxml.jackson.databind.jsontype.c f9660i;

    /* renamed from: j  reason: collision with root package name */
    protected final i f9661j;

    /* renamed from: k  reason: collision with root package name */
    protected String f9662k;

    /* renamed from: l  reason: collision with root package name */
    protected o f9663l;

    /* renamed from: m  reason: collision with root package name */
    protected s f9664m;

    /* renamed from: n  reason: collision with root package name */
    protected int f9665n;

    public static abstract class Delegating extends SettableBeanProperty {

        /* renamed from: p  reason: collision with root package name */
        protected final SettableBeanProperty f9666p;

        protected Delegating(SettableBeanProperty settableBeanProperty) {
            super(settableBeanProperty);
            this.f9666p = settableBeanProperty;
        }

        public boolean D(Class<?> cls) {
            return this.f9666p.D(cls);
        }

        public SettableBeanProperty E(n nVar) {
            return _with(this.f9666p.E(nVar));
        }

        public SettableBeanProperty F(i iVar) {
            return _with(this.f9666p.F(iVar));
        }

        public SettableBeanProperty H(f<?> fVar) {
            return _with(this.f9666p.H(fVar));
        }

        /* access modifiers changed from: protected */
        public abstract SettableBeanProperty I(SettableBeanProperty settableBeanProperty);

        /* access modifiers changed from: protected */
        public SettableBeanProperty _with(SettableBeanProperty settableBeanProperty) {
            if (settableBeanProperty == this.f9666p) {
                return this;
            }
            return I(settableBeanProperty);
        }

        public d a() {
            return this.f9666p.a();
        }

        public void f(int i10) {
            this.f9666p.f(i10);
        }

        public void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
            this.f9666p.i(jsonParser, deserializationContext, obj);
        }

        public Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
            return this.f9666p.j(jsonParser, deserializationContext, obj);
        }

        public void l(DeserializationConfig deserializationConfig) {
            this.f9666p.l(deserializationConfig);
        }

        public int m() {
            return this.f9666p.m();
        }

        /* access modifiers changed from: protected */
        public Class<?> n() {
            return this.f9666p.n();
        }

        public Object o() {
            return this.f9666p.o();
        }

        public String p() {
            return this.f9666p.p();
        }

        public o q() {
            return this.f9666p.q();
        }

        public f<Object> r() {
            return this.f9666p.r();
        }

        public com.fasterxml.jackson.databind.jsontype.c s() {
            return this.f9666p.s();
        }

        public boolean t() {
            return this.f9666p.t();
        }

        public boolean u() {
            return this.f9666p.u();
        }

        public boolean v() {
            return this.f9666p.v();
        }

        public void y(Object obj, Object obj2) throws IOException {
            this.f9666p.y(obj, obj2);
        }

        public Object z(Object obj, Object obj2) throws IOException {
            return this.f9666p.z(obj, obj2);
        }
    }

    protected SettableBeanProperty(j jVar, JavaType javaType, com.fasterxml.jackson.databind.jsontype.c cVar, b bVar) {
        this(jVar.d(), javaType, jVar.D(), cVar, bVar, jVar.getMetadata());
    }

    public void A(String str) {
        this.f9662k = str;
    }

    public void B(o oVar) {
        this.f9663l = oVar;
    }

    public void C(Class<?>[] clsArr) {
        if (clsArr == null) {
            this.f9664m = null;
        } else {
            this.f9664m = s.a(clsArr);
        }
    }

    public boolean D(Class<?> cls) {
        s sVar = this.f9664m;
        return sVar == null || sVar.b(cls);
    }

    public abstract SettableBeanProperty E(n nVar);

    public abstract SettableBeanProperty F(i iVar);

    public SettableBeanProperty G(String str) {
        n nVar;
        n nVar2 = this.f9655d;
        if (nVar2 == null) {
            nVar = new n(str);
        } else {
            nVar = nVar2.j(str);
        }
        if (nVar == this.f9655d) {
            return this;
        }
        return E(nVar);
    }

    public abstract SettableBeanProperty H(f<?> fVar);

    /* access modifiers changed from: protected */
    public void _throwAsIOE(JsonParser jsonParser, Exception exc, Object obj) throws IOException {
        if (exc instanceof IllegalArgumentException) {
            String d10 = ClassUtil.d(obj);
            StringBuilder sb2 = new StringBuilder("Problem deserializing property '");
            sb2.append(getName());
            sb2.append("' (expected type: ");
            sb2.append(getType());
            sb2.append("; actual type: ");
            sb2.append(d10);
            sb2.append(")");
            String k10 = ClassUtil.k(exc);
            if (k10 != null) {
                sb2.append(", problem: ");
                sb2.append(k10);
            } else {
                sb2.append(" (no error message provided)");
            }
            throw JsonMappingException.h(jsonParser, sb2.toString(), exc);
        }
        _throwAsIOE(jsonParser, exc);
    }

    public abstract d a();

    public n d() {
        return this.f9655d;
    }

    public void f(int i10) {
        if (this.f9665n == -1) {
            this.f9665n = i10;
            return;
        }
        throw new IllegalStateException("Property '" + getName() + "' already had index (" + this.f9665n + "), trying to assign " + i10);
    }

    public final String getName() {
        return this.f9655d.c();
    }

    public JavaType getType() {
        return this.f9656e;
    }

    public final Object h(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.l1(h.VALUE_NULL)) {
            return this.f9661j.b(deserializationContext);
        }
        com.fasterxml.jackson.databind.jsontype.c cVar = this.f9660i;
        if (cVar != null) {
            return this.f9659h.f(jsonParser, deserializationContext, cVar);
        }
        Object d10 = this.f9659h.d(jsonParser, deserializationContext);
        if (d10 == null) {
            return this.f9661j.b(deserializationContext);
        }
        return d10;
    }

    public abstract void i(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException;

    public abstract Object j(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException;

    public final Object k(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (!jsonParser.l1(h.VALUE_NULL)) {
            if (this.f9660i != null) {
                deserializationContext.i(getType(), String.format("Cannot merge polymorphic property '%s'", new Object[]{getName()}));
            }
            Object e10 = this.f9659h.e(jsonParser, deserializationContext, obj);
            if (e10 != null) {
                return e10;
            }
            if (com.fasterxml.jackson.databind.deser.impl.j.c(this.f9661j)) {
                return obj;
            }
            return this.f9661j.b(deserializationContext);
        } else if (com.fasterxml.jackson.databind.deser.impl.j.c(this.f9661j)) {
            return obj;
        } else {
            return this.f9661j.b(deserializationContext);
        }
    }

    public void l(DeserializationConfig deserializationConfig) {
    }

    public int m() {
        throw new IllegalStateException(String.format("Internal error: no creator index for property '%s' (of type %s)", new Object[]{getName(), getClass().getName()}));
    }

    /* access modifiers changed from: protected */
    public Class<?> n() {
        return a().k();
    }

    public Object o() {
        return null;
    }

    public String p() {
        return this.f9662k;
    }

    public o q() {
        return this.f9663l;
    }

    public f<Object> r() {
        f<Object> fVar = this.f9659h;
        if (fVar == f9654o) {
            return null;
        }
        return fVar;
    }

    public com.fasterxml.jackson.databind.jsontype.c s() {
        return this.f9660i;
    }

    public boolean t() {
        f<Object> fVar = this.f9659h;
        return (fVar == null || fVar == f9654o) ? false : true;
    }

    public String toString() {
        return "[property '" + getName() + "']";
    }

    public boolean u() {
        return this.f9660i != null;
    }

    public boolean v() {
        return this.f9664m != null;
    }

    public boolean w() {
        return false;
    }

    public void x() {
    }

    public abstract void y(Object obj, Object obj2) throws IOException;

    public abstract Object z(Object obj, Object obj2) throws IOException;

    protected SettableBeanProperty(n nVar, JavaType javaType, n nVar2, com.fasterxml.jackson.databind.jsontype.c cVar, b bVar, m mVar) {
        super(mVar);
        this.f9665n = -1;
        if (nVar == null) {
            this.f9655d = n.f10199e;
        } else {
            this.f9655d = nVar.g();
        }
        this.f9656e = javaType;
        this.f9657f = nVar2;
        this.f9658g = bVar;
        this.f9664m = null;
        this.f9660i = cVar != null ? cVar.g(this) : cVar;
        f<Object> fVar = f9654o;
        this.f9659h = fVar;
        this.f9661j = fVar;
    }

    /* access modifiers changed from: protected */
    public IOException _throwAsIOE(JsonParser jsonParser, Exception exc) throws IOException {
        ClassUtil.b0(exc);
        ClassUtil.c0(exc);
        Throwable E = ClassUtil.E(exc);
        throw JsonMappingException.h(jsonParser, ClassUtil.k(E), E);
    }

    protected SettableBeanProperty(n nVar, JavaType javaType, m mVar, f<Object> fVar) {
        super(mVar);
        this.f9665n = -1;
        if (nVar == null) {
            this.f9655d = n.f10199e;
        } else {
            this.f9655d = nVar.g();
        }
        this.f9656e = javaType;
        this.f9657f = null;
        this.f9658g = null;
        this.f9664m = null;
        this.f9660i = null;
        this.f9659h = fVar;
        this.f9661j = fVar;
    }

    /* access modifiers changed from: protected */
    @Deprecated
    public IOException _throwAsIOE(Exception exc) throws IOException {
        return _throwAsIOE((JsonParser) null, exc);
    }

    /* access modifiers changed from: protected */
    public void _throwAsIOE(Exception exc, Object obj) throws IOException {
        _throwAsIOE((JsonParser) null, exc, obj);
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty) {
        super((l) settableBeanProperty);
        this.f9665n = -1;
        this.f9655d = settableBeanProperty.f9655d;
        this.f9656e = settableBeanProperty.f9656e;
        this.f9657f = settableBeanProperty.f9657f;
        this.f9658g = settableBeanProperty.f9658g;
        this.f9659h = settableBeanProperty.f9659h;
        this.f9660i = settableBeanProperty.f9660i;
        this.f9662k = settableBeanProperty.f9662k;
        this.f9665n = settableBeanProperty.f9665n;
        this.f9664m = settableBeanProperty.f9664m;
        this.f9661j = settableBeanProperty.f9661j;
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty, f<?> fVar, i iVar) {
        super((l) settableBeanProperty);
        this.f9665n = -1;
        this.f9655d = settableBeanProperty.f9655d;
        this.f9656e = settableBeanProperty.f9656e;
        this.f9657f = settableBeanProperty.f9657f;
        this.f9658g = settableBeanProperty.f9658g;
        this.f9660i = settableBeanProperty.f9660i;
        this.f9662k = settableBeanProperty.f9662k;
        this.f9665n = settableBeanProperty.f9665n;
        if (fVar == null) {
            this.f9659h = f9654o;
        } else {
            this.f9659h = fVar;
        }
        this.f9664m = settableBeanProperty.f9664m;
        this.f9661j = iVar == f9654o ? this.f9659h : iVar;
    }

    protected SettableBeanProperty(SettableBeanProperty settableBeanProperty, n nVar) {
        super((l) settableBeanProperty);
        this.f9665n = -1;
        this.f9655d = nVar;
        this.f9656e = settableBeanProperty.f9656e;
        this.f9657f = settableBeanProperty.f9657f;
        this.f9658g = settableBeanProperty.f9658g;
        this.f9659h = settableBeanProperty.f9659h;
        this.f9660i = settableBeanProperty.f9660i;
        this.f9662k = settableBeanProperty.f9662k;
        this.f9665n = settableBeanProperty.f9665n;
        this.f9664m = settableBeanProperty.f9664m;
        this.f9661j = settableBeanProperty.f9661j;
    }
}
