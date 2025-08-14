package ij;

import hj.b;
import java.util.Map;

public class a implements Map.Entry<String, String>, Cloneable {

    /* renamed from: a  reason: collision with root package name */
    private String f38759a;

    /* renamed from: b  reason: collision with root package name */
    private String f38760b;

    /* renamed from: c  reason: collision with root package name */
    b f38761c;

    public a(String str, String str2, b bVar) {
        b.f(str);
        this.f38759a = str.trim();
        b.e(str);
        this.f38760b = str2;
        this.f38761c = bVar;
    }

    /* renamed from: a */
    public a clone() {
        try {
            return (a) super.clone();
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* renamed from: b */
    public String getKey() {
        return this.f38759a;
    }

    /* renamed from: c */
    public String getValue() {
        return this.f38760b;
    }

    /* renamed from: e */
    public String setValue(String str) {
        int l10;
        String k10 = this.f38761c.k(this.f38759a);
        b bVar = this.f38761c;
        if (!(bVar == null || (l10 = bVar.l(this.f38759a)) == -1)) {
            this.f38761c.f38765c[l10] = str;
        }
        this.f38760b = str;
        return k10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        String str = this.f38759a;
        if (str == null ? aVar.f38759a != null : !str.equals(aVar.f38759a)) {
            return false;
        }
        String str2 = this.f38760b;
        String str3 = aVar.f38760b;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i10;
        String str = this.f38759a;
        int i11 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str2 = this.f38760b;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return i12 + i11;
    }
}
