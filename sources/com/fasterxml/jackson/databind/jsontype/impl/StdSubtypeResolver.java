package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.e;
import com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver;
import com.fasterxml.jackson.databind.introspect.d;
import com.fasterxml.jackson.databind.jsontype.a;
import com.fasterxml.jackson.databind.jsontype.b;
import java.io.Serializable;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class StdSubtypeResolver extends b implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected LinkedHashSet<a> f10143a;

    /* access modifiers changed from: protected */
    public void _collectAndResolve(AnnotatedClass annotatedClass, a aVar, e<?> eVar, AnnotationIntrospector annotationIntrospector, HashMap<a, a> hashMap) {
        String U;
        if (!aVar.c() && (U = annotationIntrospector.U(annotatedClass)) != null) {
            aVar = new a(aVar.b(), U);
        }
        if (!hashMap.containsKey(aVar)) {
            hashMap.put(aVar, aVar);
            List<a> T = annotationIntrospector.T(annotatedClass);
            if (T != null && !T.isEmpty()) {
                for (a next : T) {
                    _collectAndResolve(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, annotationIntrospector, hashMap);
                }
            }
        } else if (aVar.c() && !hashMap.get(aVar).c()) {
            hashMap.put(aVar, aVar);
        }
    }

    /* access modifiers changed from: protected */
    public void _collectAndResolveByTypeId(AnnotatedClass annotatedClass, a aVar, e<?> eVar, Set<Class<?>> set, Map<String, a> map) {
        List<a> T;
        String U;
        AnnotationIntrospector g10 = eVar.g();
        if (!aVar.c() && (U = g10.U(annotatedClass)) != null) {
            aVar = new a(aVar.b(), U);
        }
        if (aVar.c()) {
            map.put(aVar.a(), aVar);
        }
        if (set.add(aVar.b()) && (T = g10.T(annotatedClass)) != null && !T.isEmpty()) {
            for (a next : T) {
                _collectAndResolveByTypeId(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, set, map);
            }
        }
    }

    /* access modifiers changed from: protected */
    public Collection<a> _combineNamedAndUnnamed(Class<?> cls, Set<Class<?>> set, Map<String, a> map) {
        ArrayList arrayList = new ArrayList(map.values());
        for (a b10 : map.values()) {
            set.remove(b10.b());
        }
        for (Class<?> next : set) {
            if (next != cls || !Modifier.isAbstract(next.getModifiers())) {
                arrayList.add(new a(next));
            }
        }
        return arrayList;
    }

    public Collection<a> a(e<?> eVar, AnnotatedClass annotatedClass) {
        AnnotationIntrospector g10 = eVar.g();
        HashMap hashMap = new HashMap();
        if (this.f10143a != null) {
            Class<?> e10 = annotatedClass.e();
            Iterator<a> it = this.f10143a.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (e10.isAssignableFrom(next.b())) {
                    _collectAndResolve(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, g10, hashMap);
                }
            }
        }
        _collectAndResolve(annotatedClass, new a(annotatedClass.e(), (String) null), eVar, g10, hashMap);
        return new ArrayList(hashMap.values());
    }

    public Collection<a> b(e<?> eVar, d dVar, JavaType javaType) {
        Class<?> cls;
        List<a> T;
        AnnotationIntrospector g10 = eVar.g();
        if (javaType == null) {
            cls = dVar.e();
        } else {
            cls = javaType.p();
        }
        HashMap hashMap = new HashMap();
        LinkedHashSet<a> linkedHashSet = this.f10143a;
        if (linkedHashSet != null) {
            Iterator<a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (cls.isAssignableFrom(next.b())) {
                    _collectAndResolve(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, g10, hashMap);
                }
            }
        }
        if (!(dVar == null || (T = g10.T(dVar)) == null)) {
            for (a next2 : T) {
                _collectAndResolve(AnnotatedClassResolver.h(eVar, next2.b()), next2, eVar, g10, hashMap);
            }
        }
        _collectAndResolve(AnnotatedClassResolver.h(eVar, cls), new a(cls, (String) null), eVar, g10, hashMap);
        return new ArrayList(hashMap.values());
    }

    public Collection<a> c(e<?> eVar, AnnotatedClass annotatedClass) {
        Class<?> e10 = annotatedClass.e();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        _collectAndResolveByTypeId(annotatedClass, new a(e10, (String) null), eVar, hashSet, linkedHashMap);
        LinkedHashSet<a> linkedHashSet = this.f10143a;
        if (linkedHashSet != null) {
            Iterator<a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                a next = it.next();
                if (e10.isAssignableFrom(next.b())) {
                    _collectAndResolveByTypeId(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, hashSet, linkedHashMap);
                }
            }
        }
        return _combineNamedAndUnnamed(e10, hashSet, linkedHashMap);
    }

    public Collection<a> d(e<?> eVar, d dVar, JavaType javaType) {
        List<a> T;
        AnnotationIntrospector g10 = eVar.g();
        Class<?> p10 = javaType.p();
        HashSet hashSet = new HashSet();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        _collectAndResolveByTypeId(AnnotatedClassResolver.h(eVar, p10), new a(p10, (String) null), eVar, hashSet, linkedHashMap);
        if (!(dVar == null || (T = g10.T(dVar)) == null)) {
            for (a next : T) {
                _collectAndResolveByTypeId(AnnotatedClassResolver.h(eVar, next.b()), next, eVar, hashSet, linkedHashMap);
            }
        }
        LinkedHashSet<a> linkedHashSet = this.f10143a;
        if (linkedHashSet != null) {
            Iterator<a> it = linkedHashSet.iterator();
            while (it.hasNext()) {
                a next2 = it.next();
                if (p10.isAssignableFrom(next2.b())) {
                    _collectAndResolveByTypeId(AnnotatedClassResolver.h(eVar, next2.b()), next2, eVar, hashSet, linkedHashMap);
                }
            }
        }
        return _combineNamedAndUnnamed(p10, hashSet, linkedHashMap);
    }
}
