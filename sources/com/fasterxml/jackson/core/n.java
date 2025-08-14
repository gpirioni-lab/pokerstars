package com.fasterxml.jackson.core;

import java.io.Serializable;

public class n implements Comparable<n>, Serializable {

    /* renamed from: g  reason: collision with root package name */
    private static final n f9274g = new n(0, 0, 0, (String) null, (String) null, (String) null);
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final int f9275a;

    /* renamed from: b  reason: collision with root package name */
    protected final int f9276b;

    /* renamed from: c  reason: collision with root package name */
    protected final int f9277c;

    /* renamed from: d  reason: collision with root package name */
    protected final String f9278d;

    /* renamed from: e  reason: collision with root package name */
    protected final String f9279e;

    /* renamed from: f  reason: collision with root package name */
    protected final String f9280f;

    public n(int i10, int i11, int i12, String str, String str2, String str3) {
        this.f9275a = i10;
        this.f9276b = i11;
        this.f9277c = i12;
        this.f9280f = str;
        this.f9278d = str2 == null ? "" : str2;
        this.f9279e = str3 == null ? "" : str3;
    }

    public static n d() {
        return f9274g;
    }

    /* renamed from: a */
    public int compareTo(n nVar) {
        if (nVar == this) {
            return 0;
        }
        int compareTo = this.f9278d.compareTo(nVar.f9278d);
        if (compareTo != 0) {
            return compareTo;
        }
        int compareTo2 = this.f9279e.compareTo(nVar.f9279e);
        if (compareTo2 != 0) {
            return compareTo2;
        }
        int i10 = this.f9275a - nVar.f9275a;
        if (i10 != 0) {
            return i10;
        }
        int i11 = this.f9276b - nVar.f9276b;
        if (i11 == 0) {
            return this.f9277c - nVar.f9277c;
        }
        return i11;
    }

    public boolean c() {
        String str = this.f9280f;
        return str != null && str.length() > 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        n nVar = (n) obj;
        if (nVar.f9275a == this.f9275a && nVar.f9276b == this.f9276b && nVar.f9277c == this.f9277c && nVar.f9279e.equals(this.f9279e) && nVar.f9278d.equals(this.f9278d)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f9279e.hashCode() ^ (((this.f9278d.hashCode() + this.f9275a) - this.f9276b) + this.f9277c);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f9275a);
        sb2.append('.');
        sb2.append(this.f9276b);
        sb2.append('.');
        sb2.append(this.f9277c);
        if (c()) {
            sb2.append('-');
            sb2.append(this.f9280f);
        }
        return sb2.toString();
    }
}
