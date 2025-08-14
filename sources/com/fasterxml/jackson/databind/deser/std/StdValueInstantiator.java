package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import r6.a;

@a
public class StdValueInstantiator extends ValueInstantiator implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final String f9894a;

    /* renamed from: b  reason: collision with root package name */
    protected final Class<?> f9895b;

    /* renamed from: c  reason: collision with root package name */
    protected h f9896c;

    /* renamed from: d  reason: collision with root package name */
    protected h f9897d;

    /* renamed from: e  reason: collision with root package name */
    protected SettableBeanProperty[] f9898e;

    /* renamed from: f  reason: collision with root package name */
    protected JavaType f9899f;

    /* renamed from: g  reason: collision with root package name */
    protected h f9900g;

    /* renamed from: h  reason: collision with root package name */
    protected SettableBeanProperty[] f9901h;

    /* renamed from: i  reason: collision with root package name */
    protected JavaType f9902i;

    /* renamed from: j  reason: collision with root package name */
    protected h f9903j;

    /* renamed from: k  reason: collision with root package name */
    protected SettableBeanProperty[] f9904k;

    /* renamed from: l  reason: collision with root package name */
    protected h f9905l;

    /* renamed from: m  reason: collision with root package name */
    protected h f9906m;

    /* renamed from: n  reason: collision with root package name */
    protected h f9907n;

    /* renamed from: o  reason: collision with root package name */
    protected h f9908o;

    /* renamed from: p  reason: collision with root package name */
    protected h f9909p;

    /* renamed from: q  reason: collision with root package name */
    protected g f9910q;

    public StdValueInstantiator(DeserializationConfig deserializationConfig, JavaType javaType) {
        String str;
        Class cls;
        if (javaType == null) {
            str = "UNKNOWN TYPE";
        } else {
            str = javaType.toString();
        }
        this.f9894a = str;
        if (javaType == null) {
            cls = Object.class;
        } else {
            cls = javaType.p();
        }
        this.f9895b = cls;
    }

    private Object _createUsingDelegate(h hVar, SettableBeanProperty[] settableBeanPropertyArr, DeserializationContext deserializationContext, Object obj) throws IOException {
        if (hVar == null) {
            throw new IllegalStateException("No delegate constructor for " + J());
        } else if (settableBeanPropertyArr == null) {
            try {
                return hVar.s(obj);
            } catch (Throwable th2) {
                throw K(deserializationContext, th2);
            }
        } else {
            int length = settableBeanPropertyArr.length;
            Object[] objArr = new Object[length];
            for (int i10 = 0; i10 < length; i10++) {
                SettableBeanProperty settableBeanProperty = settableBeanPropertyArr[i10];
                if (settableBeanProperty == null) {
                    objArr[i10] = obj;
                } else {
                    objArr[i10] = deserializationContext.t(settableBeanProperty.o(), settableBeanProperty, (Object) null);
                }
            }
            return hVar.r(objArr);
        }
    }

    public g A() {
        return this.f9910q;
    }

    public Class<?> B() {
        return this.f9895b;
    }

    public void C(h hVar, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr) {
        this.f9903j = hVar;
        this.f9902i = javaType;
        this.f9904k = settableBeanPropertyArr;
    }

    public void D(h hVar) {
        this.f9909p = hVar;
    }

    public void E(h hVar) {
        this.f9908o = hVar;
    }

    public void F(h hVar) {
        this.f9906m = hVar;
    }

    public void G(h hVar) {
        this.f9907n = hVar;
    }

    public void H(h hVar, h hVar2, JavaType javaType, SettableBeanProperty[] settableBeanPropertyArr, h hVar3, SettableBeanProperty[] settableBeanPropertyArr2) {
        this.f9896c = hVar;
        this.f9900g = hVar2;
        this.f9899f = javaType;
        this.f9901h = settableBeanPropertyArr;
        this.f9897d = hVar3;
        this.f9898e = settableBeanPropertyArr2;
    }

    public void I(h hVar) {
        this.f9905l = hVar;
    }

    public String J() {
        return this.f9894a;
    }

    /* access modifiers changed from: protected */
    public JsonMappingException K(DeserializationContext deserializationContext, Throwable th2) {
        Throwable cause;
        if (((th2 instanceof ExceptionInInitializerError) || (th2 instanceof InvocationTargetException)) && (cause = th2.getCause()) != null) {
            th2 = cause;
        }
        return L(deserializationContext, th2);
    }

    /* access modifiers changed from: protected */
    public JsonMappingException L(DeserializationContext deserializationContext, Throwable th2) {
        if (th2 instanceof JsonMappingException) {
            return (JsonMappingException) th2;
        }
        return deserializationContext.Y(B(), th2);
    }

    public boolean a() {
        return this.f9909p != null;
    }

    public boolean b() {
        return this.f9908o != null;
    }

    public boolean c() {
        return this.f9906m != null;
    }

    public boolean d() {
        return this.f9907n != null;
    }

    public boolean e() {
        return this.f9897d != null;
    }

    public boolean f() {
        return this.f9905l != null;
    }

    public boolean g() {
        return this.f9902i != null;
    }

    public boolean h() {
        return this.f9896c != null;
    }

    public boolean i() {
        return this.f9899f != null;
    }

    public boolean j() {
        if (h() || i() || g() || e() || f() || c() || d() || b() || a()) {
            return true;
        }
        return false;
    }

    public Object k(DeserializationContext deserializationContext, boolean z10) throws IOException {
        if (this.f9909p == null) {
            return super.k(deserializationContext, z10);
        }
        Boolean valueOf = Boolean.valueOf(z10);
        try {
            return this.f9909p.s(valueOf);
        } catch (Throwable th2) {
            return deserializationContext.K(this.f9909p.k(), valueOf, K(deserializationContext, th2));
        }
    }

    public Object l(DeserializationContext deserializationContext, double d10) throws IOException {
        if (this.f9908o == null) {
            return super.l(deserializationContext, d10);
        }
        Double valueOf = Double.valueOf(d10);
        try {
            return this.f9908o.s(valueOf);
        } catch (Throwable th2) {
            return deserializationContext.K(this.f9908o.k(), valueOf, K(deserializationContext, th2));
        }
    }

    public Object m(DeserializationContext deserializationContext, int i10) throws IOException {
        if (this.f9906m != null) {
            Integer valueOf = Integer.valueOf(i10);
            try {
                return this.f9906m.s(valueOf);
            } catch (Throwable th2) {
                return deserializationContext.K(this.f9906m.k(), valueOf, K(deserializationContext, th2));
            }
        } else if (this.f9907n == null) {
            return super.m(deserializationContext, i10);
        } else {
            Long valueOf2 = Long.valueOf((long) i10);
            try {
                return this.f9907n.s(valueOf2);
            } catch (Throwable th3) {
                return deserializationContext.K(this.f9907n.k(), valueOf2, K(deserializationContext, th3));
            }
        }
    }

    public Object n(DeserializationContext deserializationContext, long j10) throws IOException {
        if (this.f9907n == null) {
            return super.n(deserializationContext, j10);
        }
        Long valueOf = Long.valueOf(j10);
        try {
            return this.f9907n.s(valueOf);
        } catch (Throwable th2) {
            return deserializationContext.K(this.f9907n.k(), valueOf, K(deserializationContext, th2));
        }
    }

    public Object p(DeserializationContext deserializationContext, Object[] objArr) throws IOException {
        h hVar = this.f9897d;
        if (hVar == null) {
            return super.p(deserializationContext, objArr);
        }
        try {
            return hVar.r(objArr);
        } catch (Exception e10) {
            return deserializationContext.K(this.f9895b, objArr, K(deserializationContext, e10));
        }
    }

    public Object q(DeserializationContext deserializationContext, String str) throws IOException {
        h hVar = this.f9905l;
        if (hVar == null) {
            return _createFromStringFallbacks(deserializationContext, str);
        }
        try {
            return hVar.s(str);
        } catch (Throwable th2) {
            return deserializationContext.K(this.f9905l.k(), str, K(deserializationContext, th2));
        }
    }

    public Object r(DeserializationContext deserializationContext, Object obj) throws IOException {
        h hVar = this.f9903j;
        if (hVar != null || this.f9900g == null) {
            return _createUsingDelegate(hVar, this.f9904k, deserializationContext, obj);
        }
        return t(deserializationContext, obj);
    }

    public Object s(DeserializationContext deserializationContext) throws IOException {
        h hVar = this.f9896c;
        if (hVar == null) {
            return super.s(deserializationContext);
        }
        try {
            return hVar.q();
        } catch (Exception e10) {
            return deserializationContext.K(this.f9895b, (Object) null, K(deserializationContext, e10));
        }
    }

    public Object t(DeserializationContext deserializationContext, Object obj) throws IOException {
        h hVar;
        h hVar2 = this.f9900g;
        if (hVar2 != null || (hVar = this.f9903j) == null) {
            return _createUsingDelegate(hVar2, this.f9901h, deserializationContext, obj);
        }
        return _createUsingDelegate(hVar, this.f9904k, deserializationContext, obj);
    }

    public h u() {
        return this.f9903j;
    }

    public JavaType v(DeserializationConfig deserializationConfig) {
        return this.f9902i;
    }

    public h w() {
        return this.f9896c;
    }

    public h x() {
        return this.f9900g;
    }

    public JavaType y(DeserializationConfig deserializationConfig) {
        return this.f9899f;
    }

    public SettableBeanProperty[] z(DeserializationConfig deserializationConfig) {
        return this.f9898e;
    }
}
