package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.databind.JavaType;
import com.pokerstars.mpbba.impl.styler.StyleConstants;

public class r {

    /* renamed from: a  reason: collision with root package name */
    protected int f10653a;

    /* renamed from: b  reason: collision with root package name */
    protected Class<?> f10654b;

    /* renamed from: c  reason: collision with root package name */
    protected JavaType f10655c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f10656d;

    public r() {
    }

    public r(Class<?> cls, boolean z10) {
        this.f10654b = cls;
        this.f10655c = null;
        this.f10656d = z10;
        this.f10653a = z10 ? e(cls) : g(cls);
    }

    public static final int d(JavaType javaType) {
        return javaType.hashCode() - 2;
    }

    public static final int e(Class<?> cls) {
        return cls.getName().hashCode() + 1;
    }

    public static final int f(JavaType javaType) {
        return javaType.hashCode() - 1;
    }

    public static final int g(Class<?> cls) {
        return cls.getName().hashCode();
    }

    public Class<?> a() {
        return this.f10654b;
    }

    public JavaType b() {
        return this.f10655c;
    }

    public boolean c() {
        return this.f10656d;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != getClass()) {
            return false;
        }
        r rVar = (r) obj;
        if (rVar.f10656d != this.f10656d) {
            return false;
        }
        Class<?> cls = this.f10654b;
        if (cls == null) {
            return this.f10655c.equals(rVar.f10655c);
        }
        if (rVar.f10654b == cls) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f10653a;
    }

    public final String toString() {
        if (this.f10654b != null) {
            return "{class: " + this.f10654b.getName() + ", typed? " + this.f10656d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
        }
        return "{type: " + this.f10655c + ", typed? " + this.f10656d + StyleConstants.SpecialSymbols.PLACEHOLDER_END;
    }

    public r(JavaType javaType, boolean z10) {
        this.f10655c = javaType;
        this.f10654b = null;
        this.f10656d = z10;
        this.f10653a = z10 ? d(javaType) : f(javaType);
    }
}
