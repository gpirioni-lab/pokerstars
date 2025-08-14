package com.fasterxml.jackson.databind.deser.impl;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.deser.SettableBeanProperty;
import com.fasterxml.jackson.databind.deser.ValueInstantiator;
import com.fasterxml.jackson.databind.deser.std.StdValueInstantiator;
import com.fasterxml.jackson.databind.introspect.AnnotationMap;
import com.fasterxml.jackson.databind.introspect.a;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.g;
import com.fasterxml.jackson.databind.introspect.h;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class CreatorCollector {

    /* renamed from: j  reason: collision with root package name */
    protected static final String[] f9685j = {StyleConstants.SystemFontNames.DEFAULT, "from-String", "from-int", "from-long", "from-double", "from-boolean", "delegate", "property-based"};

    /* renamed from: a  reason: collision with root package name */
    protected final b f9686a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f9687b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f9688c;

    /* renamed from: d  reason: collision with root package name */
    protected final h[] f9689d = new h[9];

    /* renamed from: e  reason: collision with root package name */
    protected int f9690e = 0;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f9691f = false;

    /* renamed from: g  reason: collision with root package name */
    protected SettableBeanProperty[] f9692g;

    /* renamed from: h  reason: collision with root package name */
    protected SettableBeanProperty[] f9693h;

    /* renamed from: i  reason: collision with root package name */
    protected SettableBeanProperty[] f9694i;

    protected static final class StdTypeConstructor extends h {
        private static final long serialVersionUID = 1;

        /* renamed from: d  reason: collision with root package name */
        private final h f9695d;

        /* renamed from: e  reason: collision with root package name */
        private final int f9696e;

        public StdTypeConstructor(h hVar, int i10) {
            super(hVar, (AnnotationMap[]) null);
            this.f9695d = hVar;
            this.f9696e = i10;
        }

        public static h z(h hVar) {
            if (hVar != null) {
                Class<?> k10 = hVar.k();
                if (k10 == List.class || k10 == ArrayList.class) {
                    return new StdTypeConstructor(hVar, 1);
                }
                if (k10 == LinkedHashMap.class) {
                    return new StdTypeConstructor(hVar, 3);
                }
                if (k10 == HashMap.class) {
                    return new StdTypeConstructor(hVar, 2);
                }
            }
            return hVar;
        }

        /* access modifiers changed from: protected */
        public final Object _construct() {
            int i10 = this.f9696e;
            if (i10 == 1) {
                return new ArrayList();
            }
            if (i10 == 2) {
                return new HashMap();
            }
            if (i10 == 3) {
                return new LinkedHashMap();
            }
            throw new IllegalStateException("Unknown type " + this.f9696e);
        }

        public AnnotatedElement b() {
            return this.f9695d.b();
        }

        public String d() {
            return this.f9695d.d();
        }

        public Class<?> e() {
            return this.f9695d.e();
        }

        public boolean equals(Object obj) {
            return obj == this;
        }

        public JavaType f() {
            return this.f9695d.f();
        }

        public int hashCode() {
            return this.f9695d.hashCode();
        }

        public Class<?> k() {
            return this.f9695d.k();
        }

        public Member m() {
            return this.f9695d.m();
        }

        public Object n(Object obj) throws UnsupportedOperationException, IllegalArgumentException {
            throw new UnsupportedOperationException();
        }

        public void o(Object obj, Object obj2) throws UnsupportedOperationException, IllegalArgumentException {
            throw new UnsupportedOperationException();
        }

        public a p(AnnotationMap annotationMap) {
            throw new UnsupportedOperationException();
        }

        public Object q() throws Exception {
            return _construct();
        }

        public Object r(Object[] objArr) throws Exception {
            return _construct();
        }

        public Object s(Object obj) throws Exception {
            return _construct();
        }

        public String toString() {
            return this.f9695d.toString();
        }

        public int v() {
            return this.f9695d.v();
        }

        public JavaType w(int i10) {
            return this.f9695d.w(i10);
        }

        public Class<?> x(int i10) {
            return this.f9695d.x(i10);
        }
    }

    public CreatorCollector(b bVar, e<?> eVar) {
        this.f9686a = bVar;
        this.f9687b = eVar.b();
        this.f9688c = eVar.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
    }

    private JavaType _computeDelegateType(DeserializationContext deserializationContext, h hVar, SettableBeanProperty[] settableBeanPropertyArr) throws JsonMappingException {
        if (!this.f9691f || hVar == null) {
            return null;
        }
        int i10 = 0;
        if (settableBeanPropertyArr != null) {
            int length = settableBeanPropertyArr.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    break;
                } else if (settableBeanPropertyArr[i11] == null) {
                    i10 = i11;
                    break;
                } else {
                    i11++;
                }
            }
        }
        DeserializationConfig C = deserializationContext.d();
        JavaType w10 = hVar.w(i10);
        AnnotationIntrospector g10 = C.g();
        if (g10 == null) {
            return w10;
        }
        g t10 = hVar.t(i10);
        Object j10 = g10.j(t10);
        if (j10 != null) {
            return w10.U(deserializationContext.p(t10, j10));
        }
        return g10.m0(C, t10, w10);
    }

    private <T extends d> T _fixAccess(T t10) {
        if (t10 != null && this.f9687b) {
            ClassUtil.c((Member) t10.b(), this.f9688c);
        }
        return t10;
    }

    /* access modifiers changed from: protected */
    public boolean _isEnumValueOf(h hVar) {
        if (!hVar.k().isEnum() || !"valueOf".equals(hVar.d())) {
            return false;
        }
        return true;
    }

    public void a(h hVar, boolean z10) {
        m(hVar, 5, z10);
    }

    public void b(h hVar, boolean z10, SettableBeanProperty[] settableBeanPropertyArr, int i10) {
        if (hVar.w(i10).A()) {
            if (m(hVar, 8, z10)) {
                this.f9693h = settableBeanPropertyArr;
            }
        } else if (m(hVar, 6, z10)) {
            this.f9692g = settableBeanPropertyArr;
        }
    }

    public void c(h hVar, boolean z10) {
        m(hVar, 4, z10);
    }

    public void d(h hVar, boolean z10) {
        m(hVar, 2, z10);
    }

    public void e(h hVar, boolean z10) {
        m(hVar, 3, z10);
    }

    public void f(h hVar, boolean z10, SettableBeanProperty[] settableBeanPropertyArr) {
        Integer num;
        if (m(hVar, 7, z10)) {
            if (settableBeanPropertyArr.length > 1) {
                HashMap hashMap = new HashMap();
                int length = settableBeanPropertyArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    String name = settableBeanPropertyArr[i10].getName();
                    if ((!name.isEmpty() || settableBeanPropertyArr[i10].o() == null) && (num = (Integer) hashMap.put(name, Integer.valueOf(i10))) != null) {
                        throw new IllegalArgumentException(String.format("Duplicate creator property \"%s\" (index %s vs %d) for type %s ", new Object[]{name, num, Integer.valueOf(i10), ClassUtil.Q(this.f9686a.s())}));
                    }
                }
            }
            this.f9694i = settableBeanPropertyArr;
        }
    }

    public void g(h hVar, boolean z10) {
        m(hVar, 1, z10);
    }

    public ValueInstantiator h(DeserializationContext deserializationContext) throws JsonMappingException {
        DeserializationConfig C = deserializationContext.d();
        JavaType _computeDelegateType = _computeDelegateType(deserializationContext, this.f9689d[6], this.f9692g);
        JavaType _computeDelegateType2 = _computeDelegateType(deserializationContext, this.f9689d[8], this.f9693h);
        JavaType z10 = this.f9686a.z();
        h z11 = StdTypeConstructor.z(this.f9689d[0]);
        StdValueInstantiator stdValueInstantiator = new StdValueInstantiator(C, z10);
        h[] hVarArr = this.f9689d;
        stdValueInstantiator.H(z11, hVarArr[6], _computeDelegateType, this.f9692g, hVarArr[7], this.f9694i);
        stdValueInstantiator.C(this.f9689d[8], _computeDelegateType2, this.f9693h);
        stdValueInstantiator.I(this.f9689d[1]);
        stdValueInstantiator.F(this.f9689d[2]);
        stdValueInstantiator.G(this.f9689d[3]);
        stdValueInstantiator.E(this.f9689d[4]);
        stdValueInstantiator.D(this.f9689d[5]);
        return stdValueInstantiator;
    }

    public boolean i() {
        return this.f9689d[0] != null;
    }

    public boolean j() {
        return this.f9689d[6] != null;
    }

    public boolean k() {
        return this.f9689d[7] != null;
    }

    public void l(h hVar) {
        this.f9689d[0] = (h) _fixAccess(hVar);
    }

    /* access modifiers changed from: protected */
    public boolean m(h hVar, int i10, boolean z10) {
        boolean z11;
        String str;
        int i11 = 1 << i10;
        this.f9691f = true;
        h hVar2 = this.f9689d[i10];
        if (hVar2 != null) {
            if ((this.f9690e & i11) == 0) {
                z11 = !z10;
            } else if (!z10) {
                return false;
            } else {
                z11 = true;
            }
            if (z11 && hVar2.getClass() == hVar.getClass()) {
                Class<?> x10 = hVar2.x(0);
                Class<?> x11 = hVar.x(0);
                if (x10 == x11) {
                    if (_isEnumValueOf(hVar)) {
                        return false;
                    }
                    if (!_isEnumValueOf(hVar2)) {
                        Object[] objArr = new Object[4];
                        objArr[0] = f9685j[i10];
                        if (z10) {
                            str = "explicitly marked";
                        } else {
                            str = "implicitly discovered";
                        }
                        objArr[1] = str;
                        objArr[2] = hVar2;
                        objArr[3] = hVar;
                        throw new IllegalArgumentException(String.format("Conflicting %s creators: already had %s creator %s, encountered another: %s", objArr));
                    }
                } else if (x11.isAssignableFrom(x10)) {
                    return false;
                }
            }
        }
        if (z10) {
            this.f9690e |= i11;
        }
        this.f9689d[i10] = (h) _fixAccess(hVar);
        return true;
    }
}
