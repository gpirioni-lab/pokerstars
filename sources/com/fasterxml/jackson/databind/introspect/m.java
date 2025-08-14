package com.fasterxml.jackson.databind.introspect;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

public final class m {

    /* renamed from: c  reason: collision with root package name */
    static final Class<?>[] f10117c = new Class[0];

    /* renamed from: a  reason: collision with root package name */
    final String f10118a;

    /* renamed from: b  reason: collision with root package name */
    final Class<?>[] f10119b;

    public m(Method method) {
        this(method.getName(), method.getParameterTypes());
    }

    public int a() {
        return this.f10119b.length;
    }

    public String b() {
        return this.f10118a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != m.class) {
            return false;
        }
        m mVar = (m) obj;
        if (!this.f10118a.equals(mVar.f10118a)) {
            return false;
        }
        Class<?>[] clsArr = mVar.f10119b;
        int length = this.f10119b.length;
        if (clsArr.length != length) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (clsArr[i10] != this.f10119b[i10]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        return this.f10118a.hashCode() + this.f10119b.length;
    }

    public String toString() {
        return this.f10118a + "(" + this.f10119b.length + "-args)";
    }

    public m(Constructor<?> constructor) {
        this("", constructor.getParameterTypes());
    }

    public m(String str, Class<?>[] clsArr) {
        this.f10118a = str;
        this.f10119b = clsArr == null ? f10117c : clsArr;
    }
}
