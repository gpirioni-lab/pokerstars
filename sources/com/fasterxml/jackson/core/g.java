package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.io.a;

public abstract class g {

    /* renamed from: a  reason: collision with root package name */
    protected int f9119a;

    /* renamed from: b  reason: collision with root package name */
    protected int f9120b;

    protected g() {
    }

    protected g(g gVar) {
        this.f9119a = gVar.f9119a;
        this.f9120b = gVar.f9120b;
    }

    public final int a() {
        int i10 = this.f9120b;
        if (i10 < 0) {
            return 0;
        }
        return i10;
    }

    public abstract String b();

    public abstract Object c();

    public final int d() {
        return this.f9120b + 1;
    }

    public abstract g e();

    public final boolean f() {
        return this.f9119a == 1;
    }

    public final boolean g() {
        return this.f9119a == 2;
    }

    public final boolean h() {
        return this.f9119a == 0;
    }

    public abstract void i(Object obj);

    public String j() {
        int i10 = this.f9119a;
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? "?" : "Object" : "Array" : "root";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        int i10 = this.f9119a;
        if (i10 == 0) {
            sb2.append("/");
        } else if (i10 != 1) {
            sb2.append('{');
            String b10 = b();
            if (b10 != null) {
                sb2.append('\"');
                a.a(sb2, b10);
                sb2.append('\"');
            } else {
                sb2.append('?');
            }
            sb2.append('}');
        } else {
            sb2.append('[');
            sb2.append(a());
            sb2.append(']');
        }
        return sb2.toString();
    }

    protected g(int i10, int i11) {
        this.f9119a = i10;
        this.f9120b = i11;
    }
}
