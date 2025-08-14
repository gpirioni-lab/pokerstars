package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.introspect.d;
import java.io.Serializable;
import java.util.Collection;
import java.util.HashMap;

public class i implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Class<Enum<?>> f10624a;

    /* renamed from: b  reason: collision with root package name */
    protected final Enum<?>[] f10625b;

    /* renamed from: c  reason: collision with root package name */
    protected final HashMap<String, Enum<?>> f10626c;

    /* renamed from: d  reason: collision with root package name */
    protected final Enum<?> f10627d;

    protected i(Class<Enum<?>> cls, Enum<?>[] enumArr, HashMap<String, Enum<?>> hashMap, Enum<?> enumR) {
        this.f10624a = cls;
        this.f10625b = enumArr;
        this.f10626c = hashMap;
        this.f10627d = enumR;
    }

    public static i a(Class<Enum<?>> cls, AnnotationIntrospector annotationIntrospector) {
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        if (enumArr != null) {
            String[] k10 = annotationIntrospector.k(cls, enumArr, new String[enumArr.length]);
            HashMap hashMap = new HashMap();
            int length = enumArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = k10[i10];
                if (str == null) {
                    str = enumArr[i10].name();
                }
                hashMap.put(str, enumArr[i10]);
            }
            return new i(cls, enumArr, hashMap, annotationIntrospector.g(cls));
        }
        throw new IllegalArgumentException("No enum constants for class " + cls.getName());
    }

    public static i c(Class<?> cls, AnnotationIntrospector annotationIntrospector) {
        return a(cls, annotationIntrospector);
    }

    public static i d(Class<?> cls, d dVar, AnnotationIntrospector annotationIntrospector) {
        return f(cls, dVar, annotationIntrospector);
    }

    public static i e(Class<?> cls, AnnotationIntrospector annotationIntrospector) {
        return g(cls, annotationIntrospector);
    }

    public static i f(Class<Enum<?>> cls, d dVar, AnnotationIntrospector annotationIntrospector) {
        Enum<?> enumR;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        HashMap hashMap = new HashMap();
        int length = enumArr.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Enum enumR2 = enumArr[length];
            try {
                Object n10 = dVar.n(enumR2);
                if (n10 != null) {
                    hashMap.put(n10.toString(), enumR2);
                }
            } catch (Exception e10) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + enumR2 + ": " + e10.getMessage());
            }
        }
        if (annotationIntrospector != null) {
            enumR = annotationIntrospector.g(cls);
        } else {
            enumR = null;
        }
        return new i(cls, enumArr, hashMap, enumR);
    }

    public static i g(Class<Enum<?>> cls, AnnotationIntrospector annotationIntrospector) {
        Enum<?> enumR;
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        HashMap hashMap = new HashMap();
        int length = enumArr.length;
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Enum enumR2 = enumArr[length];
            hashMap.put(enumR2.toString(), enumR2);
        }
        if (annotationIntrospector == null) {
            enumR = null;
        } else {
            enumR = annotationIntrospector.g(cls);
        }
        return new i(cls, enumArr, hashMap, enumR);
    }

    public CompactStringObjectMap b() {
        return CompactStringObjectMap.a(this.f10626c);
    }

    public Enum<?> h(String str) {
        return this.f10626c.get(str);
    }

    public Enum<?> i() {
        return this.f10627d;
    }

    public Class<Enum<?>> j() {
        return this.f10624a;
    }

    public Collection<String> k() {
        return this.f10626c.keySet();
    }

    public Enum<?>[] l() {
        return this.f10625b;
    }
}
