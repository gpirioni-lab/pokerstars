package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.util.b;
import java.lang.annotation.Annotation;
import java.util.HashMap;

public final class AnnotationMap implements b {

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<Class<?>, Annotation> f10003a;

    public AnnotationMap() {
    }

    AnnotationMap(HashMap<Class<?>, Annotation> hashMap) {
        this.f10003a = hashMap;
    }

    public static AnnotationMap d(AnnotationMap annotationMap, AnnotationMap annotationMap2) {
        HashMap<Class<?>, Annotation> hashMap;
        HashMap<Class<?>, Annotation> hashMap2;
        if (annotationMap == null || (hashMap = annotationMap.f10003a) == null || hashMap.isEmpty()) {
            return annotationMap2;
        }
        if (annotationMap2 == null || (hashMap2 = annotationMap2.f10003a) == null || hashMap2.isEmpty()) {
            return annotationMap;
        }
        HashMap hashMap3 = new HashMap();
        for (Annotation next : annotationMap2.f10003a.values()) {
            hashMap3.put(next.annotationType(), next);
        }
        for (Annotation next2 : annotationMap.f10003a.values()) {
            hashMap3.put(next2.annotationType(), next2);
        }
        return new AnnotationMap(hashMap3);
    }

    public static AnnotationMap e(Class<?> cls, Annotation annotation) {
        HashMap hashMap = new HashMap(4);
        hashMap.put(cls, annotation);
        return new AnnotationMap(hashMap);
    }

    /* access modifiers changed from: protected */
    public final boolean _add(Annotation annotation) {
        if (this.f10003a == null) {
            this.f10003a = new HashMap<>();
        }
        Annotation put = this.f10003a.put(annotation.annotationType(), annotation);
        if (put == null || !put.equals(annotation)) {
            return true;
        }
        return false;
    }

    public boolean a(Class<?> cls) {
        HashMap<Class<?>, Annotation> hashMap = this.f10003a;
        if (hashMap == null) {
            return false;
        }
        return hashMap.containsKey(cls);
    }

    public boolean b(Class<? extends Annotation>[] clsArr) {
        if (this.f10003a != null) {
            for (Class<? extends Annotation> containsKey : clsArr) {
                if (this.f10003a.containsKey(containsKey)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean c(Annotation annotation) {
        return _add(annotation);
    }

    public <A extends Annotation> A get(Class<A> cls) {
        HashMap<Class<?>, Annotation> hashMap = this.f10003a;
        if (hashMap == null) {
            return null;
        }
        return (Annotation) hashMap.get(cls);
    }

    public int size() {
        HashMap<Class<?>, Annotation> hashMap = this.f10003a;
        if (hashMap == null) {
            return 0;
        }
        return hashMap.size();
    }

    public String toString() {
        HashMap<Class<?>, Annotation> hashMap = this.f10003a;
        if (hashMap == null) {
            return "[null]";
        }
        return hashMap.toString();
    }
}
