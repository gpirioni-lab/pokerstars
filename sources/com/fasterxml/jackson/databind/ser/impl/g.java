package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.h;
import com.fasterxml.jackson.databind.util.r;
import java.util.HashMap;
import java.util.Map;

public final class g {

    /* renamed from: a  reason: collision with root package name */
    private final a[] f10347a;

    /* renamed from: b  reason: collision with root package name */
    private final int f10348b;

    /* renamed from: c  reason: collision with root package name */
    private final int f10349c;

    private static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final h<Object> f10350a;

        /* renamed from: b  reason: collision with root package name */
        public final a f10351b;

        /* renamed from: c  reason: collision with root package name */
        protected final Class<?> f10352c;

        /* renamed from: d  reason: collision with root package name */
        protected final JavaType f10353d;

        /* renamed from: e  reason: collision with root package name */
        protected final boolean f10354e;

        public a(a aVar, r rVar, h<Object> hVar) {
            this.f10351b = aVar;
            this.f10350a = hVar;
            this.f10354e = rVar.c();
            this.f10352c = rVar.a();
            this.f10353d = rVar.b();
        }

        public boolean a(JavaType javaType) {
            return this.f10354e && javaType.equals(this.f10353d);
        }

        public boolean b(Class<?> cls) {
            return this.f10352c == cls && this.f10354e;
        }

        public boolean c(JavaType javaType) {
            return !this.f10354e && javaType.equals(this.f10353d);
        }

        public boolean d(Class<?> cls) {
            return this.f10352c == cls && !this.f10354e;
        }
    }

    public g(Map<r, h<Object>> map) {
        int a10 = a(map.size());
        this.f10348b = a10;
        this.f10349c = a10 - 1;
        a[] aVarArr = new a[a10];
        for (Map.Entry next : map.entrySet()) {
            r rVar = (r) next.getKey();
            int hashCode = rVar.hashCode() & this.f10349c;
            aVarArr[hashCode] = new a(aVarArr[hashCode], rVar, (h) next.getValue());
        }
        this.f10347a = aVarArr;
    }

    private static final int a(int i10) {
        int i11 = 8;
        while (i11 < (i10 <= 64 ? i10 + i10 : i10 + (i10 >> 2))) {
            i11 += i11;
        }
        return i11;
    }

    public static g b(HashMap<r, h<Object>> hashMap) {
        return new g(hashMap);
    }

    public h<Object> c(JavaType javaType) {
        a aVar = this.f10347a[r.d(javaType) & this.f10349c];
        if (aVar == null) {
            return null;
        }
        if (aVar.a(javaType)) {
            return aVar.f10350a;
        }
        do {
            aVar = aVar.f10351b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.a(javaType));
        return aVar.f10350a;
    }

    public h<Object> d(Class<?> cls) {
        a aVar = this.f10347a[r.e(cls) & this.f10349c];
        if (aVar == null) {
            return null;
        }
        if (aVar.b(cls)) {
            return aVar.f10350a;
        }
        do {
            aVar = aVar.f10351b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.b(cls));
        return aVar.f10350a;
    }

    public h<Object> e(JavaType javaType) {
        a aVar = this.f10347a[r.f(javaType) & this.f10349c];
        if (aVar == null) {
            return null;
        }
        if (aVar.c(javaType)) {
            return aVar.f10350a;
        }
        do {
            aVar = aVar.f10351b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.c(javaType));
        return aVar.f10350a;
    }

    public h<Object> f(Class<?> cls) {
        a aVar = this.f10347a[r.g(cls) & this.f10349c];
        if (aVar == null) {
            return null;
        }
        if (aVar.d(cls)) {
            return aVar.f10350a;
        }
        do {
            aVar = aVar.f10351b;
            if (aVar == null) {
                return null;
            }
        } while (!aVar.d(cls));
        return aVar.f10350a;
    }
}
