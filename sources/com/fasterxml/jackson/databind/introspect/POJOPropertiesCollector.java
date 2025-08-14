package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.f;
import com.fasterxml.jackson.annotation.q;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.j;
import com.fasterxml.jackson.databind.n;
import com.fasterxml.jackson.databind.o;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.fasterxml.jackson.databind.util.d;
import com.urbanairship.channel.AttributeMutation;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

public class POJOPropertiesCollector {

    /* renamed from: a  reason: collision with root package name */
    protected final e<?> f10027a;

    /* renamed from: b  reason: collision with root package name */
    protected final boolean f10028b;

    /* renamed from: c  reason: collision with root package name */
    protected final boolean f10029c;

    /* renamed from: d  reason: collision with root package name */
    protected final JavaType f10030d;

    /* renamed from: e  reason: collision with root package name */
    protected final AnnotatedClass f10031e;

    /* renamed from: f  reason: collision with root package name */
    protected final VisibilityChecker<?> f10032f;

    /* renamed from: g  reason: collision with root package name */
    protected final AnnotationIntrospector f10033g;

    /* renamed from: h  reason: collision with root package name */
    protected final boolean f10034h;

    /* renamed from: i  reason: collision with root package name */
    protected final String f10035i;

    /* renamed from: j  reason: collision with root package name */
    protected boolean f10036j;

    /* renamed from: k  reason: collision with root package name */
    protected LinkedHashMap<String, POJOPropertyBuilder> f10037k;

    /* renamed from: l  reason: collision with root package name */
    protected LinkedList<POJOPropertyBuilder> f10038l;

    /* renamed from: m  reason: collision with root package name */
    protected LinkedList<d> f10039m;

    /* renamed from: n  reason: collision with root package name */
    protected LinkedList<e> f10040n;

    /* renamed from: o  reason: collision with root package name */
    protected LinkedList<d> f10041o;

    /* renamed from: p  reason: collision with root package name */
    protected LinkedList<d> f10042p;

    /* renamed from: q  reason: collision with root package name */
    protected HashSet<String> f10043q;

    /* renamed from: r  reason: collision with root package name */
    protected LinkedHashMap<Object, d> f10044r;

    protected POJOPropertiesCollector(e<?> eVar, boolean z10, JavaType javaType, AnnotatedClass annotatedClass, String str) {
        this.f10027a = eVar;
        this.f10029c = eVar.C(j.USE_STD_BEAN_NAMING);
        this.f10028b = z10;
        this.f10030d = javaType;
        this.f10031e = annotatedClass;
        this.f10035i = str == null ? AttributeMutation.ATTRIBUTE_ACTION_SET : str;
        if (eVar.B()) {
            this.f10034h = true;
            this.f10033g = eVar.g();
        } else {
            this.f10034h = false;
            this.f10033g = AnnotationIntrospector.l0();
        }
        this.f10032f = eVar.t(javaType.p(), annotatedClass);
    }

    private void _collectIgnorals(String str) {
        if (!this.f10028b) {
            if (this.f10043q == null) {
                this.f10043q = new HashSet<>();
            }
            this.f10043q.add(str);
        }
    }

    private o _findNamingStrategy() {
        Object v10 = this.f10033g.v(this.f10031e);
        if (v10 == null) {
            return this.f10027a.w();
        }
        if (v10 instanceof o) {
            return (o) v10;
        }
        if (v10 instanceof Class) {
            Class<o> cls = (Class) v10;
            if (cls == o.class) {
                return null;
            }
            if (o.class.isAssignableFrom(cls)) {
                this.f10027a.u();
                return (o) ClassUtil.h(cls, this.f10027a.b());
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<PropertyNamingStrategy>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned PropertyNamingStrategy definition of type " + v10.getClass().getName() + "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead");
    }

    private n _propNameFromSimple(String str) {
        return n.b(str, (String) null);
    }

    /* access modifiers changed from: protected */
    public void _addCreatorParam(Map<String, POJOPropertyBuilder> map, g gVar) {
        boolean z10;
        POJOPropertyBuilder pOJOPropertyBuilder;
        f.a e10;
        String n10 = this.f10033g.n(gVar);
        if (n10 == null) {
            n10 = "";
        }
        n t10 = this.f10033g.t(gVar);
        if (t10 == null || t10.h()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            if (!n10.isEmpty() && (e10 = this.f10033g.e(this.f10027a, gVar.r())) != null && e10 != f.a.DISABLED) {
                t10 = n.a(n10);
            } else {
                return;
            }
        }
        n nVar = t10;
        if (!z10 || !n10.isEmpty()) {
            pOJOPropertyBuilder = _property(map, n10);
        } else {
            pOJOPropertyBuilder = _property(map, nVar);
        }
        pOJOPropertyBuilder.M(gVar, nVar, z10, true, false);
        this.f10038l.add(pOJOPropertyBuilder);
    }

    /* access modifiers changed from: protected */
    public void _addCreators(Map<String, POJOPropertyBuilder> map) {
        if (this.f10034h) {
            Iterator<b> it = this.f10031e.m().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                b next = it.next();
                if (this.f10038l == null) {
                    this.f10038l = new LinkedList<>();
                }
                int v10 = next.v();
                for (int i10 = 0; i10 < v10; i10++) {
                    _addCreatorParam(map, next.t(i10));
                }
            }
            for (e next2 : this.f10031e.o()) {
                if (this.f10038l == null) {
                    this.f10038l = new LinkedList<>();
                }
                int v11 = next2.v();
                for (int i11 = 0; i11 < v11; i11++) {
                    _addCreatorParam(map, next2.t(i11));
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addFields(Map<String, POJOPropertyBuilder> map) {
        boolean z10;
        n nVar;
        boolean z11;
        boolean z12;
        n nVar2;
        boolean z13;
        boolean z14;
        boolean z15;
        AnnotationIntrospector annotationIntrospector = this.f10033g;
        if (this.f10028b || this.f10027a.C(j.ALLOW_FINAL_FIELDS_AS_MUTATORS)) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean C = this.f10027a.C(j.PROPAGATE_TRANSIENT_MARKER);
        for (c next : this.f10031e.i()) {
            String n10 = annotationIntrospector.n(next);
            Boolean bool = Boolean.TRUE;
            if (bool.equals(annotationIntrospector.d0(next))) {
                if (this.f10042p == null) {
                    this.f10042p = new LinkedList<>();
                }
                this.f10042p.add(next);
            } else if (bool.equals(annotationIntrospector.c0(next))) {
                if (this.f10041o == null) {
                    this.f10041o = new LinkedList<>();
                }
                this.f10041o.add(next);
            } else {
                if (n10 == null) {
                    n10 = next.d();
                }
                if (this.f10028b) {
                    nVar = annotationIntrospector.u(next);
                } else {
                    nVar = annotationIntrospector.t(next);
                }
                if (nVar != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11 || !nVar.h()) {
                    nVar2 = nVar;
                    z12 = z11;
                } else {
                    nVar2 = _propNameFromSimple(n10);
                    z12 = false;
                }
                if (nVar2 != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13) {
                    z13 = this.f10032f.h(next);
                }
                boolean g02 = annotationIntrospector.g0(next);
                if (!next.s() || z11) {
                    z14 = g02;
                    z15 = z13;
                } else if (C) {
                    z15 = false;
                    z14 = true;
                } else {
                    z14 = g02;
                    z15 = false;
                }
                if (!z10 || nVar2 != null || z14 || !Modifier.isFinal(next.r())) {
                    _property(map, n10).N(next, nVar2, z12, z15, z14);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addGetterMethod(Map<String, POJOPropertyBuilder> map, e eVar, AnnotationIntrospector annotationIntrospector) {
        boolean z10;
        boolean z11;
        boolean z12;
        n nVar;
        String str;
        boolean z13;
        if (eVar.E()) {
            Boolean bool = Boolean.TRUE;
            if (bool.equals(annotationIntrospector.a0(eVar))) {
                if (this.f10039m == null) {
                    this.f10039m = new LinkedList<>();
                }
                this.f10039m.add(eVar);
            } else if (bool.equals(annotationIntrospector.d0(eVar))) {
                if (this.f10042p == null) {
                    this.f10042p = new LinkedList<>();
                }
                this.f10042p.add(eVar);
            } else {
                n u10 = annotationIntrospector.u(eVar);
                boolean z14 = false;
                if (u10 != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    str = annotationIntrospector.n(eVar);
                    if (str == null) {
                        str = d.h(eVar, eVar.d(), this.f10029c);
                    }
                    if (str == null) {
                        str = d.f(eVar, eVar.d(), this.f10029c);
                        if (str != null) {
                            z13 = this.f10032f.f(eVar);
                        } else {
                            return;
                        }
                    } else {
                        z13 = this.f10032f.b(eVar);
                    }
                    nVar = u10;
                    z11 = z13;
                    z12 = z10;
                } else {
                    String n10 = annotationIntrospector.n(eVar);
                    if (n10 == null) {
                        n10 = d.e(eVar, this.f10029c);
                    }
                    if (n10 == null) {
                        n10 = eVar.d();
                    }
                    if (u10.h()) {
                        u10 = _propNameFromSimple(n10);
                    } else {
                        z14 = z10;
                    }
                    nVar = u10;
                    z12 = z14;
                    str = n10;
                    z11 = true;
                }
                _property(map, str).O(eVar, nVar, z12, z11, annotationIntrospector.g0(eVar));
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addInjectables(Map<String, POJOPropertyBuilder> map) {
        AnnotationIntrospector annotationIntrospector = this.f10033g;
        for (c next : this.f10031e.i()) {
            _doAddInjectable(annotationIntrospector.o(next), next);
        }
        for (e next2 : this.f10031e.r()) {
            if (next2.v() == 1) {
                _doAddInjectable(annotationIntrospector.o(next2), next2);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addMethods(Map<String, POJOPropertyBuilder> map) {
        AnnotationIntrospector annotationIntrospector = this.f10033g;
        for (e next : this.f10031e.r()) {
            int v10 = next.v();
            if (v10 == 0) {
                _addGetterMethod(map, next, annotationIntrospector);
            } else if (v10 == 1) {
                _addSetterMethod(map, next, annotationIntrospector);
            } else if (v10 == 2 && annotationIntrospector != null && Boolean.TRUE.equals(annotationIntrospector.c0(next))) {
                if (this.f10040n == null) {
                    this.f10040n = new LinkedList<>();
                }
                this.f10040n.add(next);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _addSetterMethod(Map<String, POJOPropertyBuilder> map, e eVar, AnnotationIntrospector annotationIntrospector) {
        n nVar;
        boolean z10;
        boolean z11;
        boolean z12;
        n nVar2;
        boolean z13;
        String str = null;
        if (annotationIntrospector == null) {
            nVar = null;
        } else {
            nVar = annotationIntrospector.t(eVar);
        }
        if (nVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            if (annotationIntrospector != null) {
                str = annotationIntrospector.n(eVar);
            }
            if (str == null) {
                str = d.g(eVar, this.f10035i, this.f10029c);
            }
            if (str != null) {
                nVar2 = nVar;
                z11 = this.f10032f.k(eVar);
                z12 = z10;
            } else {
                return;
            }
        } else {
            if (annotationIntrospector != null) {
                str = annotationIntrospector.n(eVar);
            }
            if (str == null) {
                str = d.g(eVar, this.f10035i, this.f10029c);
            }
            if (str == null) {
                str = eVar.d();
            }
            if (nVar.h()) {
                nVar = _propNameFromSimple(str);
                z10 = false;
            }
            nVar2 = nVar;
            z12 = z10;
            z11 = true;
        }
        if (annotationIntrospector == null) {
            z13 = false;
        } else {
            z13 = annotationIntrospector.g0(eVar);
        }
        _property(map, str).P(eVar, nVar2, z12, z11, z13);
    }

    /* access modifiers changed from: protected */
    public void _doAddInjectable(JacksonInject.Value value, d dVar) {
        if (value != null) {
            Object d10 = value.d();
            if (this.f10044r == null) {
                this.f10044r = new LinkedHashMap<>();
            }
            d put = this.f10044r.put(d10, dVar);
            if (put != null && put.getClass() == dVar.getClass()) {
                String name = d10.getClass().getName();
                throw new IllegalArgumentException("Duplicate injectable value with id '" + String.valueOf(d10) + "' (of type " + name + ")");
            }
        }
    }

    /* access modifiers changed from: protected */
    public POJOPropertyBuilder _property(Map<String, POJOPropertyBuilder> map, n nVar) {
        String c10 = nVar.c();
        POJOPropertyBuilder pOJOPropertyBuilder = map.get(c10);
        if (pOJOPropertyBuilder != null) {
            return pOJOPropertyBuilder;
        }
        POJOPropertyBuilder pOJOPropertyBuilder2 = new POJOPropertyBuilder(this.f10027a, this.f10033g, this.f10028b, nVar);
        map.put(c10, pOJOPropertyBuilder2);
        return pOJOPropertyBuilder2;
    }

    /* access modifiers changed from: protected */
    public void _removeUnwantedAccessor(Map<String, POJOPropertyBuilder> map) {
        boolean C = this.f10027a.C(j.INFER_PROPERTY_MUTATORS);
        for (POJOPropertyBuilder next : map.values()) {
            if (next.e0(C) == q.a.READ_ONLY) {
                _collectIgnorals(next.getName());
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _removeUnwantedProperties(Map<String, POJOPropertyBuilder> map) {
        Iterator<POJOPropertyBuilder> it = map.values().iterator();
        while (it.hasNext()) {
            POJOPropertyBuilder next = it.next();
            if (!next.R()) {
                it.remove();
            } else if (next.Q()) {
                if (!next.I()) {
                    it.remove();
                    _collectIgnorals(next.getName());
                } else {
                    next.d0();
                    if (!next.l()) {
                        _collectIgnorals(next.getName());
                    }
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _renameProperties(Map<String, POJOPropertyBuilder> map) {
        Iterator<Map.Entry<String, POJOPropertyBuilder>> it = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it.hasNext()) {
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) it.next().getValue();
            Set<n> V = pOJOPropertyBuilder.V();
            if (!V.isEmpty()) {
                it.remove();
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                if (V.size() == 1) {
                    linkedList.add(pOJOPropertyBuilder.g0(V.iterator().next()));
                } else {
                    linkedList.addAll(pOJOPropertyBuilder.T(V));
                }
            }
        }
        if (linkedList != null) {
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                POJOPropertyBuilder pOJOPropertyBuilder2 = (POJOPropertyBuilder) it2.next();
                String name = pOJOPropertyBuilder2.getName();
                POJOPropertyBuilder pOJOPropertyBuilder3 = map.get(name);
                if (pOJOPropertyBuilder3 == null) {
                    map.put(name, pOJOPropertyBuilder2);
                } else {
                    pOJOPropertyBuilder3.L(pOJOPropertyBuilder2);
                }
                _updateCreatorProperty(pOJOPropertyBuilder2, this.f10038l);
                HashSet<String> hashSet = this.f10043q;
                if (hashSet != null) {
                    hashSet.remove(name);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _renameUsing(Map<String, POJOPropertyBuilder> map, o oVar) {
        POJOPropertyBuilder[] pOJOPropertyBuilderArr = (POJOPropertyBuilder[]) map.values().toArray(new POJOPropertyBuilder[map.size()]);
        map.clear();
        for (POJOPropertyBuilder pOJOPropertyBuilder : pOJOPropertyBuilderArr) {
            n d10 = pOJOPropertyBuilder.d();
            String str = null;
            if (!pOJOPropertyBuilder.J() || this.f10027a.C(j.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                if (this.f10028b) {
                    if (pOJOPropertyBuilder.Z()) {
                        str = oVar.c(this.f10027a, pOJOPropertyBuilder.w(), d10.c());
                    } else if (pOJOPropertyBuilder.F()) {
                        str = oVar.b(this.f10027a, pOJOPropertyBuilder.v(), d10.c());
                    }
                } else if (pOJOPropertyBuilder.H()) {
                    str = oVar.d(this.f10027a, pOJOPropertyBuilder.C(), d10.c());
                } else if (pOJOPropertyBuilder.E()) {
                    str = oVar.a(this.f10027a, pOJOPropertyBuilder.t(), d10.c());
                } else if (pOJOPropertyBuilder.F()) {
                    str = oVar.b(this.f10027a, pOJOPropertyBuilder.v(), d10.c());
                } else if (pOJOPropertyBuilder.Z()) {
                    str = oVar.c(this.f10027a, pOJOPropertyBuilder.w(), d10.c());
                }
            }
            if (str == null || d10.f(str)) {
                str = d10.c();
            } else {
                pOJOPropertyBuilder = pOJOPropertyBuilder.h0(str);
            }
            POJOPropertyBuilder pOJOPropertyBuilder2 = map.get(str);
            if (pOJOPropertyBuilder2 == null) {
                map.put(str, pOJOPropertyBuilder);
            } else {
                pOJOPropertyBuilder2.L(pOJOPropertyBuilder);
            }
            _updateCreatorProperty(pOJOPropertyBuilder, this.f10038l);
        }
    }

    /* access modifiers changed from: protected */
    public void _renameWithWrappers(Map<String, POJOPropertyBuilder> map) {
        n Z;
        Iterator<Map.Entry<String, POJOPropertyBuilder>> it = map.entrySet().iterator();
        LinkedList linkedList = null;
        while (it.hasNext()) {
            POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) it.next().getValue();
            d z10 = pOJOPropertyBuilder.z();
            if (z10 != null && (Z = this.f10033g.Z(z10)) != null && Z.e() && !Z.equals(pOJOPropertyBuilder.d())) {
                if (linkedList == null) {
                    linkedList = new LinkedList();
                }
                linkedList.add(pOJOPropertyBuilder.g0(Z));
                it.remove();
            }
        }
        if (linkedList != null) {
            Iterator it2 = linkedList.iterator();
            while (it2.hasNext()) {
                POJOPropertyBuilder pOJOPropertyBuilder2 = (POJOPropertyBuilder) it2.next();
                String name = pOJOPropertyBuilder2.getName();
                POJOPropertyBuilder pOJOPropertyBuilder3 = map.get(name);
                if (pOJOPropertyBuilder3 == null) {
                    map.put(name, pOJOPropertyBuilder2);
                } else {
                    pOJOPropertyBuilder3.L(pOJOPropertyBuilder2);
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void _sortProperties(Map<String, POJOPropertyBuilder> map) {
        boolean z10;
        Map map2;
        AnnotationIntrospector annotationIntrospector = this.f10033g;
        Boolean P = annotationIntrospector.P(this.f10031e);
        if (P == null) {
            z10 = this.f10027a.D();
        } else {
            z10 = P.booleanValue();
        }
        String[] O = annotationIntrospector.O(this.f10031e);
        if (z10 || this.f10038l != null || O != null) {
            int size = map.size();
            if (z10) {
                map2 = new TreeMap();
            } else {
                map2 = new LinkedHashMap(size + size);
            }
            for (POJOPropertyBuilder next : map.values()) {
                map2.put(next.getName(), next);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(size + size);
            if (O != null) {
                for (String str : O) {
                    POJOPropertyBuilder pOJOPropertyBuilder = (POJOPropertyBuilder) map2.get(str);
                    if (pOJOPropertyBuilder == null) {
                        Iterator<POJOPropertyBuilder> it = map.values().iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            POJOPropertyBuilder next2 = it.next();
                            if (str.equals(next2.Y())) {
                                str = next2.getName();
                                pOJOPropertyBuilder = next2;
                                break;
                            }
                        }
                    }
                    if (pOJOPropertyBuilder != null) {
                        linkedHashMap.put(str, pOJOPropertyBuilder);
                    }
                }
            }
            Collection<POJOPropertyBuilder> collection = this.f10038l;
            if (collection != null) {
                if (z10) {
                    TreeMap treeMap = new TreeMap();
                    Iterator<POJOPropertyBuilder> it2 = this.f10038l.iterator();
                    while (it2.hasNext()) {
                        POJOPropertyBuilder next3 = it2.next();
                        treeMap.put(next3.getName(), next3);
                    }
                    collection = treeMap.values();
                }
                for (POJOPropertyBuilder pOJOPropertyBuilder2 : collection) {
                    String name = pOJOPropertyBuilder2.getName();
                    if (map2.containsKey(name)) {
                        linkedHashMap.put(name, pOJOPropertyBuilder2);
                    }
                }
            }
            linkedHashMap.putAll(map2);
            map.clear();
            map.putAll(linkedHashMap);
        }
    }

    /* access modifiers changed from: protected */
    public void _updateCreatorProperty(POJOPropertyBuilder pOJOPropertyBuilder, List<POJOPropertyBuilder> list) {
        if (list != null) {
            String Y = pOJOPropertyBuilder.Y();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (list.get(i10).Y().equals(Y)) {
                    list.set(i10, pOJOPropertyBuilder);
                    return;
                }
            }
        }
    }

    /* access modifiers changed from: protected */
    public void a() {
        LinkedHashMap<String, POJOPropertyBuilder> linkedHashMap = new LinkedHashMap<>();
        _addFields(linkedHashMap);
        _addMethods(linkedHashMap);
        if (!this.f10031e.q()) {
            _addCreators(linkedHashMap);
        }
        _addInjectables(linkedHashMap);
        _removeUnwantedProperties(linkedHashMap);
        _removeUnwantedAccessor(linkedHashMap);
        _renameProperties(linkedHashMap);
        for (POJOPropertyBuilder b02 : linkedHashMap.values()) {
            b02.b0(this.f10028b);
        }
        o _findNamingStrategy = _findNamingStrategy();
        if (_findNamingStrategy != null) {
            _renameUsing(linkedHashMap, _findNamingStrategy);
        }
        for (POJOPropertyBuilder f02 : linkedHashMap.values()) {
            f02.f0();
        }
        if (this.f10027a.C(j.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
            _renameWithWrappers(linkedHashMap);
        }
        _sortProperties(linkedHashMap);
        this.f10037k = linkedHashMap;
        this.f10036j = true;
    }

    public d b() {
        if (!this.f10036j) {
            a();
        }
        LinkedList<d> linkedList = this.f10039m;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            o("Multiple 'any-getters' defined (%s vs %s)", this.f10039m.get(0), this.f10039m.get(1));
        }
        return this.f10039m.getFirst();
    }

    public d c() {
        if (!this.f10036j) {
            a();
        }
        LinkedList<d> linkedList = this.f10041o;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            o("Multiple 'any-setter' fields defined (%s vs %s)", this.f10041o.get(0), this.f10041o.get(1));
        }
        return this.f10041o.getFirst();
    }

    public e d() {
        if (!this.f10036j) {
            a();
        }
        LinkedList<e> linkedList = this.f10040n;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            o("Multiple 'any-setter' methods defined (%s vs %s)", this.f10040n.get(0), this.f10040n.get(1));
        }
        return this.f10040n.getFirst();
    }

    public AnnotatedClass e() {
        return this.f10031e;
    }

    public e<?> f() {
        return this.f10027a;
    }

    public Set<String> g() {
        return this.f10043q;
    }

    public Map<Object, d> h() {
        if (!this.f10036j) {
            a();
        }
        return this.f10044r;
    }

    public d i() {
        if (!this.f10036j) {
            a();
        }
        LinkedList<d> linkedList = this.f10042p;
        if (linkedList == null) {
            return null;
        }
        if (linkedList.size() > 1) {
            o("Multiple 'as-value' properties defined (%s vs %s)", this.f10042p.get(0), this.f10042p.get(1));
        }
        return this.f10042p.get(0);
    }

    @Deprecated
    public e j() {
        d i10 = i();
        if (i10 instanceof e) {
            return (e) i10;
        }
        return null;
    }

    public o k() {
        o x10 = this.f10033g.x(this.f10031e);
        if (x10 != null) {
            return this.f10033g.y(this.f10031e, x10);
        }
        return x10;
    }

    public List<j> l() {
        return new ArrayList(m().values());
    }

    /* access modifiers changed from: protected */
    public Map<String, POJOPropertyBuilder> m() {
        if (!this.f10036j) {
            a();
        }
        return this.f10037k;
    }

    public JavaType n() {
        return this.f10030d;
    }

    /* access modifiers changed from: protected */
    public void o(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.f10031e + ": " + str);
    }

    /* access modifiers changed from: protected */
    public POJOPropertyBuilder _property(Map<String, POJOPropertyBuilder> map, String str) {
        POJOPropertyBuilder pOJOPropertyBuilder = map.get(str);
        if (pOJOPropertyBuilder != null) {
            return pOJOPropertyBuilder;
        }
        POJOPropertyBuilder pOJOPropertyBuilder2 = new POJOPropertyBuilder(this.f10027a, this.f10033g, this.f10028b, n.a(str));
        map.put(str, pOJOPropertyBuilder2);
        return pOJOPropertyBuilder2;
    }
}
