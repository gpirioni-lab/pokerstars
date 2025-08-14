package com.fasterxml.jackson.databind.jsontype;

import java.io.Serializable;

public final class a implements Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final Class<?> f10135a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f10136b;

    /* renamed from: c  reason: collision with root package name */
    protected String f10137c;

    public a(Class<?> cls) {
        this(cls, (String) null);
    }

    public String a() {
        return this.f10137c;
    }

    public Class<?> b() {
        return this.f10135a;
    }

    public boolean c() {
        return this.f10137c != null;
    }

    public void d(String str) {
        if (str == null || str.length() == 0) {
            str = null;
        }
        this.f10137c = str;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class && this.f10135a == ((a) obj).f10135a) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f10136b;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("[NamedType, class ");
        sb2.append(this.f10135a.getName());
        sb2.append(", name: ");
        if (this.f10137c == null) {
            str = "null";
        } else {
            str = "'" + this.f10137c + "'";
        }
        sb2.append(str);
        sb2.append("]");
        return sb2.toString();
    }

    public a(Class<?> cls, String str) {
        this.f10135a = cls;
        this.f10136b = cls.getName().hashCode();
        d(str);
    }
}
