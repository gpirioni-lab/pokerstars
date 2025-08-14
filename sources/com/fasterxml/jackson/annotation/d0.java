package com.fasterxml.jackson.annotation;

import java.io.Serializable;

public abstract class d0<T> implements Serializable {

    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: a  reason: collision with root package name */
        public final Class<?> f9000a;

        /* renamed from: b  reason: collision with root package name */
        public final Class<?> f9001b;

        /* renamed from: c  reason: collision with root package name */
        public final Object f9002c;

        /* renamed from: d  reason: collision with root package name */
        private final int f9003d;

        public a(Class<?> cls, Class<?> cls2, Object obj) {
            if (obj != null) {
                this.f9000a = cls;
                this.f9001b = cls2;
                this.f9002c = obj;
                int hashCode = obj.hashCode() + cls.getName().hashCode();
                this.f9003d = cls2 != null ? hashCode ^ cls2.getName().hashCode() : hashCode;
                return;
            }
            throw new IllegalArgumentException("Can not construct IdKey for null key");
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            if (aVar.f9002c.equals(this.f9002c) && aVar.f9000a == this.f9000a && aVar.f9001b == this.f9001b) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return this.f9003d;
        }

        public String toString() {
            Object[] objArr = new Object[3];
            objArr[0] = this.f9002c;
            Class<?> cls = this.f9000a;
            String str = "NONE";
            objArr[1] = cls == null ? str : cls.getName();
            Class<?> cls2 = this.f9001b;
            if (cls2 != null) {
                str = cls2.getName();
            }
            objArr[2] = str;
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", objArr);
        }
    }

    public abstract boolean a(d0<?> d0Var);

    public abstract d0<T> b(Class<?> cls);

    public abstract T c(Object obj);

    public abstract Class<?> d();

    public boolean e(String str, Object obj) {
        return false;
    }

    public abstract a f(Object obj);

    public boolean g() {
        return false;
    }

    public abstract d0<T> h(Object obj);
}
