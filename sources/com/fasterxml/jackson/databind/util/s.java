package com.fasterxml.jackson.databind.util;

import java.io.Serializable;

public class s implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    protected static final s f10657a = new s();
    private static final long serialVersionUID = 1;

    private static final class a extends s {
        private static final long serialVersionUID = 1;

        /* renamed from: b  reason: collision with root package name */
        private final Class<?>[] f10658b;

        public a(Class<?>[] clsArr) {
            this.f10658b = clsArr;
        }

        public boolean b(Class<?> cls) {
            for (Class<?> cls2 : this.f10658b) {
                if (cls == cls2 || cls2.isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    private static final class b extends s {
        private static final long serialVersionUID = 1;

        /* renamed from: b  reason: collision with root package name */
        private final Class<?> f10659b;

        public b(Class<?> cls) {
            this.f10659b = cls;
        }

        public boolean b(Class<?> cls) {
            Class<?> cls2 = this.f10659b;
            return cls == cls2 || cls2.isAssignableFrom(cls);
        }
    }

    public static s a(Class<?>[] clsArr) {
        if (clsArr == null) {
            return f10657a;
        }
        int length = clsArr.length;
        if (length == 0) {
            return f10657a;
        }
        if (length != 1) {
            return new a(clsArr);
        }
        return new b(clsArr[0]);
    }

    public boolean b(Class<?> cls) {
        return false;
    }
}
