package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.b;
import com.fasterxml.jackson.databind.deser.impl.l;
import com.fasterxml.jackson.databind.deser.impl.v;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.introspect.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.n;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import r6.e;

public class BeanDeserializerBuilder {

    /* renamed from: a  reason: collision with root package name */
    protected final DeserializationConfig f9609a;

    /* renamed from: b  reason: collision with root package name */
    protected final DeserializationContext f9610b;

    /* renamed from: c  reason: collision with root package name */
    protected final b f9611c;

    /* renamed from: d  reason: collision with root package name */
    protected final Map<String, SettableBeanProperty> f9612d = new LinkedHashMap();

    /* renamed from: e  reason: collision with root package name */
    protected List<v> f9613e;

    /* renamed from: f  reason: collision with root package name */
    protected HashMap<String, SettableBeanProperty> f9614f;

    /* renamed from: g  reason: collision with root package name */
    protected HashSet<String> f9615g;

    /* renamed from: h  reason: collision with root package name */
    protected ValueInstantiator f9616h;

    /* renamed from: i  reason: collision with root package name */
    protected l f9617i;

    /* renamed from: j  reason: collision with root package name */
    protected SettableAnyProperty f9618j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f9619k;

    /* renamed from: l  reason: collision with root package name */
    protected e f9620l;

    /* renamed from: m  reason: collision with root package name */
    protected e.a f9621m;

    public BeanDeserializerBuilder(b bVar, DeserializationContext deserializationContext) {
        this.f9611c = bVar;
        this.f9610b = deserializationContext;
        this.f9609a = deserializationContext.d();
    }

    private static HashMap<String, SettableBeanProperty> _copy(HashMap<String, SettableBeanProperty> hashMap) {
        if (hashMap == null) {
            return null;
        }
        return new HashMap<>(hashMap);
    }

    /* access modifiers changed from: protected */
    public Map<String, List<n>> _collectAliases(Collection<SettableBeanProperty> collection) {
        AnnotationIntrospector g10 = this.f9609a.g();
        HashMap hashMap = null;
        if (g10 != null) {
            for (SettableBeanProperty next : collection) {
                List<n> C = g10.C(next.a());
                if (C != null && !C.isEmpty()) {
                    if (hashMap == null) {
                        hashMap = new HashMap();
                    }
                    hashMap.put(next.getName(), C);
                }
            }
        }
        if (hashMap == null) {
            return Collections.emptyMap();
        }
        return hashMap;
    }

    /* access modifiers changed from: protected */
    public void _fixAccess(Collection<SettableBeanProperty> collection) {
        for (SettableBeanProperty l10 : collection) {
            l10.l(this.f9609a);
        }
        SettableAnyProperty settableAnyProperty = this.f9618j;
        if (settableAnyProperty != null) {
            settableAnyProperty.c(this.f9609a);
        }
        com.fasterxml.jackson.databind.introspect.e eVar = this.f9620l;
        if (eVar != null) {
            eVar.i(this.f9609a.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
        }
    }

    public void a(String str, SettableBeanProperty settableBeanProperty) {
        if (this.f9614f == null) {
            this.f9614f = new HashMap<>(4);
        }
        settableBeanProperty.l(this.f9609a);
        this.f9614f.put(str, settableBeanProperty);
    }

    public void b(SettableBeanProperty settableBeanProperty) {
        f(settableBeanProperty);
    }

    public void c(String str) {
        if (this.f9615g == null) {
            this.f9615g = new HashSet<>();
        }
        this.f9615g.add(str);
    }

    public void d(n nVar, JavaType javaType, com.fasterxml.jackson.databind.util.b bVar, d dVar, Object obj) {
        boolean z10;
        if (this.f9613e == null) {
            this.f9613e = new ArrayList();
        }
        boolean b10 = this.f9609a.b();
        if (!b10 || !this.f9609a.C(j.OVERRIDE_PUBLIC_ACCESS_MODIFIERS)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (b10) {
            dVar.i(z10);
        }
        this.f9613e.add(new v(nVar, javaType, dVar, obj));
    }

    public void e(SettableBeanProperty settableBeanProperty, boolean z10) {
        this.f9612d.put(settableBeanProperty.getName(), settableBeanProperty);
    }

    public void f(SettableBeanProperty settableBeanProperty) {
        SettableBeanProperty put = this.f9612d.put(settableBeanProperty.getName(), settableBeanProperty);
        if (put != null && put != settableBeanProperty) {
            throw new IllegalArgumentException("Duplicate property '" + settableBeanProperty.getName() + "' for " + this.f9611c.z());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0045  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.f<?> g() {
        /*
            r13 = this;
            java.util.Map<java.lang.String, com.fasterxml.jackson.databind.deser.SettableBeanProperty> r0 = r13.f9612d
            java.util.Collection r0 = r0.values()
            r13._fixAccess(r0)
            com.fasterxml.jackson.databind.DeserializationConfig r1 = r13.f9609a
            com.fasterxml.jackson.databind.j r2 = com.fasterxml.jackson.databind.j.ACCEPT_CASE_INSENSITIVE_PROPERTIES
            boolean r1 = r1.C(r2)
            java.util.Map r2 = r13._collectAliases(r0)
            com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap r1 = com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.c(r0, r1, r2)
            r1.b()
            com.fasterxml.jackson.databind.DeserializationConfig r2 = r13.f9609a
            com.fasterxml.jackson.databind.j r3 = com.fasterxml.jackson.databind.j.DEFAULT_VIEW_INCLUSION
            boolean r2 = r2.C(r3)
            r3 = 1
            r2 = r2 ^ r3
            if (r2 != 0) goto L_0x0040
            java.util.Iterator r0 = r0.iterator()
        L_0x002c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L_0x0040
            java.lang.Object r4 = r0.next()
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r4 = (com.fasterxml.jackson.databind.deser.SettableBeanProperty) r4
            boolean r4 = r4.v()
            if (r4 == 0) goto L_0x002c
            r12 = 1
            goto L_0x0041
        L_0x0040:
            r12 = r2
        L_0x0041:
            com.fasterxml.jackson.databind.deser.impl.l r0 = r13.f9617i
            if (r0 == 0) goto L_0x0052
            com.fasterxml.jackson.databind.deser.impl.n r0 = new com.fasterxml.jackson.databind.deser.impl.n
            com.fasterxml.jackson.databind.deser.impl.l r2 = r13.f9617i
            com.fasterxml.jackson.databind.m r3 = com.fasterxml.jackson.databind.m.f10171h
            r0.<init>((com.fasterxml.jackson.databind.deser.impl.l) r2, (com.fasterxml.jackson.databind.m) r3)
            com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap r1 = r1.q(r0)
        L_0x0052:
            r8 = r1
            com.fasterxml.jackson.databind.deser.BeanDeserializer r0 = new com.fasterxml.jackson.databind.deser.BeanDeserializer
            com.fasterxml.jackson.databind.b r7 = r13.f9611c
            java.util.HashMap<java.lang.String, com.fasterxml.jackson.databind.deser.SettableBeanProperty> r9 = r13.f9614f
            java.util.HashSet<java.lang.String> r10 = r13.f9615g
            boolean r11 = r13.f9619k
            r5 = r0
            r6 = r13
            r5.<init>(r6, r7, r8, r9, r10, r11, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder.g():com.fasterxml.jackson.databind.f");
    }

    public AbstractDeserializer h() {
        return new AbstractDeserializer(this, this.f9611c, this.f9614f, this.f9612d);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00b5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.fasterxml.jackson.databind.f<?> i(com.fasterxml.jackson.databind.JavaType r14, java.lang.String r15) throws com.fasterxml.jackson.databind.JsonMappingException {
        /*
            r13 = this;
            com.fasterxml.jackson.databind.introspect.e r0 = r13.f9620l
            r1 = 0
            r2 = 2
            r3 = 1
            if (r0 != 0) goto L_0x002f
            boolean r0 = r15.isEmpty()
            if (r0 != 0) goto L_0x0071
            com.fasterxml.jackson.databind.DeserializationContext r0 = r13.f9610b
            com.fasterxml.jackson.databind.b r4 = r13.f9611c
            com.fasterxml.jackson.databind.JavaType r4 = r4.z()
            java.lang.Object[] r2 = new java.lang.Object[r2]
            com.fasterxml.jackson.databind.b r5 = r13.f9611c
            java.lang.Class r5 = r5.s()
            java.lang.String r5 = r5.getName()
            r2[r1] = r5
            r2[r3] = r15
            java.lang.String r15 = "Builder class %s does not have build method (name: '%s')"
            java.lang.String r15 = java.lang.String.format(r15, r2)
            r0.i(r4, r15)
            goto L_0x0071
        L_0x002f:
            java.lang.Class r15 = r0.D()
            java.lang.Class r0 = r14.p()
            if (r15 == r0) goto L_0x0071
            boolean r4 = r15.isAssignableFrom(r0)
            if (r4 != 0) goto L_0x0071
            boolean r0 = r0.isAssignableFrom(r15)
            if (r0 != 0) goto L_0x0071
            com.fasterxml.jackson.databind.DeserializationContext r0 = r13.f9610b
            com.fasterxml.jackson.databind.b r4 = r13.f9611c
            com.fasterxml.jackson.databind.JavaType r4 = r4.z()
            r5 = 3
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.fasterxml.jackson.databind.introspect.e r6 = r13.f9620l
            java.lang.String r6 = r6.l()
            r5[r1] = r6
            java.lang.String r15 = r15.getName()
            r5[r3] = r15
            java.lang.Class r15 = r14.p()
            java.lang.String r15 = r15.getName()
            r5[r2] = r15
            java.lang.String r15 = "Build method '%s' has wrong return type (%s), not compatible with POJO type (%s)"
            java.lang.String r15 = java.lang.String.format(r15, r5)
            r0.i(r4, r15)
        L_0x0071:
            java.util.Map<java.lang.String, com.fasterxml.jackson.databind.deser.SettableBeanProperty> r15 = r13.f9612d
            java.util.Collection r15 = r15.values()
            r13._fixAccess(r15)
            com.fasterxml.jackson.databind.DeserializationConfig r0 = r13.f9609a
            com.fasterxml.jackson.databind.j r1 = com.fasterxml.jackson.databind.j.ACCEPT_CASE_INSENSITIVE_PROPERTIES
            boolean r0 = r0.C(r1)
            java.util.Map r1 = r13._collectAliases(r15)
            com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap r0 = com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap.c(r15, r0, r1)
            r0.b()
            com.fasterxml.jackson.databind.DeserializationConfig r1 = r13.f9609a
            com.fasterxml.jackson.databind.j r2 = com.fasterxml.jackson.databind.j.DEFAULT_VIEW_INCLUSION
            boolean r1 = r1.C(r2)
            r1 = r1 ^ r3
            if (r1 != 0) goto L_0x00b0
            java.util.Iterator r15 = r15.iterator()
        L_0x009c:
            boolean r2 = r15.hasNext()
            if (r2 == 0) goto L_0x00b0
            java.lang.Object r2 = r15.next()
            com.fasterxml.jackson.databind.deser.SettableBeanProperty r2 = (com.fasterxml.jackson.databind.deser.SettableBeanProperty) r2
            boolean r2 = r2.v()
            if (r2 == 0) goto L_0x009c
            r12 = 1
            goto L_0x00b1
        L_0x00b0:
            r12 = r1
        L_0x00b1:
            com.fasterxml.jackson.databind.deser.impl.l r15 = r13.f9617i
            if (r15 == 0) goto L_0x00c2
            com.fasterxml.jackson.databind.deser.impl.n r15 = new com.fasterxml.jackson.databind.deser.impl.n
            com.fasterxml.jackson.databind.deser.impl.l r1 = r13.f9617i
            com.fasterxml.jackson.databind.m r2 = com.fasterxml.jackson.databind.m.f10171h
            r15.<init>((com.fasterxml.jackson.databind.deser.impl.l) r1, (com.fasterxml.jackson.databind.m) r2)
            com.fasterxml.jackson.databind.deser.impl.BeanPropertyMap r0 = r0.q(r15)
        L_0x00c2:
            r8 = r0
            com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer r15 = new com.fasterxml.jackson.databind.deser.BuilderBasedDeserializer
            com.fasterxml.jackson.databind.b r6 = r13.f9611c
            java.util.HashMap<java.lang.String, com.fasterxml.jackson.databind.deser.SettableBeanProperty> r9 = r13.f9614f
            java.util.HashSet<java.lang.String> r10 = r13.f9615g
            boolean r11 = r13.f9619k
            r4 = r15
            r5 = r13
            r7 = r14
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fasterxml.jackson.databind.deser.BeanDeserializerBuilder.i(com.fasterxml.jackson.databind.JavaType, java.lang.String):com.fasterxml.jackson.databind.f");
    }

    public SettableBeanProperty j(n nVar) {
        return this.f9612d.get(nVar.c());
    }

    public SettableAnyProperty k() {
        return this.f9618j;
    }

    public com.fasterxml.jackson.databind.introspect.e l() {
        return this.f9620l;
    }

    public List<v> m() {
        return this.f9613e;
    }

    public l n() {
        return this.f9617i;
    }

    public ValueInstantiator o() {
        return this.f9616h;
    }

    public boolean p(String str) {
        HashSet<String> hashSet = this.f9615g;
        return hashSet != null && hashSet.contains(str);
    }

    public void q(SettableAnyProperty settableAnyProperty) {
        if (this.f9618j == null || settableAnyProperty == null) {
            this.f9618j = settableAnyProperty;
            return;
        }
        throw new IllegalStateException("_anySetter already set to non-null");
    }

    public void r(boolean z10) {
        this.f9619k = z10;
    }

    public void s(l lVar) {
        this.f9617i = lVar;
    }

    public void t(com.fasterxml.jackson.databind.introspect.e eVar, e.a aVar) {
        this.f9620l = eVar;
        this.f9621m = aVar;
    }

    public void u(ValueInstantiator valueInstantiator) {
        this.f9616h = valueInstantiator;
    }

    private static <T> List<T> _copy(List<T> list) {
        if (list == null) {
            return null;
        }
        return new ArrayList(list);
    }
}
