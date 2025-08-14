package com.fasterxml.jackson.databind.type;

import java.io.Serializable;

public final class a implements Comparable<a>, Serializable {
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    private String f10511a;

    /* renamed from: b  reason: collision with root package name */
    private Class<?> f10512b;

    /* renamed from: c  reason: collision with root package name */
    private int f10513c;

    public a() {
        this.f10512b = null;
        this.f10511a = null;
        this.f10513c = 0;
    }

    /* renamed from: a */
    public int compareTo(a aVar) {
        return this.f10511a.compareTo(aVar.f10511a);
    }

    public void c(Class<?> cls) {
        this.f10512b = cls;
        String name = cls.getName();
        this.f10511a = name;
        this.f10513c = name.hashCode();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && obj.getClass() == a.class && ((a) obj).f10512b == this.f10512b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f10513c;
    }

    public String toString() {
        return this.f10511a;
    }

    public a(Class<?> cls) {
        this.f10512b = cls;
        String name = cls.getName();
        this.f10511a = name;
        this.f10513c = name.hashCode();
    }
}
