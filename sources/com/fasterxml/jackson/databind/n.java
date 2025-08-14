package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.k;
import com.fasterxml.jackson.core.util.e;
import com.fasterxml.jackson.databind.util.ClassUtil;
import com.pokerstars.mpbba.impl.styler.StyleConstants;
import java.io.Serializable;

public class n implements Serializable {

    /* renamed from: d  reason: collision with root package name */
    public static final n f10198d = new n("", (String) null);

    /* renamed from: e  reason: collision with root package name */
    public static final n f10199e = new n(new String(""), (String) null);
    private static final long serialVersionUID = 1;

    /* renamed from: a  reason: collision with root package name */
    protected final String f10200a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f10201b;

    /* renamed from: c  reason: collision with root package name */
    protected k f10202c;

    public n(String str) {
        this(str, (String) null);
    }

    public static n a(String str) {
        if (str == null || str.length() == 0) {
            return f10198d;
        }
        return new n(e.f9357b.a(str), (String) null);
    }

    public static n b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        if (str2 == null && str.length() == 0) {
            return f10198d;
        }
        return new n(e.f9357b.a(str), str2);
    }

    public String c() {
        return this.f10200a;
    }

    public boolean d() {
        return this.f10201b != null;
    }

    public boolean e() {
        return this.f10200a.length() > 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        n nVar = (n) obj;
        String str = this.f10200a;
        if (str == null) {
            if (nVar.f10200a != null) {
                return false;
            }
        } else if (!str.equals(nVar.f10200a)) {
            return false;
        }
        String str2 = this.f10201b;
        if (str2 != null) {
            return str2.equals(nVar.f10201b);
        }
        if (nVar.f10201b == null) {
            return true;
        }
        return false;
    }

    public boolean f(String str) {
        return this.f10200a.equals(str);
    }

    public n g() {
        String a10;
        if (this.f10200a.length() == 0 || (a10 = e.f9357b.a(this.f10200a)) == this.f10200a) {
            return this;
        }
        return new n(a10, this.f10201b);
    }

    public boolean h() {
        return this.f10201b == null && this.f10200a.isEmpty();
    }

    public int hashCode() {
        String str = this.f10201b;
        if (str == null) {
            return this.f10200a.hashCode();
        }
        return str.hashCode() ^ this.f10200a.hashCode();
    }

    public k i(com.fasterxml.jackson.databind.cfg.e<?> eVar) {
        k kVar;
        k kVar2 = this.f10202c;
        if (kVar2 != null) {
            return kVar2;
        }
        if (eVar == null) {
            kVar = new com.fasterxml.jackson.core.io.e(this.f10200a);
        } else {
            kVar = eVar.d(this.f10200a);
        }
        k kVar3 = kVar;
        this.f10202c = kVar3;
        return kVar3;
    }

    public n j(String str) {
        if (str == null) {
            str = "";
        }
        if (str.equals(this.f10200a)) {
            return this;
        }
        return new n(str, this.f10201b);
    }

    /* access modifiers changed from: protected */
    public Object readResolve() {
        String str;
        if (this.f10201b != null || ((str = this.f10200a) != null && !"".equals(str))) {
            return this;
        }
        return f10198d;
    }

    public String toString() {
        if (this.f10201b == null) {
            return this.f10200a;
        }
        return StyleConstants.SpecialSymbols.PLACEHOLDER_START + this.f10201b + StyleConstants.SpecialSymbols.PLACEHOLDER_END + this.f10200a;
    }

    public n(String str, String str2) {
        this.f10200a = ClassUtil.S(str);
        this.f10201b = str2;
    }
}
